package com.example.retrofit.viewmodel

import android.content.Context
import android.util.Log
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.setValue
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.retrofit.model.SpeechToText
import com.example.retrofit.model.ConfigResponse
import com.example.retrofit.network.RetrofitInstance
import com.example.retrofit.model.InputRequest
import com.example.retrofit.utils.Utils.copyAssetToTempFile
import com.example.retrofit.utils.Utils.prepareAudioPart
import kotlinx.coroutines.launch
import retrofit2.Response
import retrofit2.Call
import retrofit2.Callback

class ServerViewModel : ViewModel() {
    var result by mutableStateOf<ConfigResponse?>(null)
    var error by mutableStateOf<String?>(null)

    fun sendInputText(input: String) {
        val request = InputRequest(input)
        val call = RetrofitInstance.apiService.processText(request)
        call.enqueue(object : Callback<ConfigResponse> {
            override fun onResponse(call: Call<ConfigResponse>, response: Response<ConfigResponse>) {
                Log.d("ServerViewModel", "sendInputText onResponse $response")
                if (response.isSuccessful) {
                    val body = response.body()
                    if (body != null) {
                        Log.d("ServerViewModel", "sendInputText onResponse body ${response.body()?.toString()}")
                        result = body
                    } else {
                        error = "Server error: ${response.code()}"
                    }
                } else {
                    error = "Server error: ${response.code()}"
                }
            }

            override fun onFailure(call: Call<ConfigResponse>, t: Throwable) {
               error = "Network error: ${t.message}"
            }
        })
    }
    fun uploadAudioFile(context: Context, fileName: String) {
        val file = copyAssetToTempFile(context, fileName)
        val audioPart = prepareAudioPart(file)

        viewModelScope.launch {
            try {
                val response = RetrofitInstance.apiService.uploadAudio(audioPart)
                if (response.isSuccessful) {
                    val body = response.body()
                    if (body != null) {
                        Log.d(
                            "ServerViewModel",
                            "Upload successful: ${response.body()?.toString()}"
                        )
                        result = body
                    } else {
                        error = "Server error: ${response.code()}"
                    }
                } else {
                    Log.d("ServerViewModel", "Upload failed: ${response.errorBody()?.string()}")
                    error = "Server error: ${response.code()}"
                }
            } catch (e: Exception) {
                Log.d("ServerViewModel", "Upload exception: ${e.localizedMessage}")
            }
        }
    }
}
