package com.example.drawingapp

import android.content.Context
import androidx.room.Database
import androidx.room.Room
import androidx.room.RoomDatabase

/**
 * Author: Clay Sandos, Noah Senesac, Minseo Kim
 * UIDs: u1461344, u1497967, u1430381
 * Course: CS4530 - Drawing App: Phase 2
 * Date: March 28, 2025
 *
 * Database class to:
 * - Declare the database and its getter
 * - Initialize the DAO
 */
@Database(
    entities = [DrawingEntity::class, SharedDrawingEntity::class, UserEntity::class],
    version = 2,
    exportSchema = false
)
abstract class DrawingDatabase : RoomDatabase() {
    abstract fun drawingDao(): DrawingDao

    companion object {
        @Volatile
        private var INSTANCE: DrawingDatabase? = null

        /**
         * Function to get the drawing database
         */
        fun getDatabase(context: Context): DrawingDatabase =
            INSTANCE ?: synchronized(this) {
                Room.databaseBuilder(
                    context.applicationContext,
                    DrawingDatabase::class.java,
                    "drawing_database"
                )
                    .fallbackToDestructiveMigration()
                    .build()
                    .also { INSTANCE = it }
            }
    }
}