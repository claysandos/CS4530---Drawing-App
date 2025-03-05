package com.example.drawingapp

import android.graphics.Bitmap
import androidx.core.graphics.drawable.toBitmap
import androidx.core.graphics.drawable.toDrawable
import androidx.lifecycle.ViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.toList
import kotlinx.coroutines.flow.update

/**
 * Data class representing a drawing item
 */
data class DrawingItem(val name: String, val drawing: Bitmap?)

/**
 * Author: Clay Sandos, Noah Senesac, Kim
 * UIDs: u1461344,
 * Course: CS4530 - Drawing App: Phase 1
 * Date: February 23, 2025
 *
 * MainViewModel class to:
 * - Store number of saved drawings
 * - Store drawing list data (model) that the view can see (view-model)
 * - Add and remove drawings to/from drawing list
 * - Get number of saved drawings
 */
class MainViewModel : ViewModel() {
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
    fun addDrawing(drawingName: String, drawing: Bitmap?){
        actualDrawingList.update {
            list -> list + DrawingItem(drawingName, drawing)
        }
        numDrawings++
    }

    /**
     * Function to delete a saved drawing
     *
     * @param drawing - saved drawing to delete
     */
    fun removeDrawing(drawing: DrawingItem){
        actualDrawingList.update {
            // Create new list without the contact
                list ->
            if(list.indexOf(drawing) == list.size - 1){
                numDrawings--
            }
            if(list.size == 1){
                numDrawings = 0
            }
            list.filter { x -> x != drawing }
        }
   }

    /**
     * Function to replace a saved drawing with its changed version
     *
     * @param drawing - changed drawing to replaced saved drawing with
     */
    fun replaceDrawing(originalName: String, drawing: DrawingItem){
        actualDrawingList.update {
            // Create new list without the contact
                list -> list.filter{ x -> x.name != originalName } + drawing
        }
    }

    /**
     * Function to update currently clicked drawing
     * @param clickedDrawing - saved drawing that was clicked on to edit
     */
    fun updateClickedDrawing(clickedDrawing: DrawingItem){
        actualClickedDrawing.update{
            clickedDrawing
        }
    }

    /**
     * Method to return the number of saved drawings
     *
     * @return the number of saved drawings
     */
    fun getNumDrawings() : Int{
        return numDrawings
    }
}