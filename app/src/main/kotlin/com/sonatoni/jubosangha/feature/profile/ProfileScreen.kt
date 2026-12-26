package com.sonatoni.jubosangha.feature.profile

import androidx.compose.runtime.Composable
import com.sonatoni.jubosangha.core.ui.BackendRequiredState
import com.sonatoni.jubosangha.core.ui.ScreenScaffold

@Composable
fun ProfileScreen(isBn: Boolean, onBack: () -> Unit) {
    ScreenScaffold(title = if (isBn) "প্রোফাইল" else "User Profile", onBack = onBack) {
        BackendRequiredState(isBn)
    }
}
