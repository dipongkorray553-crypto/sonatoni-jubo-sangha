package com.sonatoni.jubosangha.core.navigation

import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.lifecycle.viewmodel.compose.viewModel
import androidx.navigation.NavHostController
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import com.sonatoni.jubosangha.feature.home.AboutScreen
import com.sonatoni.jubosangha.feature.home.HomeScreen
import com.sonatoni.jubosangha.feature.home.HomeViewModel

object Routes {
    const val HOME = "home"
    const val ABOUT = "about"
}

@Composable
fun SonatoniNavHost(
    navController: NavHostController = rememberNavController(),
    homeViewModel: HomeViewModel = viewModel()
) {
    val uiState by homeViewModel.uiState.collectAsState()

    NavHost(
        navController = navController,
        startDestination = Routes.HOME
    ) {
        composable(Routes.HOME) {
            HomeScreen(
                state = uiState,
                onToggleLanguage = homeViewModel::toggleLanguage,
                onToggleTheme = homeViewModel::toggleTheme,
                onOpenAbout = { navController.navigate(Routes.ABOUT) }
            )
        }
        composable(Routes.ABOUT) {
            AboutScreen(
                language = uiState.language,
                onBack = { navController.popBackStack() }
            )
        }
    }
}
