package com.example.drawingapp.data

import android.graphics.Bitmap
import com.example.drawingapp.network.ImageService

/**
 * Author: Clay Sandos, Noah Senesac, Minseo Kim
 * UIDs: u1461344, u1497967, u1430381
 * Course: CS4530 - Drawing App: Phase 2
 * Date: April 23, 2025
 *
 * RemoteDrawingRepo class to:
 * - Upload shared drawings to the server
 * - Get all shared drawings from the server
 * - Download a shared drawing from the server
 */
class RemoteDrawingRepo {
    // Upload one DrawingItem to the server
    suspend fun upload(name: String, bitmap: Bitmap): Boolean =
        ImageService.upload(name, bitmap)

    // Get metadata for all shared drawings
    suspend fun list(): List<ImageService.ImageMeta> =
        ImageService.list()

    // Download one drawing by its server‐assigned ID
    suspend fun download(id: Int): Bitmap =
        ImageService.download(id)
}

/**
 * UI–VM layer model.
 */
data class DrawingItem(val name: String, val drawing: Bitmap?)