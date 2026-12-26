package com.sonatoni.jubosangha.feature.home

import com.sonatoni.jubosangha.core.navigation.Routes

/**
 * Pure Kotlin metadata for the redesigned Home screen.
 * Contains only genuine member-facing destinations and honest placeholder readouts
 * so structure and copy rules are directly unit-testable on the JVM.
 */
enum class HomeDestinationKey {
    MEMBERSHIP,
    NOTICES,
    EVENTS,
    MEMBERS,
    MEETINGS,
    GALLERY,
    FINANCE,
    PUBLIC_PROFILE,
    PROFILE
}

data class HomeQuickAction(
    val key: HomeDestinationKey,
    val route: String,
    val titleBn: String,
    val titleEn: String,
    val subtitleBn: String,
    val subtitleEn: String
)

data class HomeSnapshotMetric(
    val key: String,
    val labelBn: String,
    val labelEn: String,
    val placeholderValue: String = "—"
)

val homePrimaryQuickActions: List<HomeQuickAction> = listOf(
    HomeQuickAction(
        key = HomeDestinationKey.MEMBERSHIP,
        route = Routes.MEMBERSHIP,
        titleBn = "সদস্যপদ",
        titleEn = "Membership",
        subtitleBn = "কার্ড ও আবেদন",
        subtitleEn = "Card & apply"
    ),
    HomeQuickAction(
        key = HomeDestinationKey.NOTICES,
        route = Routes.NOTICES,
        titleBn = "নোটিশ বোর্ড",
        titleEn = "Notices",
        subtitleBn = "সংগঠনের ঘোষণা",
        subtitleEn = "Announcements"
    ),
    HomeQuickAction(
        key = HomeDestinationKey.EVENTS,
        route = Routes.EVENTS,
        titleBn = "ইভেন্ট",
        titleEn = "Events",
        subtitleBn = "অনুষ্ঠান ও সময়সূচি",
        subtitleEn = "Programs & dates"
    ),
    HomeQuickAction(
        key = HomeDestinationKey.MEMBERS,
        route = Routes.MEMBERS,
        titleBn = "সদস্য তালিকা",
        titleEn = "Directory",
        subtitleBn = "সদস্য পরিচিতি",
        subtitleEn = "Member list"
    )
)

val homeSecondaryLinks: List<HomeQuickAction> = listOf(
    HomeQuickAction(
        key = HomeDestinationKey.MEETINGS,
        route = Routes.MEETINGS,
        titleBn = "সভা ও আলোচনা",
        titleEn = "Meetings & Discussions",
        subtitleBn = "সভার সময়সূচি ও আলোচ্য বিষয়",
        subtitleEn = "Schedules and meeting agendas"
    ),
    HomeQuickAction(
        key = HomeDestinationKey.GALLERY,
        route = Routes.GALLERY,
        titleBn = "গ্যালারি ও মিডিয়া",
        titleEn = "Gallery & Media",
        subtitleBn = "সাংস্কৃতিক ও সামাজিক কার্যক্রমের ছবি",
        subtitleEn = "Photos from cultural and social programs"
    ),
    HomeQuickAction(
        key = HomeDestinationKey.FINANCE,
        route = Routes.FINANCE,
        titleBn = "আর্থিক স্বচ্ছতা",
        titleEn = "Financial Overview",
        subtitleBn = "আয়, ব্যয় ও অনুদানের হিসাব",
        subtitleEn = "Income, expenses and donation records"
    ),
    HomeQuickAction(
        key = HomeDestinationKey.PUBLIC_PROFILE,
        route = Routes.PUBLIC_PROFILE,
        titleBn = "সংগঠন পরিচিতি",
        titleEn = "Organization Profile",
        subtitleBn = "লক্ষ্য, উদ্দেশ্য ও মূল্যবোধ",
        subtitleEn = "Mission, vision and heritage values"
    )
)

/**
 * Honest unverified summary slots. Never stores demo counts or currency totals.
 */
val homeSnapshotMetrics: List<HomeSnapshotMetric> = listOf(
    HomeSnapshotMetric(
        key = "total_members",
        labelBn = "মোট সদস্য",
        labelEn = "Members"
    ),
    HomeSnapshotMetric(
        key = "membership_status",
        labelBn = "সদস্যপদ",
        labelEn = "Membership"
    ),
    HomeSnapshotMetric(
        key = "donations",
        labelBn = "অনুদান",
        labelEn = "Donations"
    )
)

fun HomeQuickAction.localizedTitle(language: AppLanguage): String =
    if (language == AppLanguage.BN) titleBn else titleEn

fun HomeQuickAction.localizedSubtitle(language: AppLanguage): String =
    if (language == AppLanguage.BN) subtitleBn else subtitleEn

fun HomeSnapshotMetric.localizedLabel(language: AppLanguage): String =
    if (language == AppLanguage.BN) labelBn else labelEn
