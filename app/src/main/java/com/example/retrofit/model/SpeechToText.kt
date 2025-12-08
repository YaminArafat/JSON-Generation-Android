package com.example.retrofit.model

import com.google.gson.GsonBuilder

data class SpeechToText(
    val message: String,
    val path: String,
    val text: String
)


fun SpeechToText.formatJson(): String {
    val gson = GsonBuilder().setPrettyPrinting().create()
    return gson.toJson(this)
}