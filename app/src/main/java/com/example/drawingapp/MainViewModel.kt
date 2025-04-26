package com.example.drawingapp

import android.app.Application
import android.graphics.Bitmap
import android.util.Log
import androidx.lifecycle.AndroidViewModel
import androidx.lifecycle.viewModelScope
import com.example.drawingapp.network.ApiClient
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch

/**
 * Data class representing a drawing item
 */
data class DrawingItem(val name: String, val drawing: Bitmap?)

/**
 * Data class representing a user of the server
 */
data class User(val email: String, val password: String)

/**
 * Author: Clay Sandos, Noah Senesac, Minseo Kim
 * UIDs: u1461344, u1497967, u1430381
 * Course: CS4530 - Drawing App: Phase 2
 * Date: March 28, 2025
 *
 * MainViewModel class to:
 * - Get drawings list data (model) that the views can see (view-model) from database
 * - Add, remove, and replace drawings to/from drawings list
 * - Get shared drawings list data (model) that the views can see (view-model) from database
 * - Add shared drawings to shared drawings list
 * - Get users list data (model) that the views can see (view-model) from database
 * - Add users to users list
 * - Update currently clicked drawing to edit from drawings list
 */
class MainViewModel(application: Application) : AndroidViewModel(application) {
    private val repository: DrawingRepository

    private val _remoteImages = MutableStateFlow<List<DrawingItem>>(emptyList())
    val remoteImages: StateFlow<List<DrawingItem>> = _remoteImages

    private val _isLoggedIn = MutableStateFlow(false)
    val isLoggedIn: StateFlow<Boolean> = _isLoggedIn

    init {
        val dao = DrawingDatabase.getDatabase(application).drawingDao()
        repository = DrawingRepository(dao, application)
        viewModelScope.launch {
            val savedDrawings = repository.getAllSavedDrawings()
            actualDrawingList.value = savedDrawings

            val sharedDrawings = repository.getAllSharedDrawings()
            actualSharedDrawingList.value = sharedDrawings

            val users = repository.getAllUsers()
            actualUserList.value = users
        }
    }

    // MODEL - Stores actual user authentication status (mutable)
    private val actualUserAuthenticationStatus: MutableStateFlow<Boolean> =
        MutableStateFlow(
            false
        )

    // MODEL - Stores actual user list data (mutable)
    private val actualUserList: MutableStateFlow<List<User>> =
        MutableStateFlow(
            listOf()
        )

    // MODEL - Stores actual shared drawing list data (mutable)
    private val actualSharedDrawingList: MutableStateFlow<List<DrawingItem>> =
        MutableStateFlow(
            listOf()
        )

    // MODEL - Stores actual drawing list data (mutable)
    private val actualDrawingList: MutableStateFlow<List<DrawingItem>> =
        MutableStateFlow(
            listOf()
        )

    // MODEL - Stores clicked drawing data (mutable)
    private val actualClickedDrawing: MutableStateFlow<DrawingItem> =
        MutableStateFlow(
            DrawingItem("Default", Bitmap.createBitmap(500, 500, Bitmap.Config.ARGB_8888))
        )

    // VM - Stores read-only user authentication status data that view can see (immutable)
    val observableUserAuthenticationStatus = actualUserAuthenticationStatus as StateFlow<Boolean>

    // VM - Stores read-only user list data that view can see (immutable)
    val observableUserList = actualUserList as StateFlow<List<User>>

    // VM - Stores read-only shared drawing list data that view can see (immutable)
    val observableSharedDrawingList = actualSharedDrawingList as StateFlow<List<DrawingItem>>

    // VM - Stores read-only drawing list data that view can see (immutable)
    val observableDrawingList = actualDrawingList as StateFlow<List<DrawingItem>>

    // VM - Stores read-only clicked drawing data that view can see (immutable)
    val observableClickedDrawing = actualClickedDrawing as StateFlow<DrawingItem>

