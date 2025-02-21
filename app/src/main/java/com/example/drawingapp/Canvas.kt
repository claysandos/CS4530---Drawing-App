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
 * Custom data class to store the current circle to draw
 */
data class CurrentCircle(val cX: Int, val cY: Int, val radius: Int, val paint: Paint)

/**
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

    init{
        brush.color = Color.BLACK
        brush.strokeWidth = 5f
        brush.isAntiAlias = true
        brush.style = Paint.Style.STROKE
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

        // X and Y dimensions for shape
        val x: Float = endX - startX
        val y: Float = endY - startY

        drawable?.let{
            it.draw(canvas)
        }

        if(drawRectangle){
            this.canvas?.drawRect(startX, endY, endX, startY, brush)
        }else if(drawCircle){
            this.canvas?.drawCircle(endX, endY, Math.abs(x/2), brush)
        }else{
            this.canvas?.drawPath(path, brush)
        }
        canvas.drawBitmap(bitmap!!, 0f, 0f, null)
    }

    @Override
    override fun onTouchEvent(event: MotionEvent?): Boolean {
        if(drawRectangle){
            when(event?.action) {
                MotionEvent.ACTION_DOWN -> {
                    // Starting coordinates for circle
                    startX = event.getX()
                    startY = event.getY()
                }
                MotionEvent.ACTION_MOVE -> {
                    // Ending coordinates for circle
                    endX = event.getX()
                    endY = event.getY()
                }
            }
        }else if(drawCircle){
            when(event?.action) {
                MotionEvent.ACTION_DOWN -> {
                    // Starting coordinates for circle
                    startX = event.getX()
                    startY = event.getY()
                }
                MotionEvent.ACTION_MOVE -> {
                    // Ending coordinates for circle
                    endX = event.getX()
                    endY = event.getY()
                }
            }
        }else{
            when(event?.action) {
                MotionEvent.ACTION_DOWN -> {
                    // New path to draw
                    path = Path()
                    path.moveTo(event.getX(), event.getY())
                    return true
                }
                MotionEvent.ACTION_MOVE -> {
                    path.lineTo(event.getX(), event.getY())
                }
            }
        }
        invalidate()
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
     * Method to set the brush size being drawn
     *
     * @param size - size to set the brush to
     */
    fun setBrushSize(size: Float){
        brush.strokeWidth = size * 100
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
}