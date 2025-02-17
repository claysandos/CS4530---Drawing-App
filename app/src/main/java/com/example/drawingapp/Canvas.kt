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
 * Custom ImageView class to display saved drawing (if applicable) and handle drawing functionality
 */
class Canvas(context: Context, attributes: AttributeSet) : androidx.appcompat.widget.AppCompatImageView(context, attributes){
    private var path: Path = Path()
    private var brush: Paint = Paint()
    private var bitmap: Bitmap? = null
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

        drawable?.let{
            it.draw(canvas)
        }

        this.canvas?.drawPath(path, brush)
        canvas.drawBitmap(bitmap!!, 0f, 0f, null)
    }

    @Override
    override fun onTouchEvent(event: MotionEvent?): Boolean {
        when(event?.action){
            MotionEvent.ACTION_DOWN -> {
                path.moveTo(event.getX(), event.getY())
                return true
            }
            MotionEvent.ACTION_MOVE -> {
                path.lineTo(event.getX(), event.getY())
            }
        }
        invalidate()
        return true
    }

}