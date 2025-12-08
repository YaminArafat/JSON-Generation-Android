package com.example.retrofit.model

import android.content.Context
import android.media.MediaRecorder
import android.os.Environment
import okhttp3.MediaType.Companion.toMediaTypeOrNull
import okhttp3.MultipartBody
import okhttp3.RequestBody.Companion.asRequestBody
import java.io.File

class AudioRecorder(context: Context) {
    private var mediaRecorder: MediaRecorder? = null
    private var fileName = "recorded_audio.mp3"
    private var outputFile: File? = null
    private var recordingState = false


    fun startRecording(fileName: String) {
        this.fileName = "$fileName.mp3"
        this.outputFile = File(Environment.getExternalStoragePublicDirectory(Environment.DIRECTORY_MUSIC), this.fileName)
        mediaRecorder = MediaRecorder().apply {
//            val context = LocalContext.current
//            WFLog.d("AudioRecorder", "startRecording checkSelfPermission ${ContextCompat.checkSelfPermission(context, Manifest.permission.RECORD_AUDIO) == PackageManager.PERMISSION_DENIED}")
            setAudioSource(MediaRecorder.AudioSource.MIC)
            setOutputFormat(MediaRecorder.OutputFormat.MPEG_4)
            setAudioEncoder(MediaRecorder.AudioEncoder.AAC)
            setOutputFile(outputFile?.absolutePath)
            prepare()
            start()
            recordingState  =true
        }
    }

    fun stopRecording(): Boolean {
        if (recordingState) {
            mediaRecorder?.apply {
                stop()
                release()
            }
            mediaRecorder = null
            return true
        }
        return false
    }

    fun pauseRecording() {
        if (recordingState) {
            mediaRecorder?.pause()
        }
    }

    fun resumeRecording() {
        if (recordingState) {
            mediaRecorder?.resume()
        }
    }

    fun prepareAudioPart(): MultipartBody.Part {
//        val file = File(outputFile.absolutePath)
        val requestFile = outputFile?.asRequestBody("audio/mp3".toMediaTypeOrNull())
        return MultipartBody.Part.createFormData("audio", outputFile?.name, requestFile!!)
    }
}