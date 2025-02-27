package com.example.drawingapp

import android.app.AlertDialog
import android.content.Intent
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
    // View Binding
    private val binding: ActivityDrawingBinding by lazy {
        ActivityDrawingBinding.inflate(layoutInflater)
    }

    private val drawingViewModel: DrawingViewModel by viewModels()

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(binding.root)

        val backButton = binding.backButton

        // Custom View
        val canvasView = binding.canvas

        val redButton = binding.redButton
        val orangeButton = binding.orangeButton
        val yellowButton = binding.yellowButton
        val greenButton = binding.greenButton
        val tealButton = binding.tealButton
        val blueButton = binding.blueButton
        val purpleButton = binding.purpleButton
        val blackButton = binding.blackButton

        val brushSizeSlider = binding.brushSizeSlider

        val eraserToggleButton = binding.eraserToggleButton

        val rectangleToggleButton = binding.rectangleToggleButton
        val circleToggleButton = binding.circleToggleButton

        drawingViewModel.brushColor.observe(this) { color ->
            canvasView.setBrushColor(color)
        }

        drawingViewModel.brushSize.observe(this) { size ->
            canvasView.setBrushSize(size)
        }

        drawingViewModel.eraserOn.observe(this) { isEraserOn ->
            canvasView.toggleErase(isEraserOn)
        }

        drawingViewModel.shape.observe(this) { shape ->
            canvasView.setShape(shape)
        }

        backButton.setOnClickListener {
            if (canvasView.getCanvasEdited()) {
                savePrompt("NEW")
            } else {
                startActivity(Intent(this, MainActivity::class.java))
            }
        }

        redButton.setOnClickListener {
            drawingViewModel.setBrushColor(resources.getColor(R.color.red, null))
        }
        orangeButton.setOnClickListener {
            drawingViewModel.setBrushColor(resources.getColor(R.color.orange, null))
        }
        yellowButton.setOnClickListener {
            drawingViewModel.setBrushColor(resources.getColor(R.color.yellow, null))
        }
        greenButton.setOnClickListener {
            drawingViewModel.setBrushColor(resources.getColor(R.color.green, null))
        }
        tealButton.setOnClickListener {
            drawingViewModel.setBrushColor(resources.getColor(R.color.teal_700, null))
        }
        blueButton.setOnClickListener {
            drawingViewModel.setBrushColor(resources.getColor(R.color.blue, null))
        }
        purpleButton.setOnClickListener {
            drawingViewModel.setBrushColor(resources.getColor(R.color.purple_700, null))
        }
        blackButton.setOnClickListener {
            drawingViewModel.setBrushColor(resources.getColor(R.color.black, null))
        }

        brushSizeSlider.addOnChangeListener { slider, value, fromUser ->
            drawingViewModel.setBrushSize(value)
        }

        eraserToggleButton.setOnCheckedChangeListener { _, isChecked ->
            drawingViewModel.toggleEraser(isChecked)

            if (isChecked) {
                if (rectangleToggleButton.isChecked) {
                    rectangleToggleButton.isChecked = false
                }
                if (circleToggleButton.isChecked) {
                    circleToggleButton.isChecked = false
                }
            }
        }

        rectangleToggleButton.setOnCheckedChangeListener { _, isChecked ->
            if (isChecked) {
                drawingViewModel.setShape("Rectangle")
                if (circleToggleButton.isChecked) {
                    circleToggleButton.isChecked = false
                }
                if (eraserToggleButton.isChecked) {
                    eraserToggleButton.isChecked = false
                }
            } else {
                drawingViewModel.setShape("")
            }
        }

        circleToggleButton.setOnCheckedChangeListener { _, isChecked ->
            if (isChecked) {
                drawingViewModel.setShape("Circle")
                if (rectangleToggleButton.isChecked) {
                    rectangleToggleButton.isChecked = false
                }
                if (eraserToggleButton.isChecked) {
                    eraserToggleButton.isChecked = false
                }
            } else {
                drawingViewModel.setShape("")
            }
        }
    }

    fun savePrompt(saveState: String) {
        val builder = AlertDialog.Builder(this)
        if (saveState == "NEW") {
            builder.setTitle("Save Drawing")
                .setMessage("Do you want to save your new drawing?")
                .setCancelable(false)
                .setPositiveButton("Save") { dialog, id ->
                    // TODO: SAVE DRAWING
                }
                .setNegativeButton("Don't Save") { dialog, id ->
                    startActivity(Intent(this, MainActivity::class.java))
                }
                .setNeutralButton("Cancel") { dialog, id ->
                    dialog.dismiss()
                }
        } else {
            builder.setTitle("Save Changes")
                .setMessage("Do you want to save your changes to your existing drawing?")
                .setCancelable(false)
                .setPositiveButton("Save") { dialog, id ->
                    // TODO: SAVE CHANGES
                }
                .setNegativeButton("Don't Save") { dialog, id ->
                    startActivity(Intent(this, MainActivity::class.java))
                }
                .setNeutralButton("Cancel") { dialog, id ->
                    dialog.dismiss()
                }
        }
        val alert = builder.create()
        alert.show()
    }
}