package com.sonatoni.jubosangha.feature.home

import com.sonatoni.jubosangha.core.designsystem.BrandIdentity

enum class AppLanguage(val code: String, val label: String) {
    BN("bn", "বাংলা"),
    EN("en", "English")
}

/**
 * Presentation state only. Dashboard statistics are not stored here because this app
 * has no real data source. Values must come from a verified backend/API when available.
 */
data class HomeUiState(
    val language: AppLanguage = AppLanguage.BN,
    val darkTheme: Boolean = false,
    val organizationNameBn: String = BrandIdentity.organizationNameBn,
    val organizationNameEn: String = BrandIdentity.organizationNameEnTitleCase,
    val taglineBn: String = BrandIdentity.mottoBn,
    val taglineEn: String = BrandIdentity.mottoEn
)
