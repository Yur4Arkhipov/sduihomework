package com.example.sduihomework.service

import com.example.sduihomework.dto.SduiElement
import com.example.sduihomework.dto.SduiElementDeserializer
import com.example.sduihomework.network.RetrofitClient
import com.google.gson.GsonBuilder
import com.google.gson.reflect.TypeToken
import kotlinx.coroutines.delay

class SduiService(private val useMockData: Boolean = true) {

    private val gson = GsonBuilder()
        .registerTypeAdapter(SduiElement::class.java, SduiElementDeserializer())
        .create()

    suspend fun getSduiElements(): List<SduiElement> {
        return if (useMockData) {
            getMockElements()
        } else {
            getRealElements()
        }
    }

    private suspend fun getRealElements(): List<SduiElement> {
        return try {
            RetrofitClient.sduiApi.getSduiElements()
        } catch (e: Exception) {
            throw Exception("Ошибка загрузки данных с сервера: ${e.message}", e)
        }
    }

    private suspend fun getMockElements(): List<SduiElement> {
        delay(500)

        val jsonResponse = """
            [
                {
                    "type": "text",
                    "text": "SDUI! SDUI! SDUI!",
                    "font_size": 24,
                    "color": "#FF6200EE"
                },
                {
                    "type": "image",
                    "url": "https://picsum.photos/400/200",
                    "width": 400,
                    "height": 200,
                    "content_description": "Случайное изображение"
                },
                {
                    "type": "text",
                    "text": "Еще текст",
                    "font_size": 16,
                    "color": "#FF000000"
                },
                {
                    "type": "button",
                    "text": "Кнопка",
                    "action": "show_toast",
                    "background_color": "#FF03DAC5"
                },
                {
                    "type": "image",
                    "url": "https://picsum.photos/400/200",
                    "width": 400,
                    "height": 200,
                    "content_description": "Случайное изображение"
                },
                {
                    "type": "button",
                    "text": "Кнопка",
                    "action": "show_toast",
                    "background_color": "#FFBB86FC"
                }
            ]
        """.trimIndent()

        val listType = object : TypeToken<List<SduiElement>>() {}.type
        return gson.fromJson(jsonResponse, listType)
    }
}