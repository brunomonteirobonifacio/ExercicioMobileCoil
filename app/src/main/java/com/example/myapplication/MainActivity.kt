package com.example.myapplication

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.material3.Button
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import coil.compose.AsyncImage
import kotlin.random.Random

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        setContent {
            Home()
        }
    }
}

@Composable
fun Home() {
    Column(
        modifier = Modifier
            .padding(15.dp)
            .fillMaxSize(),
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.Center
    ) {
        val imagens = listOf(
            "https://encrypted-tbn0.gstatic.com/images?q=tbn:ANd9GcSxtej7hFKzRxL4m6qS8meQYMxozJHLbdgNVw&s",
            "https://i.ytimg.com/vi/OiVh5USnLMk/hq720.jpg?sqp=-oaymwEhCK4FEIIDSFryq4qpAxMIARUAAAAAGAElAADIQj0AgKJD&rs=AOn4CLBXjaKazDF4dhsHQxKNsGE9xuvbCg",
            "https://i.ytimg.com/vi/8VCHCH7eAmo/oardefault.jpg?sqp=-oaymwEiCNAFENAFSFqQAgHyq4qpAxEIARUAAAAAJQAAyEI9AICiQw==&rs=AOn4CLDn40xbSifFTL3eJjtYUhD8Ukq6zw&usqp=CCk",
            "https://preview.redd.it/qual-sua-opini%C3%A3o-sobre-isso-v0-iz5ayijmzy6f1.jpeg?width=640&crop=smart&auto=webp&s=b7385d738ee454c43130cb9b33b9d4d042e18b2b",
            "https://encrypted-tbn0.gstatic.com/images?q=tbn:ANd9GcRg70LlAvvFa14DP14YBjqVigbbCoNoV3lwhQ&s",
            "https://i.pinimg.com/236x/cf/46/a1/cf46a1518232ab51d0dd2b3675d0016d.jpg",
            "https://i.pinimg.com/236x/3b/a7/af/3ba7af21d60ba4dc2a9da1084f503b9a.jpg",
            "https://i.pinimg.com/236x/59/39/e2/5939e200b7d4e700b3ef5bcf7aedc3ed.jpg",
            "https://i.pinimg.com/236x/52/50/ea/5250ea05dd0077dda7cb1a9331cfe524.jpg",
            "https://i.pinimg.com/236x/40/b8/d0/40b8d0aa249324df388bb2d232cc6b7b.jpg",
            "https://i.pinimg.com/236x/17/ab/da/17abdad52abab7dcb152eb13ed8250bb.jpg"
        )

        var imagemAtual by remember { mutableStateOf<String?>(null) }

        AsyncImage(
            model = imagemAtual,
            contentDescription = "Imagem",
            modifier = Modifier.size(500.dp)
        )

        Button(onClick = { imagemAtual = imagens[Random.nextInt(imagens.size)] }) { Text("Revelar Imagem") }
    }
}