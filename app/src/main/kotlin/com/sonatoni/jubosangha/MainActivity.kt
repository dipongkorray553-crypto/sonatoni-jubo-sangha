package com.sonatoni.jubosangha

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.core.splashscreen.SplashScreen.Companion.installSplashScreen
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.lifecycle.viewmodel.compose.viewModel
import com.sonatoni.jubosangha.core.designsystem.SonatoniJuboSanghaTheme
import com.sonatoni.jubosangha.core.navigation.AppRoot
import com.sonatoni.jubosangha.feature.home.AppLanguage
import com.sonatoni.jubosangha.feature.home.HomeViewModel

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        installSplashScreen()
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            val vm: HomeViewModel = viewModel(
                factory = HomeViewModel.factory(applicationContext)
            )
            val state by vm.uiState.collectAsState()
            SonatoniJuboSanghaTheme(
                darkTheme = state.darkTheme,
                useBengali = state.language == AppLanguage.BN
            ) {
                AppRoot(homeViewModel = vm)
            }
        }
    }
}
