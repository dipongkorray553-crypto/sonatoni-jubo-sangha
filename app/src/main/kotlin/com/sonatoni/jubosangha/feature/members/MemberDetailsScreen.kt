package com.sonatoni.jubosangha.feature.members

import androidx.compose.runtime.Composable
import com.sonatoni.jubosangha.core.ui.BackendRequiredState
import com.sonatoni.jubosangha.core.ui.ScreenScaffold

@Composable
fun MemberDetailsScreen(isBn: Boolean, id: String, onBack: () -> Unit) {
    ScreenScaffold(title = if (isBn) "সদস্য প্রোফাইল" else "Member Profile", onBack = onBack) {
        BackendRequiredState(isBn)
    }
}
