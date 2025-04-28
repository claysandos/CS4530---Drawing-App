package com.example.network.repository

import io.ktor.http.content.PartData
import io.ktor.http.content.streamProvider
import java.io.File

class ImageRepository(baseDir: String) {
    private val uploadRoot: File = File(baseDir).apply { if (!exists()) mkdirs() }

    fun listAll(): List<String>{
        return uploadRoot
            .listFiles()
            ?.filter { it.isFile }
            ?.map { it.name }
            ?: emptyList()
    }

    fun save(filename: String, part: PartData.FileItem) {
//        val userDir = File(uploadRoot, username)
//        if (!userDir.exists()) userDir.mkdirs()

        // just save as filename and not .../user/filename
        val target = File(uploadRoot, filename)
        part.streamProvider().use { input ->
            target.outputStream().use { out ->
                input.copyTo(out)
            }
        }
    }

    fun serve(filename: String): File? {
        val file = File(uploadRoot, filename)
        if(file.exists())
            return file
        else
            return null
    }
}
