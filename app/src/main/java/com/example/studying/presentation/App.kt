package com.example.studying.presentation

import androidx.compose.foundation.Image
import androidx.compose.foundation.layout.Column
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.painterResource
import coil3.compose.AsyncImage
import com.example.studying.domain.App

@Composable
fun App(app: App) {
    Column(horizontalAlignment = Alignment.CenterHorizontally) {
        AsyncImage(app.iconUrl, contentDescription = "")
        Text(text = app.title)
        Text(text = app.description)
        Text(text = app.category)
    }
}