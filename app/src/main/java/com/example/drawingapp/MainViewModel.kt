package com.example.drawingapp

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

        for (i in 1..10) {
            list.add(DrawingItem("Drawing $i", R.drawable.placeholder))
        }
        _drawingList.value = list
    }
}