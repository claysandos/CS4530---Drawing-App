package com.example.drawingapp

import android.app.AlertDialog
import android.content.Intent
import android.graphics.Color
import android.os.Bundle
import android.widget.Button
import android.widget.ImageView
import android.widget.ToggleButton
import androidx.activity.viewModels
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
        ActivityDrawingBinding.inflate(layoutInflater)
    }

    // Obtain the DrawingViewModel for preserving the drawing state
    private val drawingViewModel: DrawingViewModel by viewModels()

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(activityDrawingBinding.root)

        // Back navigation
        val backButton = findViewById<Button>(R.id.backButton)

        // Canvas (custom view)
        val canvas = findViewById<ImageView>(R.id.canvas) as Canvas

        // Color buttons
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

        // -------------------
        // Observe ViewModel changes and update the Canvas
        // -------------------
        drawingViewModel.brushColor.observe(this) { newColor ->
            canvas.setBrushColor(newColor)
        }
        drawingViewModel.brushSize.observe(this) { newSize ->
            canvas.setBrushSize(newSize)
        }
        drawingViewModel.drawRectangle.observe(this) { isRect ->
            // Update the shape in the Canvas
            if (isRect) {
                canvas.setShape("Rectangle")
            } else {
                // If not rectangle, check if circle is active
                if (drawingViewModel.drawCircle.value == true) {
                    canvas.setShape("Circle")
                } else {
                    canvas.setShape("")
                }
            }
        }
        drawingViewModel.drawCircle.observe(this) { isCircle ->
            if (isCircle) {
                canvas.setShape("Circle")
            } else {
                if (drawingViewModel.drawRectangle.value == true) {
                    canvas.setShape("Rectangle")
                } else {
                    canvas.setShape("")
                }
            }
        }
        drawingViewModel.eraserOn.observe(this) { eraser ->
            if (eraser) {
                canvas.toggleErase("ON")
            } else {
                canvas.toggleErase("OFF")
            }
        }
        drawingViewModel.canvasEdited.observe(this) { edited ->
            // We could do something if needed when "edited" changes
        }
        // ... We could observe startX, startY, endX, endY, preview, etc., if you want

        // Let the Canvas bind to the ViewModel (so it can update the VM from onTouch)
        canvas.bindViewModel(drawingViewModel, this)

        // -------------------
        // Button Listeners
        // -------------------
        backButton.setOnClickListener {
            // Check if canvas has been edited
            if (drawingViewModel.canvasEdited.value == true) {
                savePrompt("NEW")
            } else {
                // Start MainActivity intent
                startActivity(Intent(this, MainActivity::class.java))
            }
        }

        // Example: color button sets ViewModel’s brushColor
        redButton.setOnClickListener {
            drawingViewModel.brushColor.value = Color.RED
            if (eraserToggleButton.isChecked) {
                eraserToggleButton.isChecked = false
            }
        }

        orangeButton.setOnClickListener {
            drawingViewModel.brushColor.value = Color.rgb(255, 165, 0) // orange
            if (eraserToggleButton.isChecked) {
                eraserToggleButton.isChecked = false
            }
        }

        yellowButton.setOnClickListener {
            drawingViewModel.brushColor.value = Color.YELLOW
            if (eraserToggleButton.isChecked) {
                eraserToggleButton.isChecked = false
            }
        }

        greenButton.setOnClickListener {
            drawingViewModel.brushColor.value = Color.GREEN
            if (eraserToggleButton.isChecked) {
                eraserToggleButton.isChecked = false
            }
        }

        tealButton.setOnClickListener {
            drawingViewModel.brushColor.value = Color.CYAN
            if (eraserToggleButton.isChecked) {
                eraserToggleButton.isChecked = false
            }
        }

        blueButton.setOnClickListener {
            drawingViewModel.brushColor.value = Color.BLUE
            if (eraserToggleButton.isChecked) {
                eraserToggleButton.isChecked = false
            }
        }

        purpleButton.setOnClickListener {
            drawingViewModel.brushColor.value = Color.MAGENTA
            if (eraserToggleButton.isChecked) {
                eraserToggleButton.isChecked = false
            }
        }

        blackButton.setOnClickListener {
            drawingViewModel.brushColor.value = Color.BLACK
            if (eraserToggleButton.isChecked) {
                eraserToggleButton.isChecked = false
            }
        }

        brushSizeSlider.addOnChangeListener { _, value, _ ->
            drawingViewModel.brushSize.value = value
        }

        // Eraser toggle
        eraserToggleButton.setOnCheckedChangeListener { _, isChecked ->
            drawingViewModel.eraserOn.value = isChecked
            // If turning on eraser, disable shapes
            if (isChecked) {
                // Toggle off shape UI
                if (rectangleToggleButton.isChecked) {
                    rectangleToggleButton.isChecked = false
                }
                if (circleToggleButton.isChecked) {
                    circleToggleButton.isChecked = false
                }
            }
        }

        // Rectangle toggle
        rectangleToggleButton.setOnCheckedChangeListener { _, isChecked ->
            drawingViewModel.drawRectangle.value = isChecked
            if (isChecked) {
                // Turn off circle and eraser
                if (circleToggleButton.isChecked) circleToggleButton.isChecked = false
                if (eraserToggleButton.isChecked) eraserToggleButton.isChecked = false
            }
        }

        // Circle toggle
        circleToggleButton.setOnCheckedChangeListener { _, isChecked ->
            drawingViewModel.drawCircle.value = isChecked
            if (isChecked) {
                // Turn off rectangle and eraser
                if (rectangleToggleButton.isChecked) rectangleToggleButton.isChecked = false
                if (eraserToggleButton.isChecked) eraserToggleButton.isChecked = false
            }
        }
    }

    /**
     * Method to display a save prompt to save new drawing or changes to existing drawing
     *
     * @param saveState - state representing whether the drawing already exists
     */
    fun savePrompt(saveState: String) {
        val builder = AlertDialog.Builder(this)
        if (saveState == "NEW") {
            builder.setTitle("Save Drawing")
                .setMessage("Do you want to save your new drawing?")
                .setCancelable(false)
                .setPositiveButton("Save") { dialog, _ ->
                    // TODO: implement your saving logic
                    // e.g., store into a database, or share to the MainViewModel
                    startActivity(Intent(this, MainActivity::class.java))
                }
                .setNegativeButton("Don't Save") { _, _ ->
                    // Start MainActivity intent
                    startActivity(Intent(this, MainActivity::class.java))
                }
                .setNeutralButton("Cancel") { dialog, _ ->
                    dialog.dismiss()
                }
        } else {
            builder.setTitle("Save Changes")
                .setMessage("Do you want to save your changes to your existing drawing?")
                .setCancelable(false)
                .setPositiveButton("Save") { dialog, _ ->
                    // TODO: implement your saving logic
                    startActivity(Intent(this, MainActivity::class.java))
                }
                .setNegativeButton("Don't Save") { _, _ ->
                    startActivity(Intent(this, MainActivity::class.java))
                }
                .setNeutralButton("Cancel") { dialog, _ ->
                    dialog.dismiss()
                }
        }
        val alert = builder.create()
        alert.show()
    }
}