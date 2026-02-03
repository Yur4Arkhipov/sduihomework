package com.example.sduihomework.api

import com.example.sduihomework.dto.SduiElement
import retrofit2.http.GET

interface SduiApi {

    @GET("sdui/elements")
    suspend fun getSduiElements(): List<SduiElement>
}