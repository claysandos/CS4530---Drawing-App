package com.example.network.repository

import io.ktor.http.content.PartData
import io.ktor.http.content.streamProvider
import java.io.File

/**
 * Author: Clay Sandos, Noah Senesac, Minseo Kim
 * UIDs: u1461344, u1497967, u1430381
 * Course: CS4530 - Drawing App: Phase 3
 * Date: April 28, 2025
 *
 * ImageRepository class to:
 * - List all shared images in the server
 * - Save a shared image to the server
 * - Serve a shared image from the server
 */
class ImageRepository(baseDir: String) {
    private val uploadRoot: File = File(baseDir).apply { if (!exists()) mkdirs() }

    /**
     * Function to list all shared images filenames in the server
     *
     * @return list of shared image filenames in the server
     */
    fun listAll(): List<String> {
        return uploadRoot
            .listFiles()
            ?.filter { it.isFile }
            ?.map { it.name }
            ?: emptyList()
    }

    /**
     * Function to save a shared image to the server
     *
     * @param filename - filename of shared image to save
     * @param part - file data entry
     */
    fun save(filename: String, part: PartData.FileItem) {
        // Save as filename
        val target = File(uploadRoot, filename)
        part.streamProvider().use { input ->
            target.outputStream().use { out ->
                input.copyTo(out)
            }
        }
    }

    /**
     * Function to serve a shared image from the server
     *
     * @param filename - filename of shared image to serve
     * @return the shared image file if it exists
     */
    fun serve(filename: String): File? {
        val file = File(uploadRoot, filename)
        if (file.exists())
            return file
        else
            return null
    }
}
