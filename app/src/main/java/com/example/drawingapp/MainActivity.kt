package com.example.drawingapp

import android.content.Intent
import android.os.Bundle
import android.widget.Button
import android.widget.Toast
import androidx.activity.viewModels
import androidx.appcompat.app.AppCompatActivity
import androidx.recyclerview.widget.GridLayoutManager
import androidx.recyclerview.widget.RecyclerView

/**
 * MainActivity of the drawing app.
 * Displays 2 rows of pictures with thumbnails and button to edit, remove, or share them.
 */
class MainActivity : AppCompatActivity() {

    // Obtain ViewModel instance
    private val viewModel: MainViewModel by viewModels()

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        // Set the content view to the main screen layout
        setContentView(R.layout.activity_main)

        // Setup the "New" button
        val newButton = findViewById<Button>(R.id.newButton)

        newButton.setOnClickListener {
            // !!! Placeholder code !!! DELETE THIS!!!
            Toast.makeText(this, "Switch to DrawingActivity", Toast.LENGTH_SHORT).show()

            // Start DrawingActivity intent
            startActivity(Intent(this, DrawingActivity::class.java))
        }

        // Setup RecyclerView for displaying drawing previews in 2 columns
        val recyclerView = findViewById<RecyclerView>(R.id.recyclerView)
        recyclerView.layoutManager = GridLayoutManager(this, 2)

        // Observe the drawing list from the ViewModel
        viewModel.drawingList.observe(this) { list ->
            recyclerView.adapter = DrawingAdapter(list) { drawingItem ->
                // Handle options button click (for Delete/Share functionality)
                Toast.makeText(this, "Options clicked for ${drawingItem.name}", Toast.LENGTH_SHORT).show()
            }
        }
    }
}