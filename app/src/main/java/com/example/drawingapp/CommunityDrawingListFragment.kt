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
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.savedinstancestate.savedInstanceState
import androidx.compose.runtime.setValue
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
import androidx.fragment.app.viewModels
import androidx.navigation.fragment.findNavController
import java.time.Instant

/**
 * Author: Clay Sandos, Noah Senesac, Minseo Kim
 * UIDs: u1461344, u1497967, u1430381
 * Course: CS4530 - Drawing App: Phase 2
 * Date: April 21, 2025
 *
 * CommunityDrawingListFragment class to:
 * - Sign up and log users into Community Drawings server
 * - Display composable drawing list for Community Drawings
 * - Navigate to DrawingListFragment on "Local Drawings" button click
 */
class CommunityDrawingListFragment : Fragment() {
    private val viewModel: MainViewModel by viewModels({ requireActivity() })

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

                val isAuthenticated: Boolean =
                    mainActivity?.viewModel
                        ?.observableUserAuthenticationStatus
                        ?.collectAsState()
                        ?.value ?: false

                LaunchedEffect(isAuthenticated){
                    if (isAuthenticated) {
                        mainActivity?.viewModel?.refreshRemoteList()
                    }
                }

                // Authenticate User in Community Server
                Box {
                    CompositionLocalProvider(LocalRippleTheme provides whiteRippleTheme) {
                        // "Local Drawings" Button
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

                        // If not authenticated display "Log In" screen, else display shared drawings
                        if (!userAuthentication!!) {
                            Column(modifier = Modifier.align(Alignment.Center)) {
                                val allUsers =
                                    mainActivity.viewModel.observableUserList.collectAsState().value.toMutableStateList()
                                var email by remember { mutableStateOf("") }
                                var password by remember { mutableStateOf("") }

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
                                Row(modifier = Modifier.align(Alignment.CenterHorizontally)) {
                                    // "Sign-Up" Button
                                    Button(
                                        onClick = {
                                            if (email != "" && password != "") {
                                                var userAlreadyExists = false
                                                for (user in allUsers.toList()) {
                                                    if (user.email == email && user.password == password) {
                                                        userAlreadyExists = true
                                                        break
                                                    }
                                                }

                                                if (!userAlreadyExists) {
                                                    mainActivity.viewModel.addUser(email, password)
                                                    Toast.makeText(
                                                        context,
                                                        "User successfully created.",
                                                        Toast.LENGTH_SHORT
                                                    ).show()
                                                    mainActivity.viewModel.updateUserAuthenticationStatus()
                                                } else {
                                                    Toast.makeText(
                                                        context,
                                                        "User already exists, please log in.",
                                                        Toast.LENGTH_LONG
                                                    ).show()
                                                }
                                            } else {
                                                Toast.makeText(
                                                    context,
                                                    "Fields must contain an email address and password to sign up.",
                                                    Toast.LENGTH_LONG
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
                                        Text("Sign Up")
                                    }

                                    // "Log-In" Button
                                    Button(
                                        onClick = {
                                            if (email != "" && password != "") {
                                                var authenticated = false
                                                for (user in allUsers.toList()) {
                                                    if (user.email == email && user.password == password) {
                                                        mainActivity.viewModel.updateUserAuthenticationStatus()
                                                        authenticated = true
                                                        break
                                                    }
                                                }
                                                if (!authenticated) {
                                                    Toast.makeText(
                                                        context,
                                                        "Incorrect email address or password",
                                                        Toast.LENGTH_LONG
                                                    ).show()
                                                } else {
                                                    Toast.makeText(
                                                        context,
                                                        "User successfully logged in.",
                                                        Toast.LENGTH_SHORT
                                                    ).show()
                                                }
                                            } else {
                                                Toast.makeText(
                                                    context,
                                                    "Fields must contain an email address and password to log in.",
                                                    Toast.LENGTH_LONG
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
                                            .padding(top = 3.dp, start = 3.dp)
                                            .size(88.dp, 42.dp)
                                            .indication(
                                                interactionSource,
                                                rememberRipple(color = Color.White)
                                            ),
                                        interactionSource = interactionSource
                                    )
                                    {
                                        Text("Log In")
                                    }
                                }
                            }
                        } else {
                            // Get all drawings from the database through the VM
                            val allSharedDrawings =
                                mainActivity.viewModel.observableSharedDrawingList.collectAsState().value.toMutableStateList()

                            // Drawings List
                            if (allSharedDrawings.isEmpty()) {
                                LazyColumn(
                                    verticalArrangement = Arrangement.spacedBy(4.dp),
                                    modifier = Modifier
                                        .testTag("SharedComposeList")
                                        .align(Alignment.Center),
                                ) {
                                    itemsIndexed(
                                        items = allSharedDrawings,
                                        key = { _, d -> d.hashCode() }) { _, d ->
                                        SharedDrawingItemRow(drawingItem = d, showImport = false)
                                    }
                                }
                            }

                            if (allSharedDrawings.isNotEmpty()){
                                Text(
                                    "Community uploads",
                                    modifier = Modifier
                                        .align(Alignment.Center)
                                        .padding(top = 12.dp)
                                )

                                LazyColumn(
                                    verticalArrangement = Arrangement.spacedBy(4.dp),
                                    modifier = Modifier
                                        .testTag("RemoteComposeList")
                                        .align(Alignment.Center)
                                        .padding(top = 32.dp)
                                ) {
                                    itemsIndexed(allSharedDrawings,
                                        key = { _, d -> d.hashCode() }
                                    ) { _, d ->
                                        SharedDrawingItemRow(
                                            drawingItem   = d,
                                            showImport = true,
                                            onImportClick = {
                                                Log.d("IMPORT", "clicked ${d.name}")
                                                mainActivity.viewModel.importRemoteToLocal(d)
                                                Toast.makeText(
                                                    context,
                                                    "Imported!",
                                                    Toast.LENGTH_SHORT
                                                ).show()
                                                findNavController().navigate(
                                                    R.id.action_communityDrawingListFragment_to_drawingListFragment
                                                )
                                            }
                                        )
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
    drawingItem: DrawingItem,
    showImport: Boolean = false,
    onImportClick: () -> Unit = {},
    modifier: Modifier = Modifier
) {
    AndroidView(
        modifier = modifier.testTag("row_${drawingItem.name}"),
        factory = { ctx ->
            /* inflate */
            (LayoutInflater.from(ctx)
                .inflate(R.layout.shared_drawing, null) as ConstraintLayout).apply {

                findViewById<TextView>(R.id.nameText).text = drawingItem.name
                findViewById<ImageView>(R.id.previewImage)
                    .setImageBitmap(drawingItem.drawing)

                findViewById<Button>(R.id.importButton).apply {
                    visibility = if (showImport) View.VISIBLE else View.GONE
                    setOnClickListener { onImportClick() }
                }
            }
        },
        /** invalidate the view */
        update = { view ->
            view.findViewById<TextView>(R.id.nameText).text = drawingItem.name
            view.findViewById<ImageView>(R.id.previewImage)
                .setImageBitmap(drawingItem.drawing)

            view.findViewById<Button>(R.id.importButton).apply {
                visibility = if (showImport) View.VISIBLE else View.GONE
                setOnClickListener { onImportClick() }
            }
        }
    )
}