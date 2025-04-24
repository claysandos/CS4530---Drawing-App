package com.example.drawingapp

import androidx.room.Entity
import androidx.room.PrimaryKey

/**
 * Author: Clay Sandos, Noah Senesac, Minseo Kim
 * UIDs: u1461344, u1497967, u1430381
 * Course: CS4530 - Drawing App: Phase 2
 * Date: March 28, 2025
 *
 * DrawingEntity class representing a SavedDrawingItem in the database
 * SharedDrawingEntity class representing a shared DrawingItem in the database
 * UserEntity class representing a User in the database
 */
@Entity(tableName = "drawings")
data class DrawingEntity(
    @PrimaryKey(autoGenerate = true) val id: Int = 0,
    val name: String,
    val filePath: String
)

@Entity(tableName = "sharedDrawings")
data class SharedDrawingEntity(
    @PrimaryKey(autoGenerate = true) val id: Int = 0,
    val name: String,
    val filePath: String
)

@Entity(tableName = "users")
data class UserEntity(
    @PrimaryKey(autoGenerate = true) val id: Int = 0,
    val email: String,
    val password: String
)