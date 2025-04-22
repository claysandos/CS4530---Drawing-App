package com.example.drawingapp

import android.app.AlertDialog
import android.graphics.Bitmap
import android.os.Bundle
import androidx.fragment.app.Fragment
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.Toast
import androidx.fragment.app.viewModels
import androidx.lifecycle.Lifecycle
import androidx.lifecycle.lifecycleScope
import androidx.lifecycle.repeatOnLifecycle
import com.example.drawingapp.databinding.FragmentDrawingBinding
import kotlinx.coroutines.launch
import androidx.navigation.fragment.findNavController

/**
 * Author: Clay Sandos, Noah Senesac, Minseo Kim
 * UIDs: u1461344, u1497967, u1430381
 * Course: CS4530 - Drawing App: Phase 2
 * Date: March 28, 2025
 *
 * DrawingFragment class to:
 * - Display drawing canvas
 * - Handle toolbar functionality
 * - Handle save functionality
 */
class DrawingFragment : Fragment(R.layout.fragment_drawing) {
    // VM to hold brush properties
    // private val drawingViewModel: DrawingViewModel by viewModels()

    // JNI function declarations
    private external fun toGreyscale(bitmap: Bitmap?)
    private external fun invertColors(bitmap: Bitmap?)

    override fun onCreateView(
        inflater: LayoutInflater, container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View {
        // Access to MainActivity navigation function
        val mainActivity = activity as? MainActivity

        // Get inflated fragment view binding
        val drawingBinding = FragmentDrawingBinding.inflate(inflater, container, false)

        // Load .cpp library from cmake
        System.loadLibrary("native-lib")

        if (drawingBinding.canvas.getCanvasSaved() == null) {
            // Coroutine to update currently clicked drawing
            viewLifecycleOwner.lifecycleScope.launch {
                // Repeat on lifecycle started
                viewLifecycleOwner.lifecycle.repeatOnLifecycle(Lifecycle.State.STARTED) {
                    // Use currently clicked drawing flow
                    mainActivity?.viewModel?.observableClickedDrawing?.collect {
                        if (it.name != "Default") {
                            val savedDrawingToEdit: Bitmap = Bitmap.createBitmap(it.drawing!!)
                            drawingBinding.canvas.setBitMap(savedDrawingToEdit, it.name)
                            drawingBinding.drawingTitle.setText(it.name)

                            mainActivity.viewModel.updateClickedDrawing(
                                DrawingItem(
                                    "Default",
                                    Bitmap.createBitmap(500, 500, Bitmap.Config.ARGB_8888)
                                )
                            )
                        }
                    }
                }
            }
        }

        // "Back" button listener to navigate back to saved drawings
        drawingBinding.backButton.setOnClickListener {
            // Navigate to DrawingListFragment
            findNavController().navigate(R.id.action_drawingFragment_to_drawingListFragment)
        }

        // "Save" button listener to prompt the user to save and navigate back to saved drawings
        drawingBinding.saveButton.setOnClickListener {
            // Get the current drawing title
            val drawingTitle = drawingBinding.drawingTitle.text.toString()

            // Drawing must have title to save
            if (drawingTitle == "") {
                Toast.makeText(context, "Enter a title to save your drawing.", Toast.LENGTH_SHORT)
                    .show()
                return@setOnClickListener
            }

            // Save drawing title changes to saved drawing
            if (drawingTitle != drawingBinding.canvas.getCanvasSaved()) {
                drawingBinding.canvas.setCanvasEdited(true)
            }

            // If canvas was edited, prompt user to save
            if (drawingBinding.canvas.getCanvasEdited()) {
                if (drawingBinding.canvas.getCanvasSaved() == null) {
                    savePrompt("NEW", drawingBinding)
                } else {
                    savePrompt("CHANGED", drawingBinding)
                }
            } else {
                // Navigate to DrawingListFragment
                findNavController().navigate(R.id.action_drawingFragment_to_drawingListFragment)
            }
        }

        // Red button listener to change the brush color
        drawingBinding.redButton.setOnClickListener {
            drawingBinding.canvas.setBrushColor(drawingBinding.redButton.shadowColor)

            if (drawingBinding.eraserToggleButton.isChecked) {
                drawingBinding.eraserToggleButton.isChecked = false
                drawingBinding.eraserToggleButton.setBackgroundResource(R.color.gray)
            }
        }

        // Orange button listener to change the brush color
        drawingBinding.orangeButton.setOnClickListener {
            drawingBinding.canvas.setBrushColor(drawingBinding.orangeButton.shadowColor)

            if (drawingBinding.eraserToggleButton.isChecked) {
                drawingBinding.eraserToggleButton.isChecked = false
                drawingBinding.eraserToggleButton.setBackgroundResource(R.color.gray)
            }
        }

        // Yellow button listener to change the brush color
        drawingBinding.yellowButton.setOnClickListener {
            drawingBinding.canvas.setBrushColor(drawingBinding.yellowButton.shadowColor)

            if (drawingBinding.eraserToggleButton.isChecked) {
                drawingBinding.eraserToggleButton.isChecked = false
                drawingBinding.eraserToggleButton.setBackgroundResource(R.color.gray)
            }
        }

        // Green button listener to change the brush color
        drawingBinding.greenButton.setOnClickListener {
            drawingBinding.canvas.setBrushColor(drawingBinding.greenButton.shadowColor)

            if (drawingBinding.eraserToggleButton.isChecked) {
                drawingBinding.eraserToggleButton.isChecked = false
                drawingBinding.eraserToggleButton.setBackgroundResource(R.color.gray)
            }
        }

        // Teal button listener to change the brush color
        drawingBinding.tealButton.setOnClickListener {
            drawingBinding.canvas.setBrushColor(drawingBinding.tealButton.shadowColor)

            if (drawingBinding.eraserToggleButton.isChecked) {
                drawingBinding.eraserToggleButton.isChecked = false
                drawingBinding.eraserToggleButton.setBackgroundResource(R.color.gray)
            }
        }

        // Blue button listener to change the brush color
        drawingBinding.blueButton.setOnClickListener {
            drawingBinding.canvas.setBrushColor(drawingBinding.blueButton.shadowColor)

            if (drawingBinding.eraserToggleButton.isChecked) {
                drawingBinding.eraserToggleButton.isChecked = false
                drawingBinding.eraserToggleButton.setBackgroundResource(R.color.gray)
            }
        }

        // Purple button listener to change the brush color
        drawingBinding.purpleButton.setOnClickListener {
            drawingBinding.canvas.setBrushColor(drawingBinding.purpleButton.shadowColor)

            if (drawingBinding.eraserToggleButton.isChecked) {
                drawingBinding.eraserToggleButton.isChecked = false
                drawingBinding.eraserToggleButton.setBackgroundResource(R.color.gray)
            }
        }

        // Black button listener to change the brush color
        drawingBinding.blackButton.setOnClickListener {
            drawingBinding.canvas.setBrushColor(drawingBinding.blackButton.shadowColor)

            if (drawingBinding.eraserToggleButton.isChecked) {
                drawingBinding.eraserToggleButton.isChecked = false
                drawingBinding.eraserToggleButton.setBackgroundResource(R.color.gray)
            }
        }

        // Brush size slider listener to update the brush size
        drawingBinding.brushSizeSlider.addOnChangeListener { _, value, _ ->
            drawingBinding.canvas.setBrushSize(value)
        }

        // Eraser toggle button listener to toggle eraser functionality on or off
        drawingBinding.eraserToggleButton.setOnClickListener {
            if (!drawingBinding.eraserToggleButton.isChecked) {
                drawingBinding.eraserToggleButton.setBackgroundResource(R.color.gray)
                drawingBinding.canvas.toggleErase(false)
            } else {
                drawingBinding.eraserToggleButton.setBackgroundResource(R.color.white)
                drawingBinding.canvas.toggleErase(true)

                if (drawingBinding.rectangleToggleButton.isChecked) {
                    drawingBinding.rectangleToggleButton.isChecked = false
                    drawingBinding.rectangleToggleButton.setBackgroundResource(R.color.gray)
                    drawingBinding.canvas.setShape("")
                }
                if (drawingBinding.circleToggleButton.isChecked) {
                    drawingBinding.circleToggleButton.isChecked = false
                    drawingBinding.circleToggleButton.setBackgroundResource(R.color.gray)
                    drawingBinding.canvas.setShape("")
                }
            }
        }

        // Rectangle toggle button listener to toggle rectangle functionality on or off
        drawingBinding.rectangleToggleButton.setOnClickListener {
            if (!drawingBinding.rectangleToggleButton.isChecked) {
                drawingBinding.rectangleToggleButton.setBackgroundResource(R.color.gray)
                drawingBinding.canvas.setShape("")
            } else {
                drawingBinding.rectangleToggleButton.setBackgroundResource(R.color.white)
                drawingBinding.canvas.setShape("Rectangle")

                if (drawingBinding.circleToggleButton.isChecked) {
                    drawingBinding.circleToggleButton.isChecked = false
                    drawingBinding.circleToggleButton.setBackgroundResource(R.color.gray)
                }
                if (drawingBinding.eraserToggleButton.isChecked) {
                    drawingBinding.eraserToggleButton.isChecked = false
                    drawingBinding.eraserToggleButton.setBackgroundResource(R.color.gray)
                    drawingBinding.canvas.toggleErase(false)
                }
            }
        }

        // Circle toggle button listener to toggle circle functionality on or off
        drawingBinding.circleToggleButton.setOnClickListener {
            if (!drawingBinding.circleToggleButton.isChecked) {
                drawingBinding.circleToggleButton.setBackgroundResource(R.color.gray)
                drawingBinding.canvas.setShape("")
            } else {
                drawingBinding.circleToggleButton.setBackgroundResource(R.color.white)
                drawingBinding.canvas.setShape("Circle")

                if (drawingBinding.rectangleToggleButton.isChecked) {
                    drawingBinding.rectangleToggleButton.isChecked = false
                    drawingBinding.rectangleToggleButton.setBackgroundResource(R.color.gray)
                }
                if (drawingBinding.eraserToggleButton.isChecked) {
                    drawingBinding.eraserToggleButton.isChecked = false
                    drawingBinding.eraserToggleButton.setBackgroundResource(R.color.gray)
                    drawingBinding.canvas.toggleErase(false)
                }
            }
        }

        // JNI method additions
        drawingBinding.greyscaleButton.setOnClickListener{
            toGreyscale(drawingBinding.canvas.getBitMap())
        }
        drawingBinding.invertButton.setOnClickListener{
            invertColors(drawingBinding.canvas.getBitMap())
        }

        // Inflate the layout for this fragment
        return drawingBinding.root
    }

    /**
     * Private helper function to display a save prompt to save new drawing or changes to existing drawing
     *
     * @param saveState - state representing whether the drawing already exists
     */
    private fun savePrompt(saveState: String, drawingBinding: FragmentDrawingBinding) {
        // Access to MainActivity navigation function
        val mainActivity = activity as? MainActivity
        // Get the current drawing title
        val drawingTitle = drawingBinding.drawingTitle.text.toString()

        val builder = AlertDialog.Builder(context)
        if (saveState == "NEW") {
            builder.setTitle("Save Drawing")
                .setMessage("Do you want to save your new drawing?")
                .setCancelable(false)
                .setPositiveButton("Save") { _, _ ->
                    mainActivity?.viewModel?.addDrawing(
                        drawingTitle,
                        drawingBinding.canvas.getBitMap()
                    )
                    // Navigate to DrawingListFragment
                    findNavController().navigate(R.id.action_drawingFragment_to_drawingListFragment)
                }
                .setNeutralButton("Cancel") { dialog, _ ->
                    dialog.dismiss()
                }
        } else {
            builder.setTitle("Save Changes")
                .setMessage("Do you want to save these changes to your existing drawing?")
                .setCancelable(false)
                .setPositiveButton("Save") { _, _ ->
                    mainActivity?.viewModel?.replaceDrawing(
                        drawingBinding.canvas.getCanvasSaved()!!,
                        DrawingItem(drawingTitle, drawingBinding.canvas.getBitMap())
                    )
                    // Navigate to DrawingListFragment
                    findNavController().navigate(R.id.action_drawingFragment_to_drawingListFragment)
                }
                .setNeutralButton("Cancel") { dialog, _ ->
                    dialog.dismiss()
                }
        }
        val alert = builder.create()
        alert.show()
    }
}