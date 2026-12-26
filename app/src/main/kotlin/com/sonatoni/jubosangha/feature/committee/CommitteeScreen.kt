package com.sonatoni.jubosangha.feature.committee

import androidx.compose.runtime.Composable
import com.sonatoni.jubosangha.core.ui.BackendRequiredState
import com.sonatoni.jubosangha.core.ui.ScreenScaffold

@Composable
fun CommitteeScreen(isBn: Boolean, onBack: () -> Unit) {
    ScreenScaffold(title = if (isBn) "কমিটি" else "Committee", onBack = onBack) {
        BackendRequiredState(isBn)
    }
}
