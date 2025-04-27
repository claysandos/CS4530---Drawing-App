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
import android.widget.Toast
import androidx.compose.foundation.indication
import androidx.compose.foundation.interaction.MutableInteractionSource
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.lazy.itemsIndexed
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.material.Button
import androidx.compose.material.ButtonDefaults
import androidx.compose.material.OutlinedTextField
import androidx.compose.material.Text
import androidx.compose.material.ripple.LocalRippleTheme
import androidx.compose.material.ripple.RippleAlpha
import androidx.compose.material.ripple.RippleTheme
import androidx.compose.material.ripple.rememberRipple
import androidx.compose.runtime.Composable
import androidx.compose.runtime.CompositionLocalProvider
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.ComposeView
import androidx.compose.ui.platform.ViewCompositionStrategy
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.unit.dp
import androidx.compose.ui.viewinterop.AndroidView
import androidx.constraintlayout.widget.ConstraintLayout
import androidx.navigation.NavController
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
        val mainActivity = activity as MainActivity
        // ComposeView to display composable list in the fragment
        val composeView = ComposeView(requireContext())

        val vm = mainActivity.viewModel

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
                val isLoggedIn by vm.isLoggedIn.collectAsState()


                Box {
                    var email by remember { mutableStateOf("") }
                    var password by remember { mutableStateOf("") }
                    // "Log In" Button
                    CompositionLocalProvider(LocalRippleTheme provides whiteRippleTheme) {
                        if(!isLoggedIn){
                            Column(Modifier.align(Alignment.Center)){
                                // Username field
                                OutlinedTextField(
                                    value = email,
                                    onValueChange = { email = it },
                                    label = { Text("Email") },
                                    modifier = Modifier
                                        .testTag("EmailField")
                                        .align(Alignment.CenterHorizontally)
                                )
                                // Password field
                                OutlinedTextField(
                                    value = password,
                                    onValueChange = { password = it },
                                    label = { Text("Password") },
                                    modifier = Modifier
                                        .testTag("PasswordField")
                                        .align(Alignment.CenterHorizontally)
                                )

                                Row(Modifier.align(Alignment.CenterHorizontally)){
                                    // Sign-up Button
                                    Button(
                                        onClick = {
                                            if(email != "" && password != "")
                                            {
                                                vm.signupAndFetch(email, password)
                                            }
                                            else{
                                                Toast.makeText(
                                                    context,
                                                    "Must input email and password",
                                                    Toast.LENGTH_SHORT
                                                ).show()
                                            }
                                        },
                                        colors = ButtonDefaults.buttonColors(
                                            backgroundColor = Color(0xFFB70202),
                                            contentColor = Color.White
                                        ),
                                        shape = CircleShape,
                                        modifier = Modifier
                                            .testTag("LogInButton")
                                            .padding(top = 3.dp)
                                            .size(88.dp, 42.dp)
                                            .indication(
                                                interactionSource,
                                                rememberRipple(color = Color.White)
                                            ),
                                        interactionSource = interactionSource
                                    )
                                    {
                                        // If not authenticated display "Log In", else display shared drawings
                                        Text("Sign Up")
                                    }
                                }
                                Row(Modifier.align(Alignment.CenterHorizontally)) {
                                    Button(
                                        onClick = {
                                            if(email != "" && password != "") {
                                                vm.loginAndFetch(email, password)
                                            }
                                            else {
                                                Toast.makeText(
                                                    context,
                                                    "Fields must contain an email address and password to log in.",
                                                    Toast.LENGTH_LONG
                                                ).show()
                                            } },
                                        colors = ButtonDefaults.buttonColors(
                                            backgroundColor = Color(0xFFB70202),
                                            contentColor = Color.White
                                        ),
                                        shape = CircleShape,
                                        modifier = Modifier
                                            .testTag("LogInButton")
                                            .padding(top = 3.dp)
                                            .size(88.dp, 42.dp)
                                            .indication(
                                                interactionSource,
                                                rememberRipple(color = Color.White)
                                            ),
                                        interactionSource = interactionSource
                                    )
                                    {
                                        // If not authenticated display "Log In", else display shared drawings
                                        Text("Log In")
                                    }
                                }
                            }
                        }
                        else { // if is logged in, display data
                            val images by vm.remoteImages.collectAsState()
                            Log.d("SHARED-IMAGES", "Remote image list size: ${images.size}")
                            if (images.isNotEmpty()) {
                                LazyColumn(
                                    verticalArrangement = Arrangement.spacedBy(4.dp),
                                    modifier = Modifier
                                        .testTag("CommunityList")
                                        .align(Alignment.TopCenter)
                                        .padding(top = 60.dp)
                                ) {
                                    itemsIndexed(
                                        items = images,
                                        key = {_, item -> -item.hashCode() })
                                    {_, drawingItem ->
                                        SharedDrawingItemRow(
                                            drawingItem = drawingItem,
                                            modifier = Modifier.padding(horizontal = 16.dp),
                                            mainActivity.viewModel,
                                            findNavController()
                                        )
                                    }
                                }
                            } else {
                                Text(
                                    "No community drawings yet.",
                                    modifier = Modifier
                                        .align(Alignment.Center)
                                        .testTag("EmptyCommunityMessage")
                                    )
                                }
                            }
                        }

                        // Local Drawing List Button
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
                }
            }
        }
        // Inflate composable list in fragment
        return composeView
    }
}

@Composable
fun SharedDrawingItemRow(
    drawingItem: DrawingItem,
    modifier: Modifier = Modifier,
    vm: MainViewModel,
    nav: NavController
) {
    AndroidView(
        factory = { ctx ->
            val view = android.view.LayoutInflater.from(ctx)
                .inflate(R.layout.shared_drawing, null) as ConstraintLayout
            val nameView  = view.findViewById<TextView>(R.id.nameText)
            val imageView = view.findViewById<ImageView>(R.id.previewImage)
            val importButton = view.findViewById<Button>(R.id.importButton)

            nameView.text = drawingItem.name
            drawingItem.drawing?.let { imageView.setImageBitmap(it) }

            importButton.setOnClickListener{
                val name = drawingItem.name.substring(0,drawingItem.name.length - 4) // remove .png from name
                vm.replaceDrawing(name, DrawingItem(name, drawingItem.drawing)) // create new drawing
                nav.navigate(R.id.action_communityDrawingListFragment_to_drawingListFragment)
            }

            view
        },
        modifier = modifier.testTag("SharedItem_${drawingItem.name}")
    )
}
