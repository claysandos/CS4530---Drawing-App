package com.example.drawingapp

import android.view.LayoutInflater
import android.view.ViewGroup
import androidx.recyclerview.widget.RecyclerView
import com.example.drawingapp.databinding.ItemDrawingBinding

// RecyclerView Adapter for displaying drawing items
class DrawingAdapter(
    private var drawings: List<DrawingItem>,
    private val onDeleteDrawing: (drawingItem: DrawingItem) -> Unit
) : RecyclerView.Adapter<DrawingAdapter.ViewHolder>() {
    /**
     * Function to update the drawings list
     * @param updatedDrawingList - updated drawings list
     */
    fun updateDrawingList(updatedDrawingList: List<DrawingItem>) {
        drawings = updatedDrawingList
        notifyDataSetChanged()
    }

    inner class ViewHolder(val drawingItemBinding: ItemDrawingBinding) : RecyclerView.ViewHolder(drawingItemBinding.root)

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): ViewHolder {
        return ViewHolder(
            ItemDrawingBinding.inflate(
                LayoutInflater.from(parent.context),
                parent,
                false
            )
        )
    }

    override fun onBindViewHolder(holder: ViewHolder, position: Int) {
        val drawingItem = drawings[position]

        holder.drawingItemBinding.previewImage.setImageBitmap(drawingItem.drawing)
        holder.drawingItemBinding.nameText.text = drawingItem.name
        holder.drawingItemBinding.deleteButton.setOnClickListener {
            // Trigger the provided lambda when the options button is clicked
            onDeleteDrawing(drawingItem)
        }
    }

    override fun getItemCount(): Int = drawings.size
}