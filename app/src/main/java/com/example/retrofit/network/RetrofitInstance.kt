package com.example.retrofit.network

import okhttp3.OkHttpClient
import retrofit2.Retrofit
import retrofit2.converter.gson.GsonConverterFactory
import java.util.concurrent.TimeUnit

object RetrofitInstance {
    // Replace this with your actual server IP and port:
    private const val BASE_URL = "http://192.168.0.68:5000/"

    private val okHttpClient = OkHttpClient.Builder()
        .connectTimeout(60, TimeUnit.SECONDS)  // Increase if needed
        .writeTimeout(5, TimeUnit.MINUTES)     // Longer write timeout for large uploads
        .readTimeout(5, TimeUnit.MINUTES)      // Read timeout for slower server responses
        .build()

    val retrofit: Retrofit = Retrofit.Builder()
        .baseUrl(BASE_URL)
        .client(okHttpClient)
        .addConverterFactory(GsonConverterFactory.create())
        .build()

    val apiService: ApiService = retrofit.create(ApiService::class.java)
}