package com.example.navegationcomposejoss.navigation

import androidx.compose.runtime.Composable
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import com.example.navegationcomposejoss.screens.DetailScreen
import com.example.navegationcomposejoss.screens.HomeScreen

object Routes {
    const val HOME = "home"
    const val DETAIL = "detail"
}

@Composable
fun AppNavigation() {
    val navController = rememberNavController()

    NavHost(
        navController = navController,
        startDestination = Routes.HOME
    ) {
        composable(Routes.HOME) {
            HomeScreen(navController = navController)
        }

        composable(Routes.DETAIL) {
            val savedStateHandle = navController.previousBackStackEntry?.savedStateHandle

            val title = savedStateHandle?.get<String>("title") ?: ""
            val fullDesc = savedStateHandle?.get<String>("fullDesc") ?: ""

            DetailScreen(
                title = title,
                fullDescription = fullDesc,
                onBack = { navController.popBackStack() }
            )
        }
    }
}