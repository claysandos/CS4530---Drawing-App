package com.example.drawingapp.network

import android.graphics.Bitmap
import android.graphics.BitmapFactory
import android.util.Log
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

    suspend fun signup(username: String, password: String): Boolean {
        val resp = client.post("$BASE_URL/auth/signup") {
            contentType(ContentType.Application.Json)
            setBody(mapOf("username" to username, "password" to password))
        }
        Log.d("APICLIENT", "Post signup status: ${resp}")
        return resp.status == HttpStatusCode.Created
    }

    suspend fun login(username: String, password: String): Boolean {
        val resp = client.post("$BASE_URL/auth/login") {
            contentType(ContentType.Application.Json)
            setBody(mapOf("username" to username, "password" to password))
        }
        Log.d("APICLIENT", "Post login status: ${resp.status}")
        if (resp.status == HttpStatusCode.OK) {
            val map = resp.body<Map<String, String>>()
            Storage.token = map["token"]
            Log.d("APICLIENT-LOGIN", "Map of tokens length: ${Storage.token?.length}")
            return true
        }
        return false
    }

    suspend fun listImages(): List<String> {

        val token = Storage.token
        val call = client.get("$BASE_URL/images"){
            header(HttpHeaders.Authorization, "Bearer $token") // ensure user is authorized
        }

        Log.d("LIST-IMAGES", "Status: ${call.status}")
        if(call.status == HttpStatusCode.OK)
        {
            return call.body()
        }
        else
            return emptyList()
    }

    suspend fun downloadImage(filename: String): Bitmap? {
        val token = Storage.token
        val resp = client.get("$BASE_URL/images/$filename"){
            header(HttpHeaders.Authorization, "Bearer $token")
        }
        Log.d("APICLIENT-DOWNLOADIMAGE", "FN: $filename" + " Response: $resp")

        if (resp.status == HttpStatusCode.OK) {
            return withContext(Dispatchers.IO) {
                val bytes = resp.body<ByteReadChannel>().toInputStream().readBytes()
                BitmapFactory.decodeByteArray(bytes, 0, bytes.size)
            }
        }
        return null
    }

    suspend fun uploadImage(filename: String, bitmap: Bitmap): Boolean {
        // 1) Bitmap → PNG ByteArray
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
        Log.d("UPLOAD-IMAGE", "Status: $resp")
        return resp.status == HttpStatusCode.Created
    }
}