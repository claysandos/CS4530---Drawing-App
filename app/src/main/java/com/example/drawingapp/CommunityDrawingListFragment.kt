package com.example.drawingapp

import android.os.Bundle
import androidx.fragment.app.Fragment
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.Button
import android.widget.ImageButton
import android.widget.ImageView
import android.widget.TextView
import androidx.compose.foundation.indication
import androidx.compose.foundation.interaction.MutableInteractionSource
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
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
 * Date: April 17, 2025
 *
 * CommunityDrawingListFragment class to:
 * - Display composable drawing list for Community Drawings
 * - Navigate to DrawingListFragment on "Local Drawings" button click
 */
class CommunityDrawingListFragment : Fragment() {
    override fun onCreateView(
        inflater: LayoutInflater, container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View {
        // Access to MainActivity navigation function
        val mainActivity = activity as? MainActivity
        // ComposeView to display composable list in the fragment
        val composeView = ComposeView(requireContext())
        // Boolean representing whether the user is authenticated in the community server
        val serverAuthentication = false

        composeView.apply {
            setViewCompositionStrategy(ViewCompositionStrategy.DisposeOnViewTreeLifecycleDestroyed)

            setContent {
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

                // Authenticate User in Community Server

                Box {
                    // "Log In" Button
                    CompositionLocalProvider(LocalRippleTheme provides whiteRippleTheme) {
                        Button(
                            onClick = {
                                // Navigate to DrawingListFragment
                                findNavController().navigate(R.id.action_communityDrawingListFragment_to_drawingListFragment)
                            },
                            colors = ButtonDefaults.buttonColors(
                                backgroundColor = Color(0xFFB70202),
                                contentColor = Color.White
                            ),
                            shape = CircleShape,
                            modifier = Modifier
                                .testTag("NavigateToDrawingListButton")
                                .align(Alignment.TopStart)
                                .padding(top = 3.dp)
                                .size(150.dp, 42.dp)
                                .indication(interactionSource, rememberRipple(color = Color.White)),
                            interactionSource = interactionSource
                        )
                        {
                            Text("Local Drawings")
                        }

                        if(!serverAuthentication){
                            Button(
                                onClick = {
                                    // Navigate to DrawingFragment
                                    findNavController().navigate(R.id.action_drawingListFragment_to_drawingFragment)
                                },
                                colors = ButtonDefaults.buttonColors(
                                    backgroundColor = Color(0xFFB70202),
                                    contentColor = Color.White
                                ),
                                shape = CircleShape,
                                modifier = Modifier
                                    .testTag("LogInButton")
                                    .align(Alignment.Center)
                                    .padding(top = 3.dp)
                                    .size(88.dp, 42.dp)
                                    .indication(interactionSource, rememberRipple(color = Color.White)),
                                interactionSource = interactionSource
                            )
                            {
                                // If not authenticated display "Log In", else display shared drawings
                                Text("Log In")
                            }
                        }else{
                            // Get all drawings from the database through the VM
                            val allSharedDrawings =
                                mainActivity?.viewModel?.observableSharedDrawingList?.collectAsState()?.value?.toMutableStateList()

                            // Drawings List
                            if (!allSharedDrawings?.isEmpty()!!) {
                                LazyColumn(
                                    verticalArrangement = Arrangement.spacedBy(4.dp),
                                    modifier = Modifier
                                        .testTag("SharedComposeList")
                                        .align(Alignment.TopCenter),
                                ) {
                                    itemsIndexed(
                                        items = allSharedDrawings,
                                        key = { _, item -> item.hashCode()}) { _, drawingItem ->
                                        SharedDrawingItemRow(drawingItem = drawingItem)
                                    }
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
fun SharedDrawingItemRow(
    drawingItem: DrawingItem, modifier: Modifier = Modifier
) {
    // Use AndroidView to inflate the XML layout
    AndroidView(
        factory = { context ->
            // Inflate the XML layout
            val view = LayoutInflater.from(context)
                .inflate(R.layout.shared_drawing, null) as ConstraintLayout

            // Get views in XML layout
            val drawingName = view.findViewById<TextView>(R.id.nameText)
            val drawingImage = view.findViewById<ImageView>(R.id.previewImage)

            // Set view content
            drawingName.text = drawingItem.name
            drawingImage.setImageBitmap(drawingItem.drawing)

            view // Return the inflated view
        },
        modifier = modifier
            .testTag("tag_" + drawingItem.name)
    )
}