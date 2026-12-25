package com.sonatoni.jubosangha.feature.home

import com.sonatoni.jubosangha.core.designsystem.BrandIdentity
import com.sonatoni.jubosangha.data.preview.PreviewData

enum class AppLanguage(val code: String, val label: String) {
    BN("bn", "বাংলা"),
    EN("en", "English")
}

data class HomeUiState(
    val language: AppLanguage = AppLanguage.BN,
    val darkTheme: Boolean = false,
    val organizationNameBn: String = BrandIdentity.organizationNameBn,
    val organizationNameEn: String = BrandIdentity.organizationNameEnTitleCase,
    val taglineBn: String = BrandIdentity.mottoBn,
    val taglineEn: String = BrandIdentity.mottoEn,
    val totalMembers: Int = PreviewData.totalMembers,
    val activeMembers: Int = PreviewData.activeMembers,
    val pendingApplications: Int = PreviewData.pendingApplications,
    val totalDonations: Double = PreviewData.totalDonations,
    val monthlyIncome: Double = PreviewData.totalIncome,
    val monthlyExpense: Double = PreviewData.totalExpense
)
