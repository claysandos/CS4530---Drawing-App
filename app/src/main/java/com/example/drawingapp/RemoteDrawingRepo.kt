package com.example.drawingapp.data

import android.graphics.Bitmap
import com.example.drawingapp.network.ImageService

class RemoteDrawingRepo {
    /** Upload one DrawingItem to the server. */
    suspend fun upload(name: String, bitmap: Bitmap): Boolean =
        ImageService.upload(name, bitmap)

    /** Get metadata for all shared drawings. */
    suspend fun list(): List<ImageService.ImageMeta> =
        ImageService.list()

    /** Download one drawing by its server‐assigned ID. */
    suspend fun download(id: Int): Bitmap =
        ImageService.download(id)
}

/** UI–VM layer model. */
data class DrawingItem(val name: String, val drawing: Bitmap?)