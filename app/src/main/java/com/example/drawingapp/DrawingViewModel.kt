package com.example.drawingapp

import android.graphics.Color
import androidx.lifecycle.LiveData
import androidx.lifecycle.MutableLiveData
import androidx.lifecycle.ViewModel

/**
 * Author: Clay Sandos, Noah Senesac, Minseo Kim
 * UIDs: u1461344, u1497967, u1430381
 * Course: CS4530 - Drawing App: Phase 2
 * Date: March 28, 2025
 *
 * DrawingViewModel class to store brush properties
 */
class DrawingViewModel : ViewModel() {

    private val _brushColor = MutableLiveData<Int>(Color.BLACK)
    val brushColor: LiveData<Int>
        get() = _brushColor

    private val _brushSize = MutableLiveData<Float>(0.1f)
    val brushSize: LiveData<Float>
        get() = _brushSize

    private val _eraserOn = MutableLiveData<Boolean>(false)
    val eraserOn: LiveData<Boolean>
        get() = _eraserOn

    private val _shape = MutableLiveData<String>("")
    val shape: LiveData<String>
        get() = _shape

    fun setBrushColor(color: Int) {
        _brushColor.value = color
        if (_eraserOn.value == true) {
            _eraserOn.value = false
        }
    }

    fun setBrushSize(size: Float) {
        _brushSize.value = size
    }

    fun toggleEraser(on: Boolean) {
        _eraserOn.value = on
    }

    fun setShape(shape: String) {
        _shape.value = shape
        if (_eraserOn.value == true) {
            _eraserOn.value = false
        }
    }
}