package com.example.drawingapp

import android.app.Application
import android.graphics.Bitmap
import androidx.lifecycle.AndroidViewModel
import androidx.lifecycle.viewModelScope
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch

/**
 * Data class representing a drawing item
 */
data class DrawingItem(val name: String, val drawing: Bitmap?)

/**
 * Author: Clay Sandos, Noah Senesac, Minseo Kim
 * UIDs: u1461344, u1497967, u1430381
 * Course: CS4530 - Drawing App: Phase 2
 * Date: March 28, 2025
 *
 * MainViewModel class to:
 * - Store number of saved drawings
 * - Get drawings list data (model) that the view can see (view-model) from database
 * - Add, remove, and replace drawings to/from drawings list
 * - Update currently clicked drawing to edit from drawings list
 */
class MainViewModel(application: Application) : AndroidViewModel(application) {
    private val repository: DrawingRepository

    init {
        val dao = DrawingDatabase.getDatabase(application).drawingDao()
        repository = DrawingRepository(dao, application)
        viewModelScope.launch {
            val savedDrawings = repository.getAllDrawings()
            actualDrawingList.value = savedDrawings
            numDrawings = savedDrawings.size
        }
    }

    // Keeps track of number of saved drawings
    private var numDrawings: Int = 0

    // MODEL - Stores actual drawing list data (mutable)
    private val actualDrawingList: MutableStateFlow<List<DrawingItem>> =
        MutableStateFlow(
            listOf()
        )

    // MODEL - Stores clicked drawing data (mutable)
    private val actualClickedDrawing: MutableStateFlow<DrawingItem> =
        MutableStateFlow(
            DrawingItem("Default", Bitmap.createBitmap(500, 500, Bitmap.Config.ARGB_8888))
        )

    // VM - Stores read-only drawing list data that view can see (immutable)
    val observableDrawingList = actualDrawingList as StateFlow<List<DrawingItem>>

    // VM - Stores read-only clicked drawing data that view can see (immutable)
    val observableClickedDrawing = actualClickedDrawing as StateFlow<DrawingItem>

    /**
     * Method to add a drawing to the list
     *
     * @param drawingName - name of new drawing
     * @param drawing - new drawing image
     */
    fun addDrawing(drawingName: String, drawing: Bitmap?) {
        viewModelScope.launch {
            val newDrawing = DrawingItem(drawingName, drawing)
            repository.insertDrawing(newDrawing)
            actualDrawingList.update { list -> list + newDrawing }
            numDrawings++
        }
    }

    /**
     * Function to delete a saved drawing
     *
     * @param drawing - saved drawing to delete
     */
    fun removeDrawing(drawing: DrawingItem) {
        viewModelScope.launch {
            repository.deleteDrawing(drawing)
            actualDrawingList.update { list ->
                list.filter { it.name != drawing.name }
            }
            numDrawings = actualDrawingList.value.size
        }
    }

    /**
     * Function to replace a saved drawing with its changed version
     *
     * @param drawing - changed drawing to replaced saved drawing with
     */
    fun replaceDrawing(originalName: String, drawing: DrawingItem) {
        viewModelScope.launch {
            val existing = actualDrawingList.value.find { it.name == originalName }
            if (existing != null) {
                repository.deleteDrawing(existing)
            }
            repository.insertDrawing(drawing)
            actualDrawingList.update { list ->
                list.filter { it.name != originalName } + drawing
            }
        }
    }

    /**
     * Function to update currently clicked drawing
     * @param clickedDrawing - saved drawing that was clicked on to edit
     */
    fun updateClickedDrawing(clickedDrawing: DrawingItem) {
        actualClickedDrawing.update {
            clickedDrawing
        }
    }

    /**
     * Method to return the number of saved drawings
     *
     * @return the number of saved drawings
     */
    fun getNumDrawings(): Int {
        return numDrawings
    }
}