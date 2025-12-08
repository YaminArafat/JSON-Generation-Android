package com.example.retrofit.network

import com.example.retrofit.model.SpeechToText
import com.example.retrofit.model.InputRequest
import com.example.retrofit.model.ConfigResponse
import okhttp3.MultipartBody
import retrofit2.Call
import retrofit2.Response
import retrofit2.http.Body
import retrofit2.http.Headers
import retrofit2.http.Multipart
import retrofit2.http.POST
import retrofit2.http.Part

interface ApiService {
    @Headers("Content-Type: application/json")
    @POST("api/process")
    fun processText(@Body request: InputRequest): Call<ConfigResponse>

    @Multipart
    @POST("/api/upload_audio")
    suspend fun uploadAudio(
        @Part audio: MultipartBody.Part
    ): Response<ConfigResponse>
}