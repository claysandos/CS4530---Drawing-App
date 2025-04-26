package com.example.network.repository

import io.ktor.http.content.PartData
import io.ktor.http.content.streamProvider
import java.io.File

class ImageRepository(baseDir: String) {
    private val uploadRoot: File = File(baseDir).apply { if (!exists()) mkdirs() }

    fun list(username: String): List<String> {
        val userDir = File(uploadRoot, username)
        if (!userDir.exists() || !userDir.isDirectory) return emptyList()
        return userDir.listFiles()
            ?.filter { it.isFile }
            ?.map { it.name }
            ?: emptyList()
    }

    suspend fun save(username: String, filename: String, part: PartData.FileItem) {
        val userDir = File(uploadRoot, username)
        if (!userDir.exists()) userDir.mkdirs()
        val target = File(userDir, filename)
        part.streamProvider().use { input ->
            target.outputStream().use { out ->
                input.copyTo(out)
            }
        }
    }

    fun serve(username: String, filename: String): File? {
        val file = File(uploadRoot, "$username/$filename")
        return if (file.exists()) file else null
    }
}
