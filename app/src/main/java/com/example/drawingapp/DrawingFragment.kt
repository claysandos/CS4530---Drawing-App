package com.example.drawingapp

import android.app.AlertDialog
import android.os.Bundle
import androidx.fragment.app.Fragment
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.core.graphics.drawable.toBitmap
import androidx.fragment.app.viewModels
import com.example.drawingapp.databinding.FragmentDrawingBinding

/**
 * Author: Clay Sandos, Noah Senesac, Kim
 * UIDs: u1461344,
 * Course: CS4530 - Drawing App: Phase 1
 * Date: February 23, 2025
 *
 * DrawingFragment class to:
 * - Display drawing canvas
 * - Handle toolbar functionality
 * - Handle save functionality
 */
class DrawingFragment : Fragment(R.layout.fragment_drawing) {
    // VM to hold brush properties
    private val drawingViewModel: DrawingViewModel by viewModels()

    override fun onCreateView(
        inflater: LayoutInflater, container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View {
        // Access to MainActivity navigation function
        val mainActivity = activity as? MainActivity

        // Get inflated fragment view binding
        val drawingBinding = FragmentDrawingBinding.inflate(inflater, container, false)

        // Back button listener to prompt the user to save and navigate back to saved drawings
        drawingBinding.backButton.setOnClickListener{
            if(drawingBinding.canvas.getCanvasEdited()){
                //savePrompt("NEW", drawingBinding, mainActivity)

                val builder = AlertDialog.Builder(context)
                builder.setTitle("Save Drawing")
                    .setMessage("Do you want to save your new drawing?")
                    .setCancelable(false)
                    .setPositiveButton("Save"){ dialog, id ->
                        val drawingTitle = drawingBinding.drawingTitle.text.toString()
                        if(drawingTitle == ""){
                            mainActivity?.viewModel?.addDrawing("Drawing ${mainActivity.viewModel.getNumDrawings() + 1}", drawingBinding.canvas.getBitMap())
                        }else{
                            mainActivity?.viewModel?.addDrawing(drawingTitle, drawingBinding.canvas.getBitMap())
                        }
                        // Navigate to DrawingListFragment
                        mainActivity?.navigateFragment(DrawingListFragment(), "Drawings")
                    }
                    .setNegativeButton("Don't Save"){ dialog, id ->
                        // Navigate to DrawingListFragment
                        mainActivity?.navigateFragment(DrawingListFragment(), "Drawings")
                    }
                    .setNeutralButton("Cancel"){ dialog, id ->
                        dialog.dismiss()
                    }
                val alert = builder.create()
                alert.show()
            }else{
                // Navigate to DrawingListFragment
                mainActivity?.navigateFragment(DrawingListFragment(), "Drawings")
            }
        }

        // Red button listener to change the brush color
        drawingBinding.redButton.setOnClickListener{
            drawingBinding.canvas.setBrushColor(drawingBinding.redButton.shadowColor)

            if(drawingBinding.eraserToggleButton.isChecked){
                drawingBinding.eraserToggleButton.isChecked = false
                drawingBinding.eraserToggleButton.setBackgroundResource(R.color.gray)
            }
        }

        // Orange button listener to change the brush color
        drawingBinding.orangeButton.setOnClickListener{
            drawingBinding.canvas.setBrushColor(drawingBinding.orangeButton.shadowColor)

            if(drawingBinding.eraserToggleButton.isChecked){
                drawingBinding.eraserToggleButton.isChecked = false
                drawingBinding.eraserToggleButton.setBackgroundResource(R.color.gray)
            }
        }

        // Yellow button listener to change the brush color
        drawingBinding.yellowButton.setOnClickListener{
            drawingBinding.canvas.setBrushColor(drawingBinding.yellowButton.shadowColor)

            if(drawingBinding.eraserToggleButton.isChecked){
                drawingBinding.eraserToggleButton.isChecked = false
                drawingBinding.eraserToggleButton.setBackgroundResource(R.color.gray)
            }
        }

        // Green button listener to change the brush color
        drawingBinding.greenButton.setOnClickListener{
            drawingBinding.canvas.setBrushColor(drawingBinding.greenButton.shadowColor)

            if(drawingBinding.eraserToggleButton.isChecked){
                drawingBinding.eraserToggleButton.isChecked = false
                drawingBinding.eraserToggleButton.setBackgroundResource(R.color.gray)
            }
        }

        // Teal button listener to change the brush color
        drawingBinding.tealButton.setOnClickListener{
            drawingBinding.canvas.setBrushColor(drawingBinding.tealButton.shadowColor)

            if(drawingBinding.eraserToggleButton.isChecked){
                drawingBinding.eraserToggleButton.isChecked = false
                drawingBinding.eraserToggleButton.setBackgroundResource(R.color.gray)
            }
        }

        // Blue button listener to change the brush color
        drawingBinding.blueButton.setOnClickListener{
            drawingBinding.canvas.setBrushColor(drawingBinding.blueButton.shadowColor)

            if(drawingBinding.eraserToggleButton.isChecked){
                drawingBinding.eraserToggleButton.isChecked = false
                drawingBinding.eraserToggleButton.setBackgroundResource(R.color.gray)
            }
        }

        // Purple button listener to change the brush color
        drawingBinding.purpleButton.setOnClickListener{
            drawingBinding.canvas.setBrushColor(drawingBinding.purpleButton.shadowColor)

            if(drawingBinding.eraserToggleButton.isChecked){
                drawingBinding.eraserToggleButton.isChecked = false
                drawingBinding.eraserToggleButton.setBackgroundResource(R.color.gray)
            }
        }

        // Black button listener to change the brush color
        drawingBinding.blackButton.setOnClickListener{
            drawingBinding.canvas.setBrushColor(drawingBinding.blackButton.shadowColor)

            if(drawingBinding.eraserToggleButton.isChecked){
                drawingBinding.eraserToggleButton.isChecked = false
                drawingBinding.eraserToggleButton.setBackgroundResource(R.color.gray)
            }
        }

        // Brush size slider listener to update the brush size
        drawingBinding.brushSizeSlider.addOnChangeListener{ slider, value, fromUser ->
            drawingBinding.canvas.setBrushSize(value)
        }

        // Eraser toggle button listener to toggle eraser functionality on or off
        drawingBinding.eraserToggleButton.setOnClickListener{
            if(!drawingBinding.eraserToggleButton.isChecked){
                drawingBinding.eraserToggleButton.setBackgroundResource(R.color.gray)
                drawingBinding.canvas.toggleErase(false)
            }else{
                drawingBinding.eraserToggleButton.setBackgroundResource(R.color.white)
                drawingBinding.canvas.toggleErase(true)

                if(drawingBinding.rectangleToggleButton.isChecked){
                    drawingBinding.rectangleToggleButton.isChecked = false
                    drawingBinding.rectangleToggleButton.setBackgroundResource(R.color.gray)
                    drawingBinding.canvas.setShape("")
                }
                if(drawingBinding.circleToggleButton.isChecked){
                    drawingBinding.circleToggleButton.isChecked = false
                    drawingBinding.circleToggleButton.setBackgroundResource(R.color.gray)
                    drawingBinding.canvas.setShape("")
                }
            }
        }

        // Rectangle toggle button listener to toggle rectangle functionality on or off
        drawingBinding.rectangleToggleButton.setOnClickListener{
            if(!drawingBinding.rectangleToggleButton.isChecked){
                drawingBinding.rectangleToggleButton.setBackgroundResource(R.color.gray)
                drawingBinding.canvas.setShape("")
            }else{
                drawingBinding.rectangleToggleButton.setBackgroundResource(R.color.white)
                drawingBinding.canvas.setShape("Rectangle")

                if(drawingBinding.circleToggleButton.isChecked){
                    drawingBinding.circleToggleButton.isChecked = false
                    drawingBinding.circleToggleButton.setBackgroundResource(R.color.gray)
                }
                if(drawingBinding.eraserToggleButton.isChecked){
                    drawingBinding.eraserToggleButton.isChecked = false
                    drawingBinding.eraserToggleButton.setBackgroundResource(R.color.gray)
                    drawingBinding.canvas.toggleErase(false)
                }
            }
        }

        // Circle toggle button listener to toggle circle functionality on or off
        drawingBinding.circleToggleButton.setOnClickListener{
            if(!drawingBinding.circleToggleButton.isChecked){
                drawingBinding.circleToggleButton.setBackgroundResource(R.color.gray)
                drawingBinding.canvas.setShape("")
            }else{
                drawingBinding.circleToggleButton.setBackgroundResource(R.color.white)
                drawingBinding.canvas.setShape("Circle")

                if(drawingBinding.rectangleToggleButton.isChecked){
                    drawingBinding.rectangleToggleButton.isChecked = false
                    drawingBinding.rectangleToggleButton.setBackgroundResource(R.color.gray)
                }
                if(drawingBinding.eraserToggleButton.isChecked){
                    drawingBinding.eraserToggleButton.isChecked = false
                    drawingBinding.eraserToggleButton.setBackgroundResource(R.color.gray)
                    drawingBinding.canvas.toggleErase(false)
                }
            }
        }
        // Inflate the layout for this fragment
        return drawingBinding.root
    }

    /**
     * Method to display a save prompt to save new drawing or changes to existing drawing
     *
     * @param saveState - state representing whether the drawing already exists
     */
    fun savePrompt(saveState: String, drawingBinding: FragmentDrawingBinding, mainActivity: MainActivity?){
        val builder = AlertDialog.Builder(context)
        if(saveState == "NEW"){
            builder.setTitle("Save Drawing")
                .setMessage("Do you want to save your new drawing?")
                .setCancelable(false)
                .setPositiveButton("Save"){ dialog, id ->
                    mainActivity?.viewModel?.addDrawing("TEST", drawingBinding.canvas.drawable.toBitmap(20, 20))
                    // Navigate to DrawingListFragment
                    mainActivity?.navigateFragment(DrawingListFragment(), "Drawings")
                }
                .setNegativeButton("Don't Save"){ dialog, id ->
                    // Navigate to DrawingListFragment
                    mainActivity?.navigateFragment(DrawingListFragment(), "Drawings")
                }
                .setNeutralButton("Cancel"){ dialog, id ->
                    dialog.dismiss()
                }
        }else{
            builder.setTitle("Save Changes")
                .setMessage("Do you want to save your changes to your existing drawing?")
                .setCancelable(false)
                .setPositiveButton("Save"){ dialog, id ->
                    // SAVE CHANGES TO DRAWING
                }
                .setNegativeButton("Don't Save"){ dialog, id ->
                    // Navigate to DrawingListFragment
                    mainActivity?.navigateFragment(DrawingListFragment(), "Drawings")
                }
                .setNeutralButton("Cancel"){ dialog, id ->
                    dialog.dismiss()
                }
        }
        val alert = builder.create()
        alert.show()
    }
}