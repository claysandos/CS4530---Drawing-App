package com.example.drawingapp

import android.content.Context
import android.graphics.*
import android.util.AttributeSet
import android.view.MotionEvent
import androidx.appcompat.widget.AppCompatImageView

/**
 * Author: Clay Sandos, Noah Senesac, Minseo Kim
 * UIDs: u1461344, u1497967, u1430381
 * Course: CS4530 - Drawing App: Phase 2
 * Date: March 28, 2025
 *
 * Custom ImageView class to display saved drawing (if applicable) and handle drawing functionality
 */
class DrawingCanvasView(context: Context, attrs: AttributeSet) :
    AppCompatImageView(context, attrs) {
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
    private var customCanvas: Canvas? = null

    // Brush color before toggling eraser
    private var colorBeforeErasing: Int = Color.BLACK

    // Boolean representing if shape is still being dragged
    private var preview: Boolean = false

    // Boolean representing whether the canvas has been edited
    private var canvasEdited: Boolean = false

    // String representing the title of the saved drawing (if previously saved)
    private var drawingSavedTitle: String? = null

    init {
        brush.color = Color.BLACK
        brush.strokeWidth = 10f
        brush.isAntiAlias = true
        brush.style = Paint.Style.STROKE
        brush.strokeCap = Paint.Cap.ROUND
    }

    override fun onSizeChanged(w: Int, h: Int, oldw: Int, oldh: Int) {
        super.onSizeChanged(w, h, oldw, oldh)

        if (bitmap == null) {
            bitmap = Bitmap.createBitmap(w, h, Bitmap.Config.ARGB_8888)
            customCanvas = Canvas(bitmap!!)
        } else {
            customCanvas = Canvas(bitmap!!)
        }
    }

    override fun onDraw(canvas: Canvas) {
        super.onDraw(canvas)

        // X and Y shape dimensions
        val xLength: Float = endX - startX
        val yLength: Float = endY - startY

        drawable?.draw(canvas)

        if (drawRectangle) {
            if (!preview) {
                // rectangle
                customCanvas?.drawRect(startX, endY, endX, startY, brush)
            } else {
                // TODO: preview
            }
        } else if (drawCircle) {
            if (!preview) {
                // circle
                customCanvas?.drawCircle(
                    startX + (xLength / 2),
                    startY + (yLength / 2),
                    Math.abs(xLength / 2),
                    brush
                )
            } else {
                //TODO: Preview
            }
        } else {
            customCanvas?.drawPath(path, brush)
        }

        canvas.drawBitmap(bitmap!!, 0f, 0f, null)
    }

    override fun onTouchEvent(event: MotionEvent?): Boolean {
        event ?: return false
        canvasEdited = true

        if (drawRectangle) {
            when (event.action) {
                MotionEvent.ACTION_DOWN -> {
                    // Start coordinates for rectangle
                    startX = event.x
                    startY = event.y
                    preview = true
                    invalidate()
                }

                MotionEvent.ACTION_MOVE -> {
                    // End coordinates for rectangle
                    endX = event.x
                    endY = event.y
                    preview = true
                }

                MotionEvent.ACTION_UP -> {
                    // End coordinates for rectangle
                    endX = event.x
                    endY = event.y
                    preview = false
                    invalidate()
                }
            }
        } else if (drawCircle) {
            when (event.action) {
                MotionEvent.ACTION_DOWN -> {
                    // Start coordinates for circle
                    startX = event.x
                    startY = event.y
                    preview = true
                    invalidate()
                }

                MotionEvent.ACTION_MOVE -> {
                    // End coordinates for circle
                    endX = event.x
                    endY = event.y
                    preview = true
                }

                MotionEvent.ACTION_UP -> {
                    // End coordinates for circle
                    endX = event.x
                    endY = event.y
                    preview = false
                    invalidate()
                }
            }
        } else {
            when (event.action) {
                MotionEvent.ACTION_DOWN -> {
                    // New path to draw
                    path = Path()
                    // Start coordinates for path
                    path.moveTo(event.x, event.y)
                    return true
                }

                MotionEvent.ACTION_MOVE -> {
                    // End coordinates for path
                    path.lineTo(event.x, event.y)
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
    fun setBrushColor(color: Int) {
        this.brush.color = color
    }

    /**
     * Method to toggle the eraser functionality on or off
     *
     * @param state - eraser state to switch to
     */
    fun toggleErase(state: Boolean) {
        if (state) {
            // ON
            colorBeforeErasing = brush.color
            brush.color = Color.WHITE
        } else {
            // OFF
            brush.color = colorBeforeErasing
        }
    }

    /**
     * Method to set the brush size being drawn
     *
     * @param size - size to set the brush to
     */
    fun setBrushSize(value: Float) {
        brush.strokeWidth = (value * 100) + 10
    }

    /**
     * Method to set the shape being drawn
     *
     * @param shape - shape to draw
     */
    fun setShape(shape: String) {
        when (shape) {
            "Rectangle" -> {
                drawRectangle = true
                drawCircle = false
            }

            "Circle" -> {
                drawRectangle = false
                drawCircle = true
            }

            else -> {
                drawRectangle = false
                drawCircle = false
            }
        }
    }

    /**
     * Method to get whether the canvas has been edited
     *
     * @return - boolean representing whether the canvas has been edited
     */
    fun getCanvasEdited(): Boolean {
        return canvasEdited
    }

    /**
     * Method to set whether the canvas has been edited
     *
     * @param edited - boolean representing whether the canvas has been edited or not
     */
    fun setCanvasEdited(edited: Boolean) {
        canvasEdited = edited
    }

    /**
     * Method to get the title of the saved drawing (if previously saved)
     *
     * @return - string representing title of saved drawing (if previously saved)
     */
    fun getCanvasSaved(): String? {
        return drawingSavedTitle
    }

    /**
     * Method to get the bitmap being edited
     *
     * @return - bitmap representing the drawing
     */
    fun getBitMap(): Bitmap? {
        return bitmap
    }

    /**
     * Method to set the bitmap and title of saved drawing being edited
     *
     * @param savedDrawing - bitmap of saved drawing to set canvas to
     * @param savedDrawingTitle - title of saved drawing
     */
    fun setBitMap(savedDrawing: Bitmap, savedDrawingTitle: String) {
        if(bitmap != null) {
            bitmap = savedDrawing
        }
        canvasEdited = false
        drawingSavedTitle = savedDrawingTitle
    }
}