package com.example.sduihomework.dto

import com.google.gson.*
import java.lang.reflect.Type

class SduiElementDeserializer : JsonDeserializer<SduiElement> {
    override fun deserialize(
        json: JsonElement?,
        typeOfT: Type?,
        context: JsonDeserializationContext?
    ): SduiElement {
        val jsonObject = json?.asJsonObject
            ?: throw JsonParseException("SduiElement cannot be null")

        val type = jsonObject.get("type")?.asString
            ?: throw JsonParseException("SduiElement must have a 'type' field")

        return when (type) {
            "text" -> {
                SduiElement.TextElement(
                    type = type,
                    text = jsonObject.get("text")?.asString ?: "",
                    fontSize = jsonObject.get("font_size")?.asInt,
                    color = jsonObject.get("color")?.asString
                )
            }
            "image" -> {
                SduiElement.ImageElement(
                    type = type,
                    url = jsonObject.get("url")?.asString ?: "",
                    width = jsonObject.get("width")?.asInt,
                    height = jsonObject.get("height")?.asInt,
                    contentDescription = jsonObject.get("content_description")?.asString
                )
            }
            "button" -> {
                SduiElement.ButtonElement(
                    type = type,
                    text = jsonObject.get("text")?.asString ?: "",
                    action = jsonObject.get("action")?.asString,
                    backgroundColor = jsonObject.get("background_color")?.asString
                )
            }
            else -> throw JsonParseException("Unknown SDUI element type: $type")
        }
    }
}