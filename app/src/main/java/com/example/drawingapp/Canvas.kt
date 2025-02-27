package com.example.drawingapp

import android.content.Context
import android.graphics.Bitmap
import android.graphics.Canvas
import android.graphics.Color
import android.graphics.Paint
import android.graphics.Path
import android.util.AttributeSet
import android.view.MotionEvent

/**
 * Author: Clay Sandos, Noah Senesac, Kim
 * UIDs: u1461344,
 * Course: CS4530 - Drawing App: Phase 1
 * Date: February 23, 2025
 *
 * Custom ImageView class to display saved drawing (if applicable) and handle drawing functionality
 */
class Canvas(context: Context, attributes: AttributeSet) : androidx.appcompat.widget.AppCompatImageView(context, attributes){
    // Boolean representing if draw square button is toggled
    private var drawRectangle: Boolean = false
    // Boolean representing if draw circle button is toggled
    private var drawCircle: Boolean = false
    // Paint path on the canvas
    private var path: Path = Path()
    // Starting x of click and drag for shapes
    private var startX: Float = 0f
    // Starting y of click and drag for shapes
    private var startY: Float = 0f
    // Ending x of click and drag for shapes
    private var endX: Float = 0f
    // Ending y of click and drag for shapes
    private var endY: Float = 0f
    // Paint brush on the canvas
    private var brush: Paint = Paint()
    // Canvas bitmap
    private var bitmap: Bitmap? = null
    // Canvas to draw on
    private var canvas: Canvas? = null
    // Brush color before toggling eraser
    private var colorBeforeErasing: Int = 0
    // Boolean representing if shape is still being dragged
    private var preview: Boolean = false
    // Boolean representing whether the canvas has been edited
    private var canvasEdited: Boolean = false

    init{
        brush.color = Color.BLACK
        brush.strokeWidth = 10f
        brush.isAntiAlias = true
        brush.style = Paint.Style.STROKE
        brush.strokeCap = Paint.Cap.ROUND
    }

    @Override
    override fun onSizeChanged(w: Int, h: Int, oldw: Int, oldh: Int) {
        super.onSizeChanged(w, h, oldw, oldh)

        if(bitmap == null){
            bitmap = Bitmap.createBitmap(w, h, Bitmap.Config.ARGB_8888)
            canvas = Canvas(bitmap!!)
        }
    }

    @Override
    override fun onDraw(canvas: Canvas) {
        super.onDraw(canvas)

        // X and Y shape dimensions
        val xLength: Float = endX - startX
        val yLength: Float = endY - startY

        drawable?.let{
            it.draw(canvas)
        }

        if(drawRectangle){
            if(!preview){
                this.canvas?.drawRect(startX, endY, endX, startY, brush)
            }else{
                this.canvas?.drawCircle(startX, startY, 0.25f, brush)
                // Preview?
            }
        }else if(drawCircle){
            if(!preview){
                this.canvas?.drawCircle(startX + (xLength/2), startY + (yLength/2), Math.abs(xLength/2), brush)
            }else{
                // Preview?
            }
        }else{
            this.canvas?.drawPath(path, brush)
        }
        canvas.drawBitmap(bitmap!!, 0f, 0f, null)
    }

    @Override
    override fun onTouchEvent(event: MotionEvent?): Boolean {
        canvasEdited = true
        if(drawRectangle){
            when(event?.action) {
                MotionEvent.ACTION_DOWN -> {
                    // Start coordinates for rectangle
                    startX = event.getX()
                    startY = event.getY()

                    preview = true
                    invalidate()
                }
                MotionEvent.ACTION_MOVE -> {
                    // End coordinates for rectangle
                    endX = event.getX()
                    endY = event.getY()

                    preview = true
                }
                MotionEvent.ACTION_UP -> {
                    // End coordinates for circle
                    endX = event.getX()
                    endY = event.getY()

                    preview = false
                    invalidate()
                }
            }
        }else if(drawCircle){
            when(event?.action) {
                MotionEvent.ACTION_DOWN -> {
                    // Start coordinates for circle
                    startX = event.getX()
                    startY = event.getY()

                    preview = true
                    invalidate()
                }
                MotionEvent.ACTION_MOVE -> {
                    // End coordinates for circle
                    endX = event.getX()
                    endY = event.getY()

                    preview = true
                }
                MotionEvent.ACTION_UP -> {
                    // End coordinates for circle
                    endX = event.getX()
                    endY = event.getY()

                    preview = false
                    invalidate()
                }
            }
        }else{
            when(event?.action) {
                MotionEvent.ACTION_DOWN -> {
                    // New path to draw
                    path = Path()
                    // Start coordinates for path
                    path.moveTo(event.getX(), event.getY())
                    return true
                }
                MotionEvent.ACTION_MOVE -> {
                    // End coordinates for path
                    path.lineTo(event.getX(), event.getY())
                }
            }
            invalidate()
        }
        return true
    }

    /**
     * Method to set the brush color being drawn
     *
     * @param color - color to set the brush to
     */
    fun setBrushColor(color: Int){
        brush.setColor(color)
    }

    /**
     * Method to toggle the eraser functionality on or off
     *
     * @param state - eraser state to switch to
     */
    fun toggleErase(state: String){
        if(state == "ON"){
            colorBeforeErasing = brush.color
            brush.setColor(Color.WHITE)
        }else{
            brush.setColor(colorBeforeErasing)
        }
    }

    /**
     * Method to set the brush size being drawn
     *
     * @param size - size to set the brush to
     */
    fun setBrushSize(size: Float){
        brush.strokeWidth = (size * 100) + 10
    }

    /**
     * Method to set the shape being drawn
     *
     * @param shape - shape to draw
     */
    fun setShape(shape: String){
        if(shape == "Rectangle"){
            drawRectangle = true
            drawCircle = false
        }else if(shape == "Circle"){
            drawRectangle = false
            drawCircle = true
        }else{
            drawRectangle = false
            drawCircle = false
        }
    }

    /**
     * Method to get whether the canvas has been edited
     *
     * @return - boolean representing whether the canvas has been edited
     */
    fun getCanvasEdited() : Boolean{
        return canvasEdited
    }

    /**
     * Method to get the bitmap
     *
     * @return - bitmap representing the drawing
     */
    fun getBitMap() : Bitmap?{
        return bitmap
    }
}