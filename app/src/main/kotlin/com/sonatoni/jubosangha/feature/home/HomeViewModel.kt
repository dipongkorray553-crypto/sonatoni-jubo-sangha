package com.sonatoni.jubosangha.feature.home

import android.content.Context
import androidx.lifecycle.ViewModel
import androidx.lifecycle.ViewModelProvider
import com.sonatoni.jubosangha.core.data.AppPreferencesStore
import com.sonatoni.jubosangha.core.data.InMemoryAppPreferencesStore
import com.sonatoni.jubosangha.core.data.SharedPreferencesAppPreferencesStore
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update

class HomeViewModel(
    private val preferencesStore: AppPreferencesStore = InMemoryAppPreferencesStore()
) : ViewModel() {
    private val _uiState = MutableStateFlow(
        HomeUiState(
            language = preferencesStore.loadLanguage(),
            darkTheme = preferencesStore.loadDarkTheme()
        )
    )
    val uiState: StateFlow<HomeUiState> = _uiState.asStateFlow()

    fun setLanguage(language: AppLanguage) {
        preferencesStore.saveLanguage(language)
        _uiState.update { it.copy(language = language) }
    }

    fun setDarkTheme(enabled: Boolean) {
        preferencesStore.saveDarkTheme(enabled)
        _uiState.update { it.copy(darkTheme = enabled) }
    }

    fun toggleLanguage() {
        val next = if (_uiState.value.language == AppLanguage.BN) AppLanguage.EN else AppLanguage.BN
        setLanguage(next)
    }

    fun toggleTheme() {
        setDarkTheme(!_uiState.value.darkTheme)
    }

    companion object {
        fun factory(context: Context): ViewModelProvider.Factory =
            object : ViewModelProvider.Factory {
                @Suppress("UNCHECKED_CAST")
                override fun <T : ViewModel> create(modelClass: Class<T>): T {
                    require(modelClass.isAssignableFrom(HomeViewModel::class.java)) {
                        "Unknown ViewModel class: ${modelClass.name}"
                    }
                    return HomeViewModel(SharedPreferencesAppPreferencesStore(context)) as T
                }
            }
    }
}
