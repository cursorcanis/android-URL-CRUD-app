package com.urlcrud.app.util

import android.content.Context
import android.graphics.Bitmap
import android.graphics.BitmapFactory
import android.net.Uri
import java.io.File
import java.io.FileOutputStream
import java.io.IOException
import java.util.UUID

/**
 * Helper class for image operations
 */
object ImageHelper {

    /**
     * Save an image from URI to app's internal storage
     * Returns the file path if successful, null otherwise
     */
    fun saveImageFromUri(context: Context, uri: Uri): String? {
        return try {
            val inputStream = context.contentResolver.openInputStream(uri)
            val bitmap = BitmapFactory.decodeStream(inputStream)
            inputStream?.close()

            if (bitmap != null) {
                saveImageToInternalStorage(context, bitmap)
            } else {
                null
            }
        } catch (e: Exception) {
            e.printStackTrace()
            null
        }
    }

    /**
     * Save a bitmap to internal storage with scaling
     */
    private fun saveImageToInternalStorage(context: Context, bitmap: Bitmap): String? {
        return try {
            // Scale the bitmap to a reasonable size (max 800x800)
            val scaledBitmap = scaleBitmap(bitmap, 800, 800)

            // Create unique filename
            val filename = "url_image_${UUID.randomUUID()}.jpg"
            val file = File(context.filesDir, filename)

            // Save bitmap to file
            FileOutputStream(file).use { out ->
                scaledBitmap.compress(Bitmap.CompressFormat.JPEG, 85, out)
            }

            // Clean up
            if (scaledBitmap != bitmap) {
                scaledBitmap.recycle()
            }

            file.absolutePath
        } catch (e: IOException) {
            e.printStackTrace()
            null
        }
    }

    /**
     * Scale bitmap to fit within maxWidth and maxHeight while maintaining aspect ratio
     */
    private fun scaleBitmap(bitmap: Bitmap, maxWidth: Int, maxHeight: Int): Bitmap {
        val width = bitmap.width
        val height = bitmap.height

        if (width <= maxWidth && height <= maxHeight) {
            return bitmap
        }

        val ratio = minOf(
            maxWidth.toFloat() / width,
            maxHeight.toFloat() / height
        )

        val newWidth = (width * ratio).toInt()
        val newHeight = (height * ratio).toInt()

        return Bitmap.createScaledBitmap(bitmap, newWidth, newHeight, true)
    }

    /**
     * Delete an image file from storage
     */
    fun deleteImage(imagePath: String?): Boolean {
        if (imagePath.isNullOrEmpty()) return false

        return try {
            val file = File(imagePath)
            if (file.exists()) {
                file.delete()
            } else {
                false
            }
        } catch (e: Exception) {
            e.printStackTrace()
            false
        }
    }

    /**
     * Check if an image file exists
     */
    fun imageExists(imagePath: String?): Boolean {
        if (imagePath.isNullOrEmpty()) return false
        return File(imagePath).exists()
    }
}
