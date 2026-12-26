package com.sonatoni.jubosangha.core.navigation

/**
 * Pure Kotlin navigation metadata for the Public + Member Android app.
 * Separated from Compose UI so destination rules are directly unit-testable on the JVM.
 */
data class MemberBottomDestination(
    val route: String,
    val labelBn: String,
    val labelEn: String
)

val memberBottomDestinations: List<MemberBottomDestination> = listOf(
    MemberBottomDestination(Routes.HOME, "হোম", "Home"),
    MemberBottomDestination(Routes.NOTICES, "নোটিশ", "Notices"),
    MemberBottomDestination(Routes.ACTIVITIES, "কার্যক্রম", "Activities"),
    MemberBottomDestination(Routes.MEMBERSHIP, "সদস্যপদ", "Membership"),
    MemberBottomDestination(Routes.PROFILE, "প্রোফাইল", "Profile")
)

val memberRootRoutes: Set<String> = memberBottomDestinations.map { it.route }.toSet()

/**
 * Routes detached from the member app NavHost because admin & admission workflows
 * belong to a separate future Admin application.
 */
val detachedAdminRoutes: Set<String> = setOf(
    Routes.ADMIN,
    Routes.ADMIN_LOGIN,
    Routes.APPLICATION_APPROVAL
)

/**
 * Bottom navigation is shown strictly on the five root member tabs and hidden on
 * detail, auth, registration, settings, and other pushed sub-screens.
 */
fun shouldShowBottomBar(route: String?): Boolean = route != null && route in memberRootRoutes

/**
 * Maps any member route to its owning root destination tab.
 */
fun activeRootTabForRoute(route: String?): String? = when (route) {
    Routes.HOME -> Routes.HOME
    Routes.NOTICES,
    Routes.NOTICE_DETAILS -> Routes.NOTICES
    Routes.ACTIVITIES,
    Routes.EVENTS,
    Routes.EVENT_DETAILS,
    Routes.MEETINGS,
    Routes.GALLERY -> Routes.ACTIVITIES
    Routes.MEMBERSHIP,
    Routes.MEMBERSHIP_APPLICATION,
    Routes.MEMBERS,
    Routes.MEMBER_DETAILS,
    Routes.COMMITTEE -> Routes.MEMBERSHIP
    Routes.PROFILE,
    Routes.SETTINGS,
    Routes.PUBLIC_PROFILE,
    Routes.NOTIFICATIONS,
    Routes.DONATIONS,
    Routes.FINANCE,
    Routes.INCOME_EXPENSE,
    Routes.REPORTS,
    Routes.RECEIPT,
    Routes.MORE,
    Routes.MEMBER_LOGIN,
    Routes.MEMBER_REGISTER -> Routes.PROFILE
    else -> null
}
