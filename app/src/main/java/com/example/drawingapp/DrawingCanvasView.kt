package com.example.drawingapp

import android.content.Context
import android.graphics.*
import android.util.AttributeSet
import android.view.MotionEvent
import androidx.appcompat.widget.AppCompatImageView

/**
 * Custom ImageView class to display saved drawing (if applicable) and handle drawing functionality
 */
class DrawingCanvasView(context: Context, attrs: AttributeSet) : AppCompatImageView(context, attrs) {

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
        }
    }

    override fun onDraw(canvas: Canvas) {
        super.onDraw(canvas)

        val xLength: Float = endX - startX
        val yLength: Float = endY - startY

        drawable?.draw(canvas)

        // 도형 그리기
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
                    startX = event.x
                    startY = event.y
                    preview = true
                    invalidate()
                }
                MotionEvent.ACTION_MOVE -> {
                    endX = event.x
                    endY = event.y
                    preview = true
                }
                MotionEvent.ACTION_UP -> {
                    endX = event.x
                    endY = event.y
                    preview = false
                    invalidate()
                }
            }
        } else if (drawCircle) {
            when (event.action) {
                MotionEvent.ACTION_DOWN -> {
                    startX = event.x
                    startY = event.y
                    preview = true
                    invalidate()
                }
                MotionEvent.ACTION_MOVE -> {
                    endX = event.x
                    endY = event.y
                    preview = true
                }
                MotionEvent.ACTION_UP -> {
                    endX = event.x
                    endY = event.y
                    preview = false
                    invalidate()
                }
            }
        } else {
            when (event.action) {
                MotionEvent.ACTION_DOWN -> {
                    path = Path()
                    path.moveTo(event.x, event.y)
                    return true
                }
                MotionEvent.ACTION_MOVE -> {
                    path.lineTo(event.x, event.y)
                }
            }
            invalidate()
        }
        return true
    }

    fun setBrushColor(color: Int) {
        this.brush.color = color
    }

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

    fun setBrushSize(value: Float) {
        brush.strokeWidth = (value * 100) + 10
    }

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

    fun getCanvasEdited(): Boolean {
        return canvasEdited
    }
}