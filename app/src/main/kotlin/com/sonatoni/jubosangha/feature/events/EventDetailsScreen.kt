package com.sonatoni.jubosangha.feature.events

import androidx.compose.runtime.Composable
import com.sonatoni.jubosangha.core.ui.BackendRequiredState
import com.sonatoni.jubosangha.core.ui.ScreenScaffold

@Composable
fun EventDetailsScreen(isBn: Boolean, id: String, onBack: () -> Unit) {
    ScreenScaffold(title = if (isBn) "ইভেন্ট বিবরণ" else "Event Details", onBack = onBack) {
        BackendRequiredState(isBn)
    }
}
