package com.example.drawingapp

import android.content.Intent
import android.os.Bundle
import android.widget.Button
import androidx.appcompat.app.AppCompatActivity
import com.example.drawingapp.databinding.ActivityDrawingBinding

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

        val backButton = findViewById<Button>(R.id.backButton)

        backButton.setOnClickListener{
            // Start MainActivity intent
            startActivity(Intent(this, MainActivity::class.java))
        }
    }
}