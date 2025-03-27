package com.example.drawingapp

import androidx.room.Dao
import androidx.room.Delete
import androidx.room.Insert
import androidx.room.Query

@Dao
interface DrawingDao {
    @Query("SELECT * FROM drawings")
    suspend fun getAllDrawings(): List<DrawingEntity>

    @Insert
    suspend fun insertDrawing(drawing: DrawingEntity): Long

    @Delete
    suspend fun deleteDrawing(drawing: DrawingEntity)
}