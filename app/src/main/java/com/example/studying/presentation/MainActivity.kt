package com.example.studying.presentation

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.layout.Column
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.ui.tooling.preview.Preview
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import androidx.lifecycle.viewmodel.compose.viewModel
import androidx.navigation.NavController
import androidx.navigation.NavType
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import androidx.navigation.navArgument
import com.example.studying.presentation.appdetails.AppDetails
import com.example.studying.presentation.appdetails.AppDetailsViewModel
import com.example.studying.presentation.applist.AppListViewModel
import com.example.studying.presentation.theme.StudyingTheme

const val HOME_DEST = "home"
const val APP_DEST = "app"

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent {
            StudyingTheme {
                //val detailsViewModel = viewModel<AppDetailsViewModel>()
                //AppDetails(detailsViewModel)
                val listViewModel = viewModel<AppListViewModel>()
                listViewModel.getAppList()
                RootNavHost(listViewModel)
            }
        }
    }
}

@Composable
fun RootNavHost(viewModel: AppListViewModel) {
    val myNavController = rememberNavController()
    //LaunchedEffect(Unit) {
    //    viewModel.getContent()
    //}
    NavHost(navController = myNavController, startDestination = HOME_DEST) {
        composable(HOME_DEST) {HomeScreen(viewModel, myNavController)}
        //composable( route = APP_DEST) {AppDetail(Apps[0])}
        composable(
            route = "${APP_DEST}/{id}",
            //arguments = listOf(navArgument("id") { type = NavType.IntType }
            arguments = listOf(navArgument("id") { type = NavType.StringType })
        ) { backStackEntry ->
            val id = backStackEntry.arguments?.getString("id")
            AppDetail(viewModel, id = requireNotNull(id))
        }
    }
}

@Composable
fun HomeScreen(viewModel : AppListViewModel, navController: NavController) {
    val state by viewModel.state.collectAsStateWithLifecycle()
    Column {
        ToolBar()
        if (state.loading) {
            CircularProgressIndicator()
        } else {
            AppList(state.items, navController)
        }
    }
}

@Preview(showBackground = true)
@Composable
fun Preview() {
    StudyingTheme {
        Column {
            //RootNavHost()
        }
    }
}