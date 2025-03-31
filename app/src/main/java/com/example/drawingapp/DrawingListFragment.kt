package com.example.drawingapp

import android.os.Bundle
import android.util.Log
import androidx.fragment.app.Fragment
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.Button
import android.widget.ImageView
import android.widget.TextView
import androidx.compose.foundation.indication
import androidx.compose.foundation.interaction.MutableInteractionSource
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.itemsIndexed
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.material.Button
import androidx.compose.material.ButtonDefaults
import androidx.compose.material.Text
import androidx.compose.material.ripple.LocalRippleTheme
import androidx.compose.material.ripple.RippleAlpha
import androidx.compose.material.ripple.RippleTheme
import androidx.compose.material.ripple.rememberRipple
import androidx.compose.runtime.Composable
import androidx.compose.runtime.CompositionLocalProvider
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.mutableStateListOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.toMutableStateList
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.ComposeView
import androidx.compose.ui.platform.ViewCompositionStrategy
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.unit.dp
import androidx.compose.ui.viewinterop.AndroidView
import androidx.constraintlayout.widget.ConstraintLayout
import androidx.lifecycle.Lifecycle
import androidx.lifecycle.lifecycleScope
import androidx.lifecycle.repeatOnLifecycle
import androidx.navigation.fragment.findNavController
import androidx.recyclerview.widget.GridLayoutManager
import com.example.drawingapp.databinding.FragmentDrawingListBinding
import kotlinx.coroutines.launch

/**
 * Author: Clay Sandos, Noah Senesac, Minseo Kim
 * UIDs: u1461344, u1497967, u1430381
 * Course: CS4530 - Drawing App: Phase 2
 * Date: March 28, 2025
 *
 * DrawingListFragment class to:
 * - Display composable drawing list
 * - Navigate to DrawingFragment on "New" button click
 * - Load a saved drawing in Drawing Fragment on "Edit" button click
 * - Remove a saved drawing on "Delete" button click
 */
class DrawingListFragment : Fragment(R.layout.fragment_drawing_list) {
    override fun onCreateView(
        inflater: LayoutInflater, container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View {
        // Access to MainActivity navigation function
        val mainActivity = activity as? MainActivity

        val composeView = ComposeView(requireContext())

        composeView.apply {
            setViewCompositionStrategy(ViewCompositionStrategy.DisposeOnViewTreeLifecycleDestroyed)

            setContent {
                var interactionSource = remember { MutableInteractionSource() }

                val whiteRippleTheme = object : RippleTheme {
                    @Composable
                    override fun defaultColor(): Color = Color.White

                    @Composable
                    override fun rippleAlpha(): RippleAlpha = RippleAlpha(
                        pressedAlpha = 1.0f, // Adjust as needed
                        focusedAlpha = 0.3f,  // Adjust as needed
                        draggedAlpha = 0.3f,  // Adjust as needed
                        hoveredAlpha = 0.3f   // Adjust as needed
                    )
                }

                Column {
                    // New Button
                    CompositionLocalProvider(LocalRippleTheme provides whiteRippleTheme) {
                        Button(
                            onClick = {
                                // Navigate to DrawingFragment
                                findNavController().navigate(R.id.action_drawingListFragment_to_drawingFragment)
                            },
                            colors = ButtonDefaults.buttonColors(
                                backgroundColor = Color(0xFFB70202), // Button background color
                                contentColor = Color.White  // Button text color
                            ),
                            shape = CircleShape,
                            modifier = Modifier
                                .testTag("NewComposeButton")
                                .padding(top = 3.dp)
                                .size(88.dp, 42.dp) // Set the size for the circular button
                                .indication(interactionSource, rememberRipple(color = Color.White)),
                            interactionSource = interactionSource // Set custom ripple color

                        ) {
                            Text("New")
                        }
                    }

                    // Get all facts from the database through the VM
                    val allDrawings = mainActivity?.viewModel?.observableDrawingList?.collectAsState()?.value?.toMutableStateList()

                    // Drawings List
                    if (!allDrawings?.isEmpty()!!) {
                        LazyColumn(
                            verticalArrangement = Arrangement.spacedBy(4.dp), modifier = Modifier
                                .testTag("ComposeList")
                                .align(Alignment.CenterHorizontally),
                        ) {
                            itemsIndexed(items = allDrawings, key = { _, item -> item.hashCode() }) { index, drawingItem ->
                                DrawingItemRow(drawingItem = drawingItem,
                                    onEditClick = { item ->
                                        mainActivity?.viewModel?.updateClickedDrawing(drawingItem)
                                        // Navigate to DrawingFragment
                                        findNavController().navigate(R.id.action_drawingListFragment_to_drawingFragment)
                                    },
                                    onDeleteClick = { item ->
                                        mainActivity?.viewModel?.removeDrawing(drawingItem)
                                    })
                            }
                        }
                    }
                }
            }
        }

        // Get inflated fragment view binding
        val drawingListBinding = FragmentDrawingListBinding.inflate(inflater, container, false)

        // Get drawing list recycler
        val drawingListRecycler = drawingListBinding.recyclerView

        // Get DrawingListAdapter with callback function to remove a saved drawing
        val drawingListAdapter = DrawingAdapter(listOf(), {
            // Delete saved drawing
            //mainActivity?.viewModel?.removeDrawing(it)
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
        //return drawingListBinding.root
        return composeView
    }
}

@Composable
fun DrawingItemRow(drawingItem: DrawingItem, modifier: Modifier = Modifier,
                   onDeleteClick: (DrawingItem) -> Unit, onEditClick: (DrawingItem) -> Unit) {
    //var testTagName = ""
    //Text(text = "Name: ${drawingItem.name}", modifier = modifier)
    // Use AndroidView to inflate the XML layout
    AndroidView(
        factory = { context ->
            // Inflate the XML layout
            val view = LayoutInflater.from(context).inflate(R.layout.item_drawing, null) as ConstraintLayout

            // Find the TextViews in the XML layout and set their text dynamically
            val drawingName = view.findViewById<TextView>(R.id.nameText)
            val drawingImage = view.findViewById<ImageView>(R.id.previewImage)
            val deleteButton = view.findViewById<Button>(R.id.deleteButton)
            val editButton = view.findViewById<Button>(R.id.editButton)

            // Set the content dynamically based on the DrawingItem
            drawingName.text = drawingItem.name
            drawingImage.setImageBitmap(drawingItem.drawing)

            editButton.setOnClickListener{
                onEditClick(drawingItem)
            }

            deleteButton.setOnClickListener{
                //mainActivity.viewModel.cli
                onDeleteClick(drawingItem)
                //mainActivity?.viewModel?.removeDrawing(drawingItem)
            }

            // Optionally, you can set padding or other properties if needed
            view.setPadding(16, 0, 0, 0)

            view // Return the inflated view
        },
        modifier = modifier
            .testTag("tag_" + drawingItem.name)
    )
}