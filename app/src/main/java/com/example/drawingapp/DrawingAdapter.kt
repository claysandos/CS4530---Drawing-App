package com.example.drawingapp

import android.view.LayoutInflater
import android.view.ViewGroup
import androidx.recyclerview.widget.RecyclerView
import com.example.drawingapp.databinding.ItemDrawingBinding

/**
 * Author: Clay Sandos, Noah Senesac, Minseo Kim
 * UIDs: u1461344, u1497967, u1430381
 * Course: CS4530 - Drawing App: Phase 2
 * Date: March 28, 2025
 *
 * RecyclerView DrawingAdapter class to:
 * - Adapt drawing items to recycler view
 * - Handle delete saved drawing functionality
 */
class DrawingAdapter(
    private var drawings: List<DrawingItem>,
    private val onDeleteDrawing: (drawingItem: DrawingItem) -> Unit,
    private val onDrawingClick: (drawingItem: DrawingItem) -> Unit
) : RecyclerView.Adapter<DrawingAdapter.ViewHolder>() {
    /**
     * Function to update the drawings list
     * @param updatedDrawingList - updated drawings list
     */
    fun updateDrawingList(updatedDrawingList: List<DrawingItem>) {
        drawings = updatedDrawingList
        notifyDataSetChanged()
    }

    inner class ViewHolder(val drawingItemBinding: ItemDrawingBinding) :
        RecyclerView.ViewHolder(drawingItemBinding.root)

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
        holder.drawingItemBinding.previewImage.setOnClickListener {
            onDrawingClick(drawingItem)
        }
        holder.drawingItemBinding.deleteButton.setOnClickListener {
            // Delete the saved drawing on delete button click
            onDeleteDrawing(drawingItem)
        }
    }

    override fun getItemCount(): Int = drawings.size
}