package com.sonatoni.jubosangha.feature.meetings

import androidx.compose.runtime.Composable
import com.sonatoni.jubosangha.core.ui.BackendRequiredState
import com.sonatoni.jubosangha.core.ui.ScreenScaffold

@Composable
fun MeetingsScreen(isBn: Boolean, onBack: () -> Unit) {
    ScreenScaffold(title = if (isBn) "সভা" else "Meetings", onBack = onBack) {
        BackendRequiredState(isBn)
    }
}
