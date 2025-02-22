package com.example.drawingapp

import android.graphics.drawable.Drawable
import androidx.lifecycle.LiveData
import androidx.lifecycle.MutableLiveData
import androidx.lifecycle.ViewModel

/**
 * ViewModel to store and manage the list of drawing items.
 */
class MainViewModel : ViewModel() {
    // MutableLiveData for the drawing list
    private val _drawingList = MutableLiveData<List<DrawingItem>>()

    val drawingList: LiveData<List<DrawingItem>>
        get() = _drawingList

    init {
        // Initialize with dummy data
        val list = mutableListOf<DrawingItem>()

        /*
        for (i in 1..10) {
            list.add(DrawingItem("Drawing $i", R.drawable.ic_launcher_background))
        }

         */
        _drawingList.value = list
    }

    fun addDrawing(drawingName: String, drawing: Drawable){
        val list = mutableListOf<DrawingItem>()

        list.add(DrawingItem(drawingName, drawing))

        _drawingList.value = list
    }
}