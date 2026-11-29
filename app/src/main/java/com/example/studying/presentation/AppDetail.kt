package com.example.studying.presentation

import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.lazy.LazyRow
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import androidx.lifecycle.viewmodel.compose.viewModel
import coil3.compose.AsyncImage
import com.example.studying.presentation.appdetails.AppDetailsViewModel
import com.example.studying.presentation.applist.AppListViewModel

@Composable
fun AppDetail(viewModel: AppListViewModel, id: String) {
    Column(horizontalAlignment = Alignment.CenterHorizontally) {
        val appDetailsViewModel = viewModel<AppDetailsViewModel>()
        appDetailsViewModel.getAppDetails(id)
        val appState by appDetailsViewModel.state.collectAsStateWithLifecycle()
        val state by viewModel.state.collectAsStateWithLifecycle()
        if (state.loading) {
            CircularProgressIndicator()
        } else {
            //App(state.items[id])
            if (appState.loading) {
                CircularProgressIndicator()
            } else {
                Column(horizontalAlignment = Alignment.CenterHorizontally) {
                    AsyncImage(appState.details.iconUrl, contentDescription = "")
                    Text(text = appState.details.title)
                    Text(text = appState.details.developer)
                    Text(text = appState.details.description)
                    Text(text = appState.details.category)
                }
            }
            Text("See also:")
            LazyRow {
                for (app in state.items) {
                    if (app.id != id) {
                        item {
                            App(app)
                        }
                    }
                }
            }
        }
    }
}
