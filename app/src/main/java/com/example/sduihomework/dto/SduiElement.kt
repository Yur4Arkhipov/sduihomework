package com.example.sduihomework.dto

import com.google.gson.annotations.SerializedName

sealed class SduiElement {
    abstract val type: String

    data class TextElement(
        override val type: String = "text",
        val text: String,
        @SerializedName("font_size")
        val fontSize: Int? = null,
        val color: String? = null
    ) : SduiElement()

    data class ImageElement(
        override val type: String = "image",
        val url: String,
        val width: Int? = null,
        val height: Int? = null,
        @SerializedName("content_description")
        val contentDescription: String? = null
    ) : SduiElement()

    data class ButtonElement(
        override val type: String = "button",
        val text: String,
        val action: String? = null,
        @SerializedName("background_color")
        val backgroundColor: String? = null
    ) : SduiElement()
}



