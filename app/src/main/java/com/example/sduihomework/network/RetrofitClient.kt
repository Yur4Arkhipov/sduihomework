package com.example.sduihomework.network

import com.example.sduihomework.api.SduiApi
import com.example.sduihomework.dto.SduiElement
import com.example.sduihomework.dto.SduiElementDeserializer
import com.google.gson.GsonBuilder
import okhttp3.OkHttpClient
import okhttp3.logging.HttpLoggingInterceptor
import retrofit2.Retrofit
import retrofit2.converter.gson.GsonConverterFactory


object RetrofitClient {

    // Использовался сайт mockApi.io
    private const val BASE_URL = "https://69821e6bc9a606f5d4491df5.mockapi.io/"

    private val gson = GsonBuilder()
        .registerTypeAdapter(SduiElement::class.java, SduiElementDeserializer())
        .create()

    private val okHttpClient = OkHttpClient.Builder()
        .addInterceptor(HttpLoggingInterceptor().apply {
            level = HttpLoggingInterceptor.Level.BODY
        })
        .build()

    private val retrofit: Retrofit by lazy {
        Retrofit.Builder()
            .baseUrl(BASE_URL)
            .client(okHttpClient)
            .addConverterFactory(GsonConverterFactory.create(gson))
            .build()
    }

    val sduiApi: SduiApi by lazy {
        retrofit.create(SduiApi::class.java)
    }
}