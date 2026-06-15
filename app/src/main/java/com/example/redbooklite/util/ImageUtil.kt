package com.example.redbooklite.util

import android.content.ContentValues
import android.content.Context
import android.graphics.Bitmap
import android.net.Uri
import android.os.Build
import android.os.Environment
import android.provider.MediaStore
import android.provider.OpenableColumns
import androidx.core.content.FileProvider
import java.io.File
import java.io.FileOutputStream

object ImageUtil {

    fun createTempImageFile(context: Context): Uri {
        val fileName = "cover_${System.currentTimeMillis()}.jpg"
        val dir = File(context.filesDir, "covers")
        if (!dir.exists()) dir.mkdirs()
        val file = File(dir, fileName)
        return FileProvider.getUriForFile(context, "${context.packageName}.fileprovider", file)
    }

    fun copyUriToInternal(context: Context, sourceUri: Uri): Uri {
        val fileName = "cover_${System.currentTimeMillis()}.jpg"
        val dir = File(context.filesDir, "covers")
        if (!dir.exists()) dir.mkdirs()
        val destFile = File(dir, fileName)

        context.contentResolver.openInputStream(sourceUri)?.use { input ->
            FileOutputStream(destFile).use { output ->
                input.copyTo(output)
            }
        }

        return FileProvider.getUriForFile(context, "${context.packageName}.fileprovider", destFile)
    }

    fun getDisplayName(context: Context, uri: Uri): String {
        var name = "unknown"
        context.contentResolver.query(uri, null, null, null, null)?.use { cursor ->
            val nameIndex = cursor.getColumnIndex(OpenableColumns.DISPLAY_NAME)
            if (cursor.moveToFirst() && nameIndex >= 0) {
                name = cursor.getString(nameIndex)
            }
        }
        return name
    }
}
