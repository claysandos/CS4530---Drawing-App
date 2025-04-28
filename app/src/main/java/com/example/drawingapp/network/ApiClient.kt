package com.example.drawingapp.network

import android.graphics.Bitmap
import android.graphics.BitmapFactory
import io.ktor.client.*
import io.ktor.client.call.*
import io.ktor.client.plugins.auth.*
import io.ktor.client.plugins.auth.providers.*
import io.ktor.client.plugins.contentnegotiation.*
import io.ktor.client.request.*
import io.ktor.client.request.forms.formData
import io.ktor.client.request.forms.submitFormWithBinaryData
import io.ktor.http.*
import io.ktor.serialization.kotlinx.json.*
import io.ktor.utils.io.ByteReadChannel
import io.ktor.utils.io.jvm.javaio.*
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.withContext
import java.io.ByteArrayOutputStream

/**
 * Author: Clay Sandos, Noah Senesac, Minseo Kim
 * UIDs: u1461344, u1497967, u1430381
 * Course: CS4530 - Drawing App: Phase 3
 * Date: April 28, 2025
 *
 * ApiClient class representing a client and its methods to interact with the server
 */
object ApiClient {
    private const val BASE_URL = "http://10.0.2.2:8080/api"
    private val client = HttpClient {
        install(ContentNegotiation) { json() }
        install(Auth) {
            bearer {
                loadTokens { BearerTokens(Storage.token ?: "", "") }
                refreshTokens {
                    null
                }
                sendWithoutRequest { request ->
                    request.url.host == "10.0.2.2"
                }
            }
        }
    }

    /**
     * Suspend function to sign a user up for the app server using an email and password
     *
     * @param username - user email address
     * @param password - user password
     */
    suspend fun signup(username: String, password: String): Boolean {
        val resp = client.post("$BASE_URL/auth/signup") {
            contentType(ContentType.Application.Json)
            setBody(mapOf("username" to username, "password" to password))
        }
        return resp.status == HttpStatusCode.Created
    }

    /**
     * Suspend function to log a user into the app server using an email and password
     *
     * @param username - user email address
     * @param password - user password
     */
    suspend fun login(username: String, password: String): Boolean {
        val resp = client.post("$BASE_URL/auth/login") {
            contentType(ContentType.Application.Json)
            setBody(mapOf("username" to username, "password" to password))
        }

        if (resp.status == HttpStatusCode.OK) {
            val map = resp.body<Map<String, String>>()
            Storage.token = map["token"]
            return true
        }
        return false
    }

    /**
     * Suspend function to get all stored shared image names in the server
     *
     * @return a list of all shared image names stored in the server
     */
    suspend fun listImages(): List<String> {

        val token = Storage.token
        val call = client.get("$BASE_URL/images") {
            header(HttpHeaders.Authorization, "Bearer $token") // ensure user is authorized
        }

        if (call.status == HttpStatusCode.OK) {
            return call.body()
        } else
            return emptyList()
    }

    /**
     * Suspend function to download a shared image from the server using its filename
     *
     * @param filename - filename of shared image to download from server
     * @return the bitmap of the downloaded shared image
     */
    suspend fun downloadImage(filename: String): Bitmap? {
        val token = Storage.token
        val resp = client.get("$BASE_URL/images/$filename") {
            header(HttpHeaders.Authorization, "Bearer $token")
        }

        if (resp.status == HttpStatusCode.OK) {
            return withContext(Dispatchers.IO) {
                val bytes = resp.body<ByteReadChannel>().toInputStream().readBytes()
                BitmapFactory.decodeByteArray(bytes, 0, bytes.size)
            }
        }
        return null
    }

    /**
     * Suspend function to upload an image to the server using its filename
     *
     * @param filename - filename of image to share to server
     * @param bitmap - bitmap of image to share to server
     * @return a boolean representing if the image was successfully uploaded
     */
    suspend fun uploadImage(filename: String, bitmap: Bitmap): Boolean {
        // Bitmap → PNG ByteArray
        val baos = ByteArrayOutputStream().apply {
            bitmap.compress(Bitmap.CompressFormat.PNG, 100, this)
        }
        val bytes = baos.toByteArray()

        val parts = formData {
            append("description", "uploaded from drawing app")
            append(
                key = "file",
                value = bytes,
                headers = Headers.build {
                    append(HttpHeaders.ContentType, "image/png")
                    append(HttpHeaders.ContentDisposition, "filename=\"$filename\"")
                }
            )
        }

        val token = Storage.token
        val resp = client.submitFormWithBinaryData(
            "$BASE_URL/images/$filename",
            parts
        ) {
            header(HttpHeaders.Authorization, "Bearer $token")
        }
        return resp.status == HttpStatusCode.Created
    }
}