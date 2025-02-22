package com.example.drawingapp

import android.content.Intent
import android.graphics.Color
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

        // Eraser Toggle Button
        val eraserToggleButton = findViewById<ToggleButton>(R.id.eraserToggleButton)

        // Shape Toggle Buttons
        val rectangleToggleButton = findViewById<ToggleButton>(R.id.rectangleToggleButton)
        val circleToggleButton = findViewById<ToggleButton>(R.id.circleToggleButton)

        // Back button listener to navigate back to saved drawings
        backButton.setOnClickListener{
            // Start MainActivity intent
            startActivity(Intent(this, MainActivity::class.java))
        }

        // Red button listener to change the brush color
        redButton.setOnClickListener{
            canvas.setBrushColor(redButton.shadowColor)

            if(eraserToggleButton.isChecked){
                eraserToggleButton.isChecked = false
                eraserToggleButton.setBackgroundResource(R.color.gray)
            }
        }

        // Orange button listener to change the brush color
        orangeButton.setOnClickListener{
            canvas.setBrushColor(orangeButton.shadowColor)

            if(eraserToggleButton.isChecked){
                eraserToggleButton.isChecked = false
                eraserToggleButton.setBackgroundResource(R.color.gray)
            }
        }

        // Yellow button listener to change the brush color
        yellowButton.setOnClickListener{
            canvas.setBrushColor(yellowButton.shadowColor)

            if(eraserToggleButton.isChecked){
                eraserToggleButton.isChecked = false
                eraserToggleButton.setBackgroundResource(R.color.gray)
            }
        }

        // Green button listener to change the brush color
        greenButton.setOnClickListener{
            canvas.setBrushColor(greenButton.shadowColor)

            if(eraserToggleButton.isChecked){
                eraserToggleButton.isChecked = false
                eraserToggleButton.setBackgroundResource(R.color.gray)
            }
        }

        // Teal button listener to change the brush color
        tealButton.setOnClickListener{
            canvas.setBrushColor(tealButton.shadowColor)

            if(eraserToggleButton.isChecked){
                eraserToggleButton.isChecked = false
                eraserToggleButton.setBackgroundResource(R.color.gray)
            }
        }

        // Blue button listener to change the brush color
        blueButton.setOnClickListener{
            canvas.setBrushColor(blueButton.shadowColor)

            if(eraserToggleButton.isChecked){
                eraserToggleButton.isChecked = false
                eraserToggleButton.setBackgroundResource(R.color.gray)
            }
        }

        // Purple button listener to change the brush color
        purpleButton.setOnClickListener{
            canvas.setBrushColor(purpleButton.shadowColor)

            if(eraserToggleButton.isChecked){
                eraserToggleButton.isChecked = false
                eraserToggleButton.setBackgroundResource(R.color.gray)
            }
        }

        // Black button listener to change the brush color
        blackButton.setOnClickListener{
            canvas.setBrushColor(blackButton.shadowColor)

            if(eraserToggleButton.isChecked){
                eraserToggleButton.isChecked = false
                eraserToggleButton.setBackgroundResource(R.color.gray)
            }
        }

        // Brush size slider listener to update the brush size
        brushSizeSlider.addOnChangeListener{ slider, value, fromUser ->
            canvas.setBrushSize(value)
        }

        // Eraser toggle button listener to toggle eraser functionality on or off
        eraserToggleButton.setOnClickListener{
            if(!eraserToggleButton.isChecked){
                eraserToggleButton.setBackgroundResource(R.color.gray)
                canvas.toggleErase("OFF")
            }else{
                eraserToggleButton.setBackgroundResource(R.color.white)
                canvas.toggleErase("ON")

                if(rectangleToggleButton.isChecked){
                    rectangleToggleButton.isChecked = false
                    rectangleToggleButton.setBackgroundResource(R.color.gray)
                    canvas.setShape("")
                }
                if(circleToggleButton.isChecked){
                    circleToggleButton.isChecked = false
                    circleToggleButton.setBackgroundResource(R.color.gray)
                    canvas.setShape("")
                }
            }
        }

        // Rectangle toggle button listener to toggle rectangle functionality on or off
        rectangleToggleButton.setOnClickListener{
            if(!rectangleToggleButton.isChecked){
                rectangleToggleButton.setBackgroundResource(R.color.gray)
                canvas.setShape("")
            }else{
                rectangleToggleButton.setBackgroundResource(R.color.white)
                canvas.setShape("Rectangle")

                if(circleToggleButton.isChecked){
                    circleToggleButton.isChecked = false
                    circleToggleButton.setBackgroundResource(R.color.gray)
                }
                if(eraserToggleButton.isChecked){
                    eraserToggleButton.isChecked = false
                    eraserToggleButton.setBackgroundResource(R.color.gray)
                    canvas.toggleErase("OFF")
                }
            }
        }

        // Circle toggle button listener to toggle circle functionality on or off
        circleToggleButton.setOnClickListener{
            if(!circleToggleButton.isChecked){
                circleToggleButton.setBackgroundResource(R.color.gray)
                canvas.setShape("")
            }else{
                circleToggleButton.setBackgroundResource(R.color.white)
                canvas.setShape("Circle")

                if(rectangleToggleButton.isChecked){
                    rectangleToggleButton.isChecked = false
                    rectangleToggleButton.setBackgroundResource(R.color.gray)
                }
                if(eraserToggleButton.isChecked){
                    eraserToggleButton.isChecked = false
                    eraserToggleButton.setBackgroundResource(R.color.gray)
                    canvas.toggleErase("OFF")
                }
            }
        }
    }
}