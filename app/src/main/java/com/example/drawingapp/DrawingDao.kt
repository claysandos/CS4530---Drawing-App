package com.example.drawingapp

import androidx.room.Dao
import androidx.room.Delete
import androidx.room.Insert
import androidx.room.Query

/**
 * Author: Clay Sandos, Noah Senesac, Minseo Kim
 * UIDs: u1461344, u1497967, u1430381
 * Course: CS4530 - Drawing App: Phase 2
 * Date: March 28, 2025
 *
 * DrawingDAO class to:
 * - Declare the DAO and its methods to interact with the database
 */
@Dao
interface DrawingDao {
    @Query("SELECT * FROM drawings ORDER BY name DESC")
    suspend fun getAllSavedDrawings(): List<DrawingEntity>

    @Insert
    suspend fun insertDrawing(drawing: DrawingEntity): Long

    @Delete
    suspend fun deleteDrawing(drawing: DrawingEntity)

    @Insert
    suspend fun insertSharedDrawing(drawing : SharedDrawingEntity): Long

    @Query("SELECT * FROM sharedDrawings ORDER BY name DESC")
    suspend fun getAllSharedDrawings(): List<SharedDrawingEntity>

    @Query("SELECT * FROM users ORDER BY email DESC")
    suspend fun getAllUsers(): List<UserEntity>

    @Insert
    suspend fun insertUser(user: UserEntity): Long
}