    /**
     * Function to add a shared drawing to the list
     *
     * @param drawingName - name of new shared drawing
     * @param drawing - new shared drawing image
     */
    fun addSharedDrawing(drawingName: String, drawing: Bitmap?) {
        viewModelScope.launch {
            val newSharedDrawing = DrawingItem(drawingName, drawing)
            repository.insertSharedDrawing(newSharedDrawing)
            actualSharedDrawingList.update { list -> list + newSharedDrawing }
        }
    }

    /**
     * Function to add a drawing to the list
     *
     * @param drawingName - name of new drawing
     * @param drawing - new drawing image
     */
    fun addDrawing(drawingName: String, drawing: Bitmap?) {
        viewModelScope.launch {
            val newDrawing = DrawingItem(drawingName, drawing)
            repository.insertSavedDrawing(newDrawing)
            actualDrawingList.update { list -> list + newDrawing }
        }
    }

    /**
     * Function to delete a saved drawing
     *
     * @param drawing - saved drawing to delete
     */
    fun removeDrawing(drawing: DrawingItem) {
        viewModelScope.launch {
            repository.deleteSavedDrawing(drawing)
            actualDrawingList.update { list ->
                list.filter { it.name != drawing.name }
            }
        }
    }

    /**
     * Function to replace a saved drawing with its changed version
     *
     * @param drawing - changed drawing to replaced saved drawing with
     */
    fun replaceDrawing(originalName: String, drawing: DrawingItem) {
        viewModelScope.launch {
            val existing = actualDrawingList.value.find { it.name == originalName }
            if (existing != null) {
                repository.deleteSavedDrawing(existing)
            }
            repository.insertSavedDrawing(drawing)
            actualDrawingList.update { list ->
                list.filter { it.name != originalName } + drawing
            }
        }
    }

    /**
     * Function to update currently clicked drawing
     * @param clickedDrawing - saved drawing that was clicked on to edit
     */
    fun updateClickedDrawing(clickedDrawing: DrawingItem) {
        actualClickedDrawing.update {
            clickedDrawing
        }
    }

    /**
     * Function to update the server authentication status of the user upon sign-up/log-in
     */
    fun updateUserAuthenticationStatus() {
        actualUserAuthenticationStatus.update {
            true
        }
    }

    /**
     * Logs in with given credentials and fetches remote drawings.
     */
    fun loginAndFetch(email: String, password: String) {
        viewModelScope.launch {
            val success = ApiClient.login(email, password)
            _isLoggedIn.value = success
            if (success) {
                val names = ApiClient.listImages()
                val items = names.mapNotNull { fn ->
                    ApiClient.downloadImage(fn)?.let { DrawingItem(fn, it) }
                }
                Log.i("VM", "Login and Fetch successful")
                _remoteImages.value = items
            }
        }
    }

    /**
     * Signs up with given credentials and fetches remote drawings
     */
    fun signupAndFetch(email: String, password: String) {
        viewModelScope.launch {
            ApiClient.signup(email, password)
            val success = ApiClient.login(email, password)
            _isLoggedIn.value = success
            if (success) {
                val names = ApiClient.listImages()
                val items = names.mapNotNull { fn ->
                    ApiClient.downloadImage(fn)?.let { DrawingItem(fn, it) }
                }
                Log.i("VM", "Sign Up and Fetch successfull")
                _remoteImages.value = items
            }
        }
    }

    /**
     * Shares a drawing to the server and refreshes the remote list.
     */
    fun shareToServer(item: DrawingItem) {
        viewModelScope.launch {
            val ok = ApiClient.uploadImage("${item.name}.png", item.drawing!!)
            if (ok) {
                val names = ApiClient.listImages()
                val items = names.mapNotNull { fn ->
                    ApiClient.downloadImage(fn)?.let { DrawingItem(fn, it) }
                }
                _remoteImages.value = items
            }
        }
    }
}