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
 * - Save/load bitmaps to files
 */
class DrawingRepository(private val drawingDao: DrawingDao, private val context: Context) {

    suspend fun getAllDrawings(): List<DrawingItem> {
        val entities = drawingDao.getAllDrawings()
        return entities.mapNotNull { entity ->
            val bitmap = loadBitmapFromFile(entity.filePath)
            DrawingItem(entity.name, bitmap)
        }
    }

    suspend fun insertDrawing(drawingItem: DrawingItem): Long {
        val fileName = "${drawingItem.name}_${System.currentTimeMillis()}.png"
        val filePath = saveBitmapToFile(drawingItem.drawing!!, fileName)
        return drawingDao.insertDrawing(DrawingEntity(name = drawingItem.name, filePath = filePath))
    }

    suspend fun deleteDrawing(drawingItem: DrawingItem) {
        val allEntities = drawingDao.getAllDrawings()
        val entity = allEntities.find { it.name == drawingItem.name }
        entity?.let {
            val file = File(it.filePath)
            if (file.exists()) {
                file.delete()
            }
            drawingDao.deleteDrawing(it)
        }
    }

    private fun saveBitmapToFile(bitmap: Bitmap, fileName: String): String {
        val file = File(context.filesDir, fileName)
        FileOutputStream(file).use {
            bitmap.compress(Bitmap.CompressFormat.PNG, 100, it)
        }
        return file.absolutePath
    }

    private fun loadBitmapFromFile(filePath: String): Bitmap? {
        val file = File(filePath)
        return if (file.exists()) BitmapFactory.decodeFile(filePath) else null
    }
}