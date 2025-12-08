package com.example.retrofit.ui

import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.Button
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.text.font.FontFamily
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import coil.compose.AsyncImage
import com.example.retrofit.model.formatJson
import com.example.retrofit.viewmodel.ServerViewModel

@Composable
fun MainScreen(viewModel: ServerViewModel) {

    var inputText by remember { mutableStateOf("") }

    Column(Modifier.padding(16.dp)) {
        val context = LocalContext.current
//        val launcher = rememberLauncherForActivityResult(
//            contract = ActivityResultContracts.GetContent()
//        ) { uri ->
//            uri?.let {
//                val inputStream = context.contentResolver.openInputStream(uri)
//                val file = File(context.cacheDir, "temp_audio.mp3")
//                inputStream?.use { file.outputStream().use { out -> it.copyTo(out) } }
//                viewModel.uploadAudioFile(context)
//            }
//        }

//        Button(onClick = { launcher.launch("audio/*") }) {
//            Text("Pick and Upload Audio")
//        }
        viewModel.result?.let { response ->
            Spacer(modifier = Modifier.padding(top = 16.dp))
            Text("Speech-to-Text", fontWeight = FontWeight.Bold)
            Text(
                text = remember { response.formatJson() },
                modifier = Modifier
                    .padding(8.dp)
                    .verticalScroll(rememberScrollState()),
                style = TextStyle(fontFamily = FontFamily.Monospace)
            )

            Spacer(modifier = Modifier.height(16.dp))
        }
        Button(onClick = { viewModel.uploadAudioFile(context, "Step by Step Beginner Gym Guide (Full Training Plan  All You Need To Know).mp3") }) {
            Text("Upload Audio")
        }
        Spacer(modifier = Modifier.height(16.dp))

        OutlinedTextField(
            value = inputText,
            onValueChange = { inputText = it },
            label = { Text("Enter text") },
            modifier = Modifier.fillMaxWidth()
        )

        Spacer(modifier = Modifier.height(16.dp))

        Button(onClick = { viewModel.sendInputText(inputText) }) {
            Text("Submit")
        }

        Spacer(modifier = Modifier.height(16.dp))

        viewModel.result?.let { response ->
            Text("JSON Output:", fontWeight = FontWeight.Bold)
            Text(
                text = remember { response.formatJson() },
                modifier = Modifier
                    .padding(8.dp)
                    .verticalScroll(rememberScrollState()),
                style = TextStyle(fontFamily = FontFamily.Monospace)
            )

            Spacer(modifier = Modifier.height(16.dp))

            Text("Image Output:", fontWeight = FontWeight.Bold)
            AsyncImage(
                model = response.config.background.image,
                contentDescription = "Generated Image",
                modifier = Modifier
                    .fillMaxWidth()
                    .height(200.dp)
            )
        }

        viewModel.error?.let {
            Text("Error: $it", color = Color.Red)
        }
    }
}