package com.example.drawingapp

import android.content.Context
import android.graphics.*
import android.util.AttributeSet
import android.view.MotionEvent
import androidx.lifecycle.LifecycleOwner
import androidx.lifecycle.Observer

/**
 * Custom ImageView class to display and handle drawing functionality.
 * Renamed to "CanvasView" to avoid naming conflicts with android.graphics.Canvas
 */
class Canvas @JvmOverloads constructor(
    context: Context, attributes: AttributeSet? = null
) : androidx.appcompat.widget.AppCompatImageView(context, attributes) {

    // The actual pixel bitmap we draw onto
    private var bitmap: Bitmap? = null
    // The android.graphics.Canvas associated with our bitmap
    private var bitmapCanvas: android.graphics.Canvas? = null

    // Paint brush on the canvas
    private var brush: Paint = Paint().apply {
        color = Color.BLACK
        strokeWidth = 10f
        isAntiAlias = true
        style = Paint.Style.STROKE
        strokeCap = Paint.Cap.ROUND
    }

    // Reference to our DrawingViewModel
    private var drawingViewModel: DrawingViewModel? = null

    /**
     * Attach (bind) this Canvas view to a given DrawingViewModel and observe changes
     */
    fun bindViewModel(viewModel: DrawingViewModel, lifecycleOwner: LifecycleOwner) {
        this.drawingViewModel = viewModel

        // Observe changes that might affect drawing
        viewModel.brushColor.observe(lifecycleOwner, Observer { newColor ->
            brush.color = newColor
        })
        viewModel.brushSize.observe(lifecycleOwner, Observer { newSize ->
            brush.strokeWidth = newSize
        })

        brush.color = viewModel.brushColor.value ?: Color.BLACK
        brush.strokeWidth = viewModel.brushSize.value ?: 10f
    }

    override fun onSizeChanged(w: Int, h: Int, oldw: Int, oldh: Int) {
        super.onSizeChanged(w, h, oldw, oldh)
        if (bitmap == null) {
            bitmap = Bitmap.createBitmap(w, h, Bitmap.Config.ARGB_8888)
            bitmapCanvas = android.graphics.Canvas(bitmap!!)
        }
    }

    override fun onDraw(canvas: android.graphics.Canvas) {
        super.onDraw(canvas)

        // Draw the underlying bitmap (which has our "permanent" drawing so far)
        bitmap?.let {
            canvas.drawBitmap(it, 0f, 0f, null)
        }

        // If we're drawing a shape or path in "preview" mode, do it on top of the bitmap
        val vm = drawingViewModel ?: return
        val xLength = (vm.endX.value ?: 0f) - (vm.startX.value ?: 0f)
        val yLength = (vm.endY.value ?: 0f) - (vm.startY.value ?: 0f)

        if (vm.drawRectangle.value == true) {
            if (vm.preview.value == true) {
                // Draw preview shape on top
                canvas.drawRect(vm.startX.value ?: 0f,
                    vm.startY.value ?: 0f,
                    vm.endX.value ?: 0f,
                    vm.endY.value ?: 0f,
                    brush
                )
            } else {
                // "Permanent" shape drawing on bitmapCanvas
                bitmapCanvas?.drawRect(vm.startX.value ?: 0f,
                    vm.startY.value ?: 0f,
                    vm.endX.value ?: 0f,
                    vm.endY.value ?: 0f,
                    brush
                )
            }
        } else if (vm.drawCircle.value == true) {
            val centerX = (vm.startX.value ?: 0f) + (xLength / 2)
            val centerY = (vm.startY.value ?: 0f) + (yLength / 2)
            val radius = Math.abs(xLength / 2)

            if (vm.preview.value == true) {
                canvas.drawCircle(centerX, centerY, radius, brush)
            } else {
                bitmapCanvas?.drawCircle(centerX, centerY, radius, brush)
            }
        } else {
            // Freehand path
            // If you want to do a "preview," you'd draw path on normal canvas
            // Otherwise, you draw it "permanently" on bitmapCanvas
            bitmapCanvas?.drawPath(vm.path.value ?: Path(), brush)
        }

        // After drawing shapes/paths, draw the updated bitmap
        bitmap?.let {
            canvas.drawBitmap(it, 0f, 0f, null)
        }
    }

    override fun onTouchEvent(event: MotionEvent?): Boolean {
        val vm = drawingViewModel ?: return super.onTouchEvent(event)
        vm.canvasEdited.value = true

        when (event?.action) {
            MotionEvent.ACTION_DOWN -> {
                vm.startX.value = event.x
                vm.startY.value = event.y
                vm.endX.value = event.x
                vm.endY.value = event.y
                vm.preview.value = true

                // If freehand, reset the path
                if (vm.drawRectangle.value == false && vm.drawCircle.value == false) {
                    vm.path.value = Path().apply {
                        moveTo(event.x, event.y)
                    }
                }
            }
            MotionEvent.ACTION_MOVE -> {
                vm.endX.value = event.x
                vm.endY.value = event.y

                // If freehand, draw line in the path
                if (vm.drawRectangle.value == false && vm.drawCircle.value == false) {
                    vm.path.value?.lineTo(event.x, event.y)
                }
            }
            MotionEvent.ACTION_UP -> {
                vm.endX.value = event.x
                vm.endY.value = event.y
                vm.preview.value = false

                // Force a final draw to commit shapes to the bitmap
                invalidate()
            }
        }

        invalidate()
        return true
    }

    /**
     * Method to set the brush color being drawn
     * This can still be called by the observer from the activity,
     * but ideally you'd just set drawingViewModel.brushColor directly
     */
    fun setBrushColor(color: Int) {
        brush.color = color
        drawingViewModel?.brushColor?.value = color
    }

    /**
     * Method to toggle the eraser functionality on or off
     */
    fun toggleErase(state: String) {
        if (state == "ON") {
            drawingViewModel?.colorBeforeErasing = brush.color
            brush.color = Color.WHITE
        } else {
            brush.color = drawingViewModel?.colorBeforeErasing ?: Color.BLACK
        }
    }

    fun setBrushSize(size: Float) {
        brush.strokeWidth = (size * 100) + 10
        drawingViewModel?.brushSize?.value = brush.strokeWidth
    }

    /**
     * Method to set the shape being drawn
     */
    fun setShape(shape: String) {
        // Not strictly needed if we rely on the ViewModel,
        // but included if you call this from the observer in DrawingActivity
        when (shape) {
            "Rectangle" -> {
                drawingViewModel?.drawRectangle?.value = true
                drawingViewModel?.drawCircle?.value = false
            }
            "Circle" -> {
                drawingViewModel?.drawRectangle?.value = false
                drawingViewModel?.drawCircle?.value = true
            }
            else -> {
                drawingViewModel?.drawRectangle?.value = false
                drawingViewModel?.drawCircle?.value = false
            }
        }
    }

    /**
     * Whether the canvas has been edited
     */
    fun getCanvasEdited(): Boolean {
        return drawingViewModel?.canvasEdited?.value ?: false
    }
}