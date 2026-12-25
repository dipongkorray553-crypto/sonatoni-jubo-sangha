package com.sonatoni.jubosangha

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.lifecycle.viewmodel.compose.viewModel
import com.sonatoni.jubosangha.core.designsystem.SonatoniJuboSanghaTheme
import com.sonatoni.jubosangha.core.navigation.SonatoniNavHost
import com.sonatoni.jubosangha.feature.home.HomeViewModel

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            val homeViewModel: HomeViewModel = viewModel()
            val uiState by homeViewModel.uiState.collectAsState()
            SonatoniJuboSanghaTheme(darkTheme = uiState.darkTheme) {
                SonatoniNavHost(homeViewModel = homeViewModel)
            }
        }
    }
}
