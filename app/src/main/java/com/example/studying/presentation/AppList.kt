package com.example.studying.presentation

import androidx.compose.foundation.Image
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.unit.dp
import androidx.navigation.NavController
import coil3.compose.AsyncImage
import com.example.studying.domain.App

@Composable
fun AppList(apps: List<App>, navController: NavController) {
    LazyColumn {
        for (app in apps) {
            item {
                //val app = apps[n]
                Row(verticalAlignment = Alignment.CenterVertically,
                    modifier = Modifier.clickable(onClick = {
                        //navController.navigate("$APP_DEST/$n")
                        navController.navigate("$APP_DEST/${app.id}")
                    })) {
                    AsyncImage(model = app.iconUrl, contentDescription = "")
                    Column(modifier = Modifier.padding(16.dp)) {
                        Text(text = app.title)
                        Text(text = app.description)
                        Text(text = app.category)
                    }
                }
            }
        }
    }
}