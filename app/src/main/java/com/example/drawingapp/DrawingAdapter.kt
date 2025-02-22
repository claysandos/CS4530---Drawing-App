package com.example.drawingapp

import android.graphics.drawable.Drawable
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.Button
import android.widget.ImageView
import android.widget.TextView
import androidx.recyclerview.widget.RecyclerView

/**
 *  Data class representing a drawing item
 */
data class DrawingItem(val name: String, val drawable: Drawable)

// RecyclerView Adapter for displaying drawing items
class DrawingAdapter(
    private val drawings: List<DrawingItem>,
    private val onOptionsClick: (DrawingItem) -> Unit
) : RecyclerView.Adapter<DrawingAdapter.DrawingViewHolder>() {

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): DrawingViewHolder {
        val view = LayoutInflater.from(parent.context)
            .inflate(R.layout.item_drawing, parent, false)

        return DrawingViewHolder(view)
    }

    override fun onBindViewHolder(holder: DrawingViewHolder, position: Int) {
        val drawingItem = drawings[position]
        holder.bind(drawingItem)
        holder.optionsButton.setOnClickListener {
            // Trigger the provided lambda when the options button is clicked
            onOptionsClick(drawingItem)
        }
    }

    override fun getItemCount(): Int = drawings.size

    class DrawingViewHolder(itemView: View) : RecyclerView.ViewHolder(itemView) {
        val previewImage: ImageView = itemView.findViewById(R.id.previewImage)
        val nameText: TextView = itemView.findViewById(R.id.nameText)
        val optionsButton: Button = itemView.findViewById(R.id.optionsButton)

        fun bind(drawing: DrawingItem) {
            // Set the image and name for the drawing item
            previewImage.setImageDrawable(drawing.drawable)
            nameText.text = drawing.name
        }
    }
}