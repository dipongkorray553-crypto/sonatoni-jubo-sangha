package com.sonatoni.jubosangha.core.navigation

import org.junit.Assert.assertEquals
import org.junit.Assert.assertFalse
import org.junit.Assert.assertNull
import org.junit.Assert.assertTrue
import org.junit.Test

class MemberNavigationTest {

    @Test
    fun `bottom navigation contains exact five member root destinations in order`() {
        assertEquals(
            listOf(
                Routes.HOME,
                Routes.NOTICES,
                Routes.ACTIVITIES,
                Routes.MEMBERSHIP,
                Routes.PROFILE
            ),
            memberBottomDestinations.map { it.route }
        )
        assertEquals(
            listOf("হোম", "নোটিশ", "কার্যক্রম", "সদস্যপদ", "প্রোফাইল"),
            memberBottomDestinations.map { it.labelBn }
        )
        assertEquals(
            listOf("Home", "Notices", "Activities", "Membership", "Profile"),
            memberBottomDestinations.map { it.labelEn }
        )
    }

    @Test
    fun `bottom navigation excludes all detached admin and admission routes`() {
        val bottomRoutes = memberBottomDestinations.map { it.route }.toSet()
        detachedAdminRoutes.forEach { adminRoute ->
            assertFalse("Admin route $adminRoute must not appear in bottom nav", adminRoute in bottomRoutes)
            assertFalse("Admin route $adminRoute must not show bottom bar", shouldShowBottomBar(adminRoute))
            assertNull("Admin route $adminRoute must not map to a member tab", activeRootTabForRoute(adminRoute))
        }
    }

    @Test
    fun `bottom bar is shown only on the five root tabs`() {
        val rootRoutes = listOf(
            Routes.HOME,
            Routes.NOTICES,
            Routes.ACTIVITIES,
            Routes.MEMBERSHIP,
            Routes.PROFILE
        )
        rootRoutes.forEach { route ->
            assertTrue("Expected bottom bar visible on $route", shouldShowBottomBar(route))
        }

        val subScreenRoutes = listOf(
            null,
            Routes.NOTICE_DETAILS,
            Routes.EVENTS,
            Routes.EVENT_DETAILS,
            Routes.MEETINGS,
            Routes.GALLERY,
            Routes.MEMBERS,
            Routes.MEMBER_DETAILS,
            Routes.MEMBERSHIP_APPLICATION,
            Routes.COMMITTEE,
            Routes.FINANCE,
            Routes.DONATIONS,
            Routes.INCOME_EXPENSE,
            Routes.RECEIPT,
            Routes.REPORTS,
            Routes.NOTIFICATIONS,
            Routes.PUBLIC_PROFILE,
            Routes.SETTINGS,
            Routes.MORE,
            Routes.MEMBER_LOGIN,
            Routes.MEMBER_REGISTER
        )
        subScreenRoutes.forEach { route ->
            assertFalse("Expected bottom bar hidden on $route", shouldShowBottomBar(route))
        }
    }

    @Test
    fun `member sub-routes map cleanly to their owning root tab`() {
        assertEquals(Routes.NOTICES, activeRootTabForRoute(Routes.NOTICES))
        assertEquals(Routes.NOTICES, activeRootTabForRoute(Routes.NOTICE_DETAILS))
        assertFalse(shouldShowBottomBar(Routes.NOTICE_DETAILS))

        assertEquals(Routes.ACTIVITIES, activeRootTabForRoute(Routes.EVENTS))
        assertEquals(Routes.ACTIVITIES, activeRootTabForRoute(Routes.EVENT_DETAILS))
        assertEquals(Routes.ACTIVITIES, activeRootTabForRoute(Routes.MEETINGS))
        assertEquals(Routes.ACTIVITIES, activeRootTabForRoute(Routes.GALLERY))

        assertEquals(Routes.MEMBERSHIP, activeRootTabForRoute(Routes.MEMBERSHIP_APPLICATION))
        assertEquals(Routes.MEMBERSHIP, activeRootTabForRoute(Routes.MEMBERS))
        assertEquals(Routes.MEMBERSHIP, activeRootTabForRoute(Routes.MEMBER_DETAILS))
        assertEquals(Routes.MEMBERSHIP, activeRootTabForRoute(Routes.COMMITTEE))

        assertEquals(Routes.PROFILE, activeRootTabForRoute(Routes.SETTINGS))
        assertEquals(Routes.PROFILE, activeRootTabForRoute(Routes.DONATIONS))
        assertEquals(Routes.PROFILE, activeRootTabForRoute(Routes.FINANCE))
        assertEquals(Routes.PROFILE, activeRootTabForRoute(Routes.INCOME_EXPENSE))
        assertEquals(Routes.PROFILE, activeRootTabForRoute(Routes.REPORTS))
        assertEquals(Routes.PROFILE, activeRootTabForRoute(Routes.RECEIPT))
        assertEquals(Routes.PROFILE, activeRootTabForRoute(Routes.NOTIFICATIONS))
        assertEquals(Routes.PROFILE, activeRootTabForRoute(Routes.PUBLIC_PROFILE))
        assertEquals(Routes.PROFILE, activeRootTabForRoute(Routes.MORE))
        assertEquals(Routes.PROFILE, activeRootTabForRoute(Routes.MEMBER_LOGIN))
        assertEquals(Routes.PROFILE, activeRootTabForRoute(Routes.MEMBER_REGISTER))
    }
}
