package com.example.drawingapp.network

import android.graphics.Bitmap
import android.graphics.BitmapFactory
import io.ktor.client.HttpClient
import io.ktor.client.call.body
import io.ktor.client.engine.android.Android
import io.ktor.client.request.get
import io.ktor.client.request.forms.formData
import io.ktor.client.request.forms.submitFormWithBinaryData
import io.ktor.client.statement.HttpResponse
import io.ktor.http.*
import kotlinx.serialization.Serializable
import java.io.ByteArrayOutputStream

/**
 * Author: Clay Sandos, Noah Senesac, Minseo Kim
 * UIDs: u1461344, u1497967, u1430381
 * Course: CS4530 - Drawing App: Phase 2
 * Date: April 23, 2025
 *
 * A singleton service that handles uploading and downloading
 * images via Ktor using the Android engine.
 */
object ImageService {
    private const val BASE_URL = "http://10.0.2.2:8080"

    // HttpClient configured to use the Android engine
    private val client = HttpClient(Android) {}

    /** Convert a Bitmap into a PNG-formatted byte array. */
    private fun Bitmap.toPngBytes(): ByteArray =
        ByteArrayOutputStream().use { out ->
            compress(Bitmap.CompressFormat.PNG, 100, out)
            out.toByteArray()
        }

    /**
     * Upload a drawing to the server.
     * @return true if the server responds with HTTP 201 Created.
     */
    suspend fun upload(name: String, bitmap: Bitmap): Boolean {
        val pngBytes = bitmap.toPngBytes()
        val response: HttpResponse = client.submitFormWithBinaryData(
            url = "$BASE_URL/images",
            formData = formData {
                append("name", name)
                append(
                    key = "file",
                    value = pngBytes,
                    headers = Headers.build {
                        append(HttpHeaders.ContentDisposition, "filename=\"$name.png\"")
                        append(HttpHeaders.ContentType, ContentType.Image.PNG.toString())
                    }
                )
            }
        )
        return response.status.value == 201
    }

    /** Metadata for a shared image. */
    @Serializable
    data class ImageMeta(val id: Int, val name: String)

    /** Fetch the list of all shared images. */
    suspend fun list(): List<ImageMeta> =
        client.get("$BASE_URL/images").body()

    /**
     * Download one shared image by its server ID
     * and decode into a Bitmap.
     */
    suspend fun download(id: Int): Bitmap {
        val bytes: ByteArray = client.get("$BASE_URL/images/$id/data").body()
        return BitmapFactory.decodeByteArray(bytes, 0, bytes.size)
    }
}