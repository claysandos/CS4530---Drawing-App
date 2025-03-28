package com.example.drawingapp

import android.os.Bundle
import androidx.fragment.app.Fragment
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.Toast
import androidx.lifecycle.Lifecycle
import androidx.lifecycle.lifecycleScope
import androidx.lifecycle.repeatOnLifecycle
import androidx.navigation.fragment.findNavController
import androidx.recyclerview.widget.GridLayoutManager
import com.example.drawingapp.databinding.FragmentDrawingListBinding
import kotlinx.coroutines.launch

/**
 * Author: Clay Sandos, Noah Senesac, Kim
 * UIDs: u1461344, u1497967,
 * Course: CS4530 - Drawing App: Phase 1
 * Date: February 23, 2025
 *
 * DrawingListFragment class to:
 * - Display drawing list recycler view
 * - Navigate to DrawingFragment on "New" button click
 * - Remove a saved drawing on "Delete" button click
 */
class DrawingListFragment : Fragment(R.layout.fragment_drawing_list) {
    override fun onCreateView(
        inflater: LayoutInflater, container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View {
        // Access to MainActivity navigation function
        val mainActivity = activity as? MainActivity

        // Get inflated fragment view binding
        val drawingListBinding = FragmentDrawingListBinding.inflate(inflater, container, false)

        // Get drawing list recycler
        val drawingListRecycler = drawingListBinding.recyclerView

        // Get DrawingListAdapter with callback function to remove a saved drawing
        val drawingListAdapter = DrawingAdapter(listOf(), {
            // Delete saved drawing
            mainActivity?.viewModel?.removeDrawing(it)
        }, {
            mainActivity?.viewModel?.updateClickedDrawing(
                DrawingItem(
                    it.name,
                    it.drawing
                )
            )
            findNavController().navigate(R.id.action_drawingListFragment_to_drawingFragment)
        })

        // Setup RecyclerView for displaying drawing previews in 2 columns
        drawingListRecycler.layoutManager = GridLayoutManager(context, 2)
        // Set adapter
        drawingListRecycler.adapter = drawingListAdapter

        // Coroutine to update drawing list recycler
        viewLifecycleOwner.lifecycleScope.launch {
            // Repeat on lifecycle started
            viewLifecycleOwner.lifecycle.repeatOnLifecycle(Lifecycle.State.STARTED) {
                // Use drawing list flow
                mainActivity?.viewModel?.observableDrawingList?.collect {
                    // Use drawing list adapter
                    drawingListAdapter.updateDrawingList(it)
                }
            }
        }

        // New button listener to navigate to DrawingFragment
        drawingListBinding.newButton.setOnClickListener {
            // Navigate to DrawingFragment
            findNavController().navigate(R.id.action_drawingListFragment_to_drawingFragment)
        }

        // Inflate the layout for this fragment
        return drawingListBinding.root
    }
}