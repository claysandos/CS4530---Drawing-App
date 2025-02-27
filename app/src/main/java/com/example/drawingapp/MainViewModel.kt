package com.example.drawingapp

import android.graphics.Bitmap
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
 * ViewModel to store and manage the list of drawing items.
 */
class MainViewModel : ViewModel() {
    // Keeps track of number of saved drawings
    private var numDrawings: Int = 0

    // MODEL - Stores actual drawing list data (mutable)
    private val actualDrawingList: MutableStateFlow<List<DrawingItem>> =
        MutableStateFlow(
            listOf()
        )

    // VM - Stores read-only drawing list data that view can see (immutable)
    val observableDrawingList = actualDrawingList as StateFlow<List<DrawingItem>>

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
            list.filter { x -> x != drawing }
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