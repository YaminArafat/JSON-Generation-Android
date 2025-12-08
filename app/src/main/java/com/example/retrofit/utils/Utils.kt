package com.example.retrofit.utils

import android.content.Context
import okhttp3.MediaType.Companion.toMediaTypeOrNull
import okhttp3.MultipartBody
import okhttp3.RequestBody.Companion.asRequestBody
import java.io.File

object Utils {

    fun copyAssetToTempFile(context: Context, assetFileName: String): File {
        val tempFile = File(context.cacheDir, assetFileName)
        context.assets.open(assetFileName).use { inputStream ->
            tempFile.outputStream().use { outputStream ->
                inputStream.copyTo(outputStream)
            }
        }
        return tempFile
    }


    fun prepareAudioPart(file: File): MultipartBody.Part {
        val requestFile = file.asRequestBody("audio/*".toMediaTypeOrNull())
        return MultipartBody.Part.createFormData("audio", file.name, requestFile)
    }

}