package com.example.drawingapp

import android.content.Context
import android.graphics.Bitmap
import android.graphics.BitmapFactory
import java.io.File
import java.io.FileOutputStream

/**
 * Author: Clay Sandos, Noah Senesac, Minseo Kim
 * UIDs: u1461344, u1497967, u1430381
 * Course: CS4530 - Drawing App: Phase 2
 * Date: March 28, 2025
 *
 * Repository class to:
 * - Get all drawings from the DAO for Views to see
 * - Add drawings to the database using the DAO
 * - Delete drawings from the database using the DAO
 * - Get all shared drawings from the DAO for Views to see
 * - Add shared drawings to the database using the DAO
 * - Get all users from the DAO for Views to see
 * - Add users to the database using the DAO
 * - Save/load bitmaps to files
 */
class DrawingRepository(private val drawingDao: DrawingDao, private val context: Context) {
    /**
     * Suspend function to get list of all users
     *
     * return - list of users
     */
    suspend fun getAllUsers(): List<User> {
        val users = drawingDao.getAllUsers()
        return users.mapNotNull { user ->
            User(user.email, user.password)
        }
    }

    /**
     * Suspend function to insert user information into database
     *
     * @param user - user to insert
     */
    suspend fun insertUser(user: User): Long {
        return drawingDao.insertUser(UserEntity(email = user.email, password = user.password))
    }

    /**
     * Suspend function to get list of all shared DrawingItems from files
     *
     * return - list of shared DrawingItems
     */
    suspend fun getAllSharedDrawings(): List<DrawingItem> {
        val sharedDrawings = drawingDao.getAllSharedDrawings()
        return sharedDrawings.mapNotNull { sharedDrawing ->
            var bitmap = loadBitmapFromFile(sharedDrawing.filePath)
            DrawingItem(sharedDrawing.name, bitmap)
        }
    }

    /**
     * Suspend function to insert shared DrawingItem information into database and shared drawing into file
     *
     * @param drawingItem - shared DrawingItem to insert
     */
    suspend fun insertSharedDrawing(drawingItem: DrawingItem): Long {
        val fileName = "${drawingItem.name}_${System.currentTimeMillis()}.png"
        val filePath = saveBitmapToFile(drawingItem.drawing!!, fileName)
        return drawingDao.insertSharedDrawing(
            SharedDrawingEntity(
                name = drawingItem.name,
                filePath = filePath
            )
        )
    }

    /**
     * Suspend function to get list of all saved DrawingItems from files
     *
     * return - list of saved DrawingItems
     */
    suspend fun getAllSavedDrawings(): List<DrawingItem> {
        val entities = drawingDao.getAllSavedDrawings()
        return entities.mapNotNull { entity ->
            val bitmap = loadBitmapFromFile(entity.filePath)
            DrawingItem(entity.name, bitmap)
        }
    }

    /**
     * Suspend function to insert saved DrawingItem information into database and drawing into file
     *
     * @param drawingItem - DrawingItem to insert
     */
    suspend fun insertSavedDrawing(drawingItem: DrawingItem): Long {
        val fileName = "${drawingItem.name}_${System.currentTimeMillis()}.png"
        val filePath = saveBitmapToFile(drawingItem.drawing!!, fileName)
        return drawingDao.insertDrawing(DrawingEntity(name = drawingItem.name, filePath = filePath))
    }

    /**
     * Suspend function to delete saved DrawingItem information from database and drawing from file
     *
     * @param drawingItem - DrawingItem to delete
     */
    suspend fun deleteSavedDrawing(drawingItem: DrawingItem) {
        val allEntities = drawingDao.getAllSavedDrawings()
        val entity = allEntities.find { it.name == drawingItem.name }
        entity?.let {
            val file = File(it.filePath)
            if (file.exists()) {
                file.delete()
            }
            drawingDao.deleteDrawing(it)
        }
    }

    /**
     * Private helper function to save drawing bitmap in new file
     *
     * @param bitmap - bitmap to save to new file
     * @param fileName - new file name
     */
    private fun saveBitmapToFile(bitmap: Bitmap, fileName: String): String {
        val file = File(context.filesDir, fileName)
        FileOutputStream(file).use {
            bitmap.compress(Bitmap.CompressFormat.PNG, 100, it)
        }
        return file.absolutePath
    }

    /**
     * Private helper function to load drawing bitmap from file
     *
     * @param filePath - path of drawing bitmap file
     */
    private fun loadBitmapFromFile(filePath: String): Bitmap? {
        val file = File(filePath)
        return if (file.exists()) BitmapFactory.decodeFile(filePath) else null
    }
}