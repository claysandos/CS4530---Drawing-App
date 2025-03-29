package com.example.drawingapp

import androidx.room.Dao
import androidx.room.Delete
import androidx.room.Insert
import androidx.room.Query

/**
 * Author: Clay Sandos
 * uID: u1461344
 * Course: CS4530 - Assignment 3: Fun Facts
 * Date: March 15, 2025
 *
 * DrawingDAO class to:
 * - Declare the DAO and its methods to interact with the database
 */
@Dao
interface DrawingDao {
    @Query("SELECT * FROM drawings")
    suspend fun getAllDrawings(): List<DrawingEntity>

    @Insert
    suspend fun insertDrawing(drawing: DrawingEntity): Long

    @Delete
    suspend fun deleteDrawing(drawing: DrawingEntity)
}