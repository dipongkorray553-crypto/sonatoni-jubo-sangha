package com.sonatoni.jubosangha.feature.admin

import androidx.compose.runtime.Composable
import com.sonatoni.jubosangha.core.ui.BackendRequiredState
import com.sonatoni.jubosangha.core.ui.ScreenScaffold

@Composable
fun AdminDashboardScreen(isBn: Boolean, onBack: () -> Unit, onOpen: (String) -> Unit) {
    ScreenScaffold(title = if (isBn) "এডমিন ড্যাশবোর্ড" else "Admin Dashboard", onBack = onBack) {
        BackendRequiredState(isBn)
    }
}
