package com.example.drawingapp

import android.app.AlertDialog
import android.os.Bundle
import androidx.fragment.app.Fragment
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.Button
import android.widget.ImageButton
import android.widget.ImageView
import android.widget.TextView
import android.widget.Toast
import androidx.compose.foundation.indication
import androidx.compose.foundation.interaction.MutableInteractionSource
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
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
import androidx.navigation.fragment.findNavController

/**
 * Author: Clay Sandos, Noah Senesac, Minseo Kim
 * UIDs: u1461344, u1497967, u1430381
 * Course: CS4530 - Drawing App: Phase 2
 * Date: March 28, 2025
 *
 * DrawingListFragment class to:
 * - Display composable drawing list
 * - Navigate to DrawingFragment on "New" button click
 * - Navigate to CommunityDrawingFragment on "Community Drawings" button click
 * - Load a saved drawing in DrawingFragment on "Edit" button click
 * - Remove a saved drawing on "Delete" button click
 * - Share a saved drawing to the server on "Share Button" click
 */
class DrawingListFragment : Fragment() {
    override fun onCreateView(
        inflater: LayoutInflater, container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View {
        // Access to MainActivity navigation function
        val mainActivity = activity as? MainActivity
        // ComposeView to display composable list in the fragment
        val composeView = ComposeView(requireContext())

        composeView.apply {
            setViewCompositionStrategy(ViewCompositionStrategy.DisposeOnViewTreeLifecycleDestroyed)

            setContent {
                // White ripple effect source for buttons
                val interactionSource = remember { MutableInteractionSource() }
                val whiteRippleTheme = object : RippleTheme {
                    @Composable
                    override fun defaultColor(): Color = Color.White

                    @Composable
                    override fun rippleAlpha(): RippleAlpha = RippleAlpha(
                        pressedAlpha = 1.0f,
                        focusedAlpha = 0.3f,
                        draggedAlpha = 0.3f,
                        hoveredAlpha = 0.3f
                    )
                }

                // User authentication status
                val userAuthentication =
                    mainActivity?.viewModel?.observableUserAuthenticationStatus?.collectAsState()?.value

                Box {
                    // "New" Button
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
                                .padding(top = 3.dp, bottom = 3.dp)
                                .align(Alignment.TopStart)
                                .size(88.dp, 42.dp) // Set the size for the circular button
                                .indication(interactionSource, rememberRipple(color = Color.White)),
                            interactionSource = interactionSource
                        )
                        {
                            Text("New")
                        }

                        Button(
                            onClick = {
                                // Navigate to CommunityDrawingListFragment
                                findNavController().navigate(R.id.action_drawingListFragment_to_communityDrawingListFragment)
                            },
                            colors = ButtonDefaults.buttonColors(
                                backgroundColor = Color(0xFFB70202), // Button background color
                                contentColor = Color.White  // Button text color
                            ),
                            shape = CircleShape,
                            modifier = Modifier
                                .testTag("NavigateToCommunityDrawingsButton")
                                .padding(top = 3.dp)
                                .align(Alignment.TopEnd)
                                .size(220.dp, 42.dp) // Set the size for the circular button
                                .indication(interactionSource, rememberRipple(color = Color.White)),
                            interactionSource = interactionSource
                        )
                        {
                            Text("Community Drawings")
                        }
                    }

                    Box(modifier = Modifier.padding(top = 50.dp, start = 130.dp)) {
                        // Get all facts from the database through the VM
                        val allDrawings =
                            mainActivity?.viewModel?.observableDrawingList?.collectAsState()?.value?.toMutableStateList()

                        // Drawings List
                        if (!allDrawings?.isEmpty()!!) {
                            LazyColumn(
                                verticalArrangement = Arrangement.spacedBy(4.dp),
                                modifier = Modifier
                                    .testTag("ComposeList")
                                    .align(Alignment.Center),
                            ) {
                                itemsIndexed(
                                    items = allDrawings,
                                    key = { _, item -> item.hashCode() }) { _, drawingItem ->
                                    DrawingItemRow(drawingItem = drawingItem,
                                        onEditClick = { _ ->
                                            mainActivity.viewModel.updateClickedDrawing(drawingItem)
                                            // Navigate to DrawingFragment
                                            findNavController().navigate(R.id.action_drawingListFragment_to_drawingFragment)
                                        },
                                        onDeleteClick = { _ ->
                                            mainActivity.viewModel.removeDrawing(drawingItem)
                                        },
                                        onShareClick = { item ->
                                            if (!userAuthentication!!) {
                                                val builder = AlertDialog.Builder(context)
                                                builder.setTitle("Log In")
                                                    .setMessage("You must be logged in to share drawings, navigate to log-in page?")
                                                    .setCancelable(false)
                                                    .setPositiveButton("Yes") { _, _ ->
                                                        // Navigate to CommunityDrawingListFragment
                                                        mainActivity.viewModel.shareToServer(item)
                                                        findNavController().navigate(R.id.action_drawingListFragment_to_communityDrawingListFragment)
                                                    }
                                                    .setNeutralButton("Cancel") { dialog, _ ->
                                                        dialog.dismiss()
                                                    }
                                                val alert = builder.create()
                                                alert.show()
                                            } else {
                                                mainActivity.viewModel.shareToServer(item)
                                                Toast.makeText(
                                                    context,
                                                    "Uploaded to community!",
                                                    Toast.LENGTH_SHORT
                                                ).show()
                                                mainActivity.viewModel.addSharedDrawing(
                                                    item.name,
                                                    item.drawing
                                                )
                                                findNavController()
                                                    .navigate(R.id.action_drawingListFragment_to_communityDrawingListFragment)
                                            }
                                        })
                                }
                            }
                        }
                    }
                }
            }
        }
        // Inflate composable list in fragment
        return composeView
    }
}

@Composable
fun DrawingItemRow(
    drawingItem: DrawingItem, modifier: Modifier = Modifier,
    onDeleteClick: (DrawingItem) -> Unit, onEditClick: (DrawingItem) -> Unit,
    onShareClick: (DrawingItem) -> Unit
) {
    // Use AndroidView to inflate the XML layout
    AndroidView(
        factory = { context ->
            // Inflate the XML layout
            val view = LayoutInflater.from(context)
                .inflate(R.layout.item_drawing, null) as ConstraintLayout

            // Get views in XML layout
            val drawingName = view.findViewById<TextView>(R.id.nameText)
            val drawingImage = view.findViewById<ImageView>(R.id.previewImage)
            val deleteButton = view.findViewById<Button>(R.id.deleteButton)
            val editButton = view.findViewById<Button>(R.id.editButton)
            val shareButton = view.findViewById<ImageButton>(R.id.shareButton)

            // Set view content
            drawingName.text = drawingItem.name
            drawingImage.setImageBitmap(drawingItem.drawing)

            // "Edit" button listener to load drawing in DrawingFragment
            editButton.setOnClickListener {
                onEditClick(drawingItem)
            }

            // "Delete" button listener to delete drawing from composable list
            deleteButton.setOnClickListener {
                onDeleteClick(drawingItem)
            }

            // "Share" button listener to log user in and share drawing to the community drawing list
            shareButton.setOnClickListener {
                // IF USER IS AUTHENTICATED
                onShareClick(drawingItem)
            }

            view // Return the inflated view
        },
        modifier = modifier
            .testTag("tag_" + drawingItem.name)
    )
}