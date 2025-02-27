package com.example.drawingapp

import android.graphics.Color
import android.graphics.Path
import androidx.lifecycle.MutableLiveData
import androidx.lifecycle.ViewModel

/**
 * ViewModel that persists drawing data across configuration changes.
 */
class DrawingViewModel : ViewModel() {
    // Which shape is currently selected?
    val drawRectangle = MutableLiveData<Boolean>().apply { value = false }
    val drawCircle = MutableLiveData<Boolean>().apply { value = false }

    // Current path for freehand drawing
    val path = MutableLiveData<Path>().apply { value = Path() }

    // Brush properties
    val brushColor = MutableLiveData<Int>().apply { value = Color.BLACK }
    val brushSize = MutableLiveData<Float>().apply { value = 10f }

    // Track eraser state
    val eraserOn = MutableLiveData<Boolean>().apply { value = false }
    var colorBeforeErasing: Int = Color.BLACK

    // Start/end coordinates for rectangle/circle
    val startX = MutableLiveData<Float>().apply { value = 0f }
    val startY = MutableLiveData<Float>().apply { value = 0f }
    val endX = MutableLiveData<Float>().apply { value = 0f }
    val endY = MutableLiveData<Float>().apply { value = 0f }

    // Used to show shape preview while user drags
    val preview = MutableLiveData<Boolean>().apply { value = false }

    // Whether the canvas has been edited (so we can prompt to save)
    val canvasEdited = MutableLiveData<Boolean>().apply { value = false }
}