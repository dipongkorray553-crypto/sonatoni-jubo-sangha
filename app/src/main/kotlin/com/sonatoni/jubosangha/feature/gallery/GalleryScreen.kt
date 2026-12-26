package com.sonatoni.jubosangha.feature.gallery

import androidx.compose.runtime.Composable
import com.sonatoni.jubosangha.core.ui.BackendRequiredState
import com.sonatoni.jubosangha.core.ui.ScreenScaffold

@Composable
fun GalleryScreen(isBn: Boolean, onBack: () -> Unit) {
    ScreenScaffold(title = if (isBn) "গ্যালারি" else "Gallery", onBack = onBack) {
        BackendRequiredState(isBn)
    }
}
