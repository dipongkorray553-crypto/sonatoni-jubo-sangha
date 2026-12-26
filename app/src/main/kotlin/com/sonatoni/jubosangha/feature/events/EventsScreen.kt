package com.sonatoni.jubosangha.feature.events

import androidx.compose.runtime.Composable
import com.sonatoni.jubosangha.core.ui.BackendRequiredState
import com.sonatoni.jubosangha.core.ui.ScreenScaffold

@Composable
fun EventsScreen(isBn: Boolean, onBack: () -> Unit) {
    ScreenScaffold(title = if (isBn) "ইভেন্ট" else "Events", onBack = onBack) {
        BackendRequiredState(isBn)
    }
}
