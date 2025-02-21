package com.example.drawingapp

import android.content.Intent
import android.graphics.Color
import android.graphics.drawable.Drawable
import android.os.Bundle
import android.widget.Button
import android.widget.ImageView
import android.widget.ToggleButton
import androidx.appcompat.app.AppCompatActivity
import com.example.drawingapp.databinding.ActivityDrawingBinding
import com.google.android.material.slider.Slider

/**
 * DrawingActivity of the drawing app.
 * Displays a "Back" button, drawing canvas, and drawing toolbar
 */
class DrawingActivity : AppCompatActivity() {
    // Get inflated view binding
    private val activityDrawingBinding: ActivityDrawingBinding by lazy {
        ActivityDrawingBinding.inflate(
            layoutInflater
        )
    }

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        setContentView(activityDrawingBinding.root)

        // Back navigation
        val backButton = findViewById<Button>(R.id.backButton)

        // Canvas
        val canvas = findViewById<ImageView>(R.id.canvas) as Canvas

        // Color Buttons
        val redButton = findViewById<Button>(R.id.redButton)
        val orangeButton = findViewById<Button>(R.id.orangeButton)
        val yellowButton = findViewById<Button>(R.id.yellowButton)
        val greenButton = findViewById<Button>(R.id.greenButton)
        val tealButton = findViewById<Button>(R.id.tealButton)
        val blueButton = findViewById<Button>(R.id.blueButton)
        val purpleButton = findViewById<Button>(R.id.purpleButton)
        val blackButton = findViewById<Button>(R.id.blackButton)

        // Brush Size Slider
        val brushSizeSlider = findViewById<Slider>(R.id.brushSizeSlider)

        // Shape Toggle Buttons
        val rectangleButton = findViewById<ToggleButton>(R.id.rectangleButton)
        val circleButton = findViewById<ToggleButton>(R.id.circleButton)

        // Back button listener to navigate back to saved drawings
        backButton.setOnClickListener{
            // Start MainActivity intent
            startActivity(Intent(this, MainActivity::class.java))
        }

        // Red button listener to change the brush color
        redButton.setOnClickListener{
            canvas.setBrushColor(redButton.shadowColor)
        }

        // Orange button listener to change the brush color
        orangeButton.setOnClickListener{
            canvas.setBrushColor(orangeButton.shadowColor)
        }

        // Yellow button listener to change the brush color
        yellowButton.setOnClickListener{
            canvas.setBrushColor(yellowButton.shadowColor)
        }

        // Green button listener to change the brush color
        greenButton.setOnClickListener{
            canvas.setBrushColor(greenButton.shadowColor)
        }

        // Teal button listener to change the brush color
        tealButton.setOnClickListener{
            canvas.setBrushColor(tealButton.shadowColor)
        }

        // Blue button listener to change the brush color
        blueButton.setOnClickListener{
            canvas.setBrushColor(blueButton.shadowColor)
        }

        // Purple button listener to change the brush color
        purpleButton.setOnClickListener{
            canvas.setBrushColor(purpleButton.shadowColor)
        }

        // Black button listener to change the brush color
        blackButton.setOnClickListener{
            canvas.setBrushColor(blackButton.shadowColor)
        }

        // Brush size slider listener to update the brush size
        brushSizeSlider.addOnChangeListener{ slider, value, fromUser ->
            canvas.setBrushSize(value)
        }

        // Rectangle toggle button listener to set rectangle as current shape and deactivate other shapes
        rectangleButton.setOnCheckedChangeListener{ buttonView, isChecked ->
            if(isChecked){
                rectangleButton.setBackgroundResource(R.color.red)
                canvas.setShape("")
            }else{
                rectangleButton.setBackgroundResource(R.color.green)
                canvas.setShape("Rectangle")

                if(circleButton.isChecked){
                    circleButton.isChecked = false
                    circleButton.setBackgroundResource(R.color.red)
                }
            }
        }

        // Circle toggle button listener to set circle as current shape and deactivate other shapes
        circleButton.setOnCheckedChangeListener{ buttonView, isChecked ->
            if(isChecked){
                circleButton.setBackgroundResource(R.color.red)
                canvas.setShape("")
            }else{
                circleButton.setBackgroundResource(R.color.green)
                canvas.setShape("Circle")

                if(rectangleButton.isChecked){
                    rectangleButton.isChecked = false
                    rectangleButton.setBackgroundResource(R.color.red)
                }
            }
        }
    }
}