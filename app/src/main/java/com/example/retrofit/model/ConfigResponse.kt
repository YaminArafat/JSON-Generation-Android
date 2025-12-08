package com.example.retrofit.model

import com.google.gson.GsonBuilder
import com.google.gson.annotations.SerializedName

data class ConfigResponse(
    @SerializedName("Config")
    val config: Config
)

data class Config(
    @SerializedName("Background")
    val background: Background,
    @SerializedName("Dial")
    val dial: Dial?,
    @SerializedName("Widget")
    val widget: Widget?,
    @SerializedName("Clock")
    val clock: Clock,
    @SerializedName("Text")
    val text: Text?
)

data class Background(
    val color: String?,
    val image: String?
)

data class Dial(
    val type: String?
)

data class Clock(
    val type: String,
    val color: String,
    val position: String
)

data class Text(
    val content: String?,
    val fontStyle: String,
    val color: String,
    val position: String
)

data class Widget(
    val color: String,
    @SerializedName("Item")
    val items: ArrayList<Item?>?
)

data class Item(
    val name: String?,
    val type: String?,
    val position: String?
)

fun ConfigResponse.formatJson(): String {
    val gson = GsonBuilder().setPrettyPrinting().create()
    return gson.toJson(this)
}
