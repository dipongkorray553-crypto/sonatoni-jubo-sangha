package com.sonatoni.jubosangha.feature.applications

import androidx.compose.runtime.Composable
import com.sonatoni.jubosangha.core.ui.BackendRequiredState
import com.sonatoni.jubosangha.core.ui.ScreenScaffold

@Composable
fun ApplicationApprovalScreen(isBn: Boolean, onBack: () -> Unit) {
    ScreenScaffold(title = if (isBn) "আবেদন অনুমোদন" else "Application Approval", onBack = onBack) {
        BackendRequiredState(isBn)
    }
}
