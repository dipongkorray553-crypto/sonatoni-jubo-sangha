package com.sonatoni.jubosangha.feature.home

import androidx.lifecycle.ViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update

class HomeViewModel : ViewModel() {
    private val _uiState = MutableStateFlow(HomeUiState())
    val uiState: StateFlow<HomeUiState> = _uiState.asStateFlow()

    fun toggleLanguage() {
        _uiState.update { s -> s.copy(language = if (s.language == AppLanguage.BN) AppLanguage.EN else AppLanguage.BN) }
    }

    fun toggleTheme() {
        _uiState.update { s -> s.copy(darkTheme = !s.darkTheme) }
    }
}
