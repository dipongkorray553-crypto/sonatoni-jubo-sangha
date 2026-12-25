package com.sonatoni.jubosangha.feature.home

import com.sonatoni.jubosangha.domain.model.ModuleItem

data class HomeUiState(
    val organizationNameBn: String = "সোনাতনী যুব সংঘ",
    val organizationNameEn: String = "Sonatoni Jubo Sangha",
    val taglineBn: String = "ঐক্য • সেবা • সংস্কৃতি",
    val taglineEn: String = "Unity • Service • Culture",
    val language: AppLanguage = AppLanguage.BN,
    val darkTheme: Boolean = false,
    val modules: List<ModuleItem> = defaultModules()
)

enum class AppLanguage(val tag: String, val label: String) {
    BN("bn", "বাংলা"),
    EN("en", "English")
}

fun defaultModules(): List<ModuleItem> = listOf(
    ModuleItem("members", "Members / সদস্য", "Member directory & profiles", "সদস্য তালিকা ও প্রোফাইল"),
    ModuleItem("notices", "Notices / নোটিশ", "Announcements and updates", "ঘোষণা ও আপডেট"),
    ModuleItem("events", "Events / ইভেন্ট", "Programs and registrations", "অনুষ্ঠান ও নিবন্ধন"),
    ModuleItem("finance", "Finance / হিসাব", "Donations, income & expense", "দান, আয় ও ব্যয়"),
    ModuleItem("meetings", "Meetings / সভা", "Meetings and attendance", "সভা ও উপস্থিতি"),
    ModuleItem("gallery", "Gallery / গ্যালারি", "Photos and media", "ছবি ও মিডিয়া")
)
