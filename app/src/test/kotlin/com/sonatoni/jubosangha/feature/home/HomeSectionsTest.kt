package com.sonatoni.jubosangha.feature.home

import com.sonatoni.jubosangha.core.navigation.Routes
import com.sonatoni.jubosangha.core.navigation.detachedAdminRoutes
import org.junit.Assert.assertEquals
import org.junit.Assert.assertFalse
import org.junit.Assert.assertTrue
import org.junit.Test

class HomeSectionsTest {

    @Test
    fun `home quick actions and links exclude all detached admin routes`() {
        val allItems = homePrimaryQuickActions + homeSecondaryLinks
        allItems.forEach { item ->
            assertFalse(
                "Home item ${item.key} must not expose admin route ${item.route}",
                item.route in detachedAdminRoutes
            )
        }
    }

    @Test
    fun `home primary actions and secondary links have unique keys and routes`() {
        val allItems = homePrimaryQuickActions + homeSecondaryLinks
        assertEquals(allItems.size, allItems.map { it.key }.toSet().size)
        assertEquals(allItems.size, allItems.map { it.route }.toSet().size)
        assertEquals(
            listOf(Routes.MEMBERSHIP, Routes.NOTICES, Routes.EVENTS, Routes.MEMBERS),
            homePrimaryQuickActions.map { it.route }
        )
    }

    @Test
    fun `all home metadata provides non-blank bilingual copy`() {
        val allItems = homePrimaryQuickActions + homeSecondaryLinks
        allItems.forEach { item ->
            assertTrue(item.localizedTitle(AppLanguage.BN).isNotBlank())
            assertTrue(item.localizedTitle(AppLanguage.EN).isNotBlank())
            assertTrue(item.localizedSubtitle(AppLanguage.BN).isNotBlank())
            assertTrue(item.localizedSubtitle(AppLanguage.EN).isNotBlank())
        }

        homeSnapshotMetrics.forEach { metric ->
            assertTrue(metric.localizedLabel(AppLanguage.BN).isNotBlank())
            assertTrue(metric.localizedLabel(AppLanguage.EN).isNotBlank())
        }
    }

    @Test
    fun `home snapshot metrics expose only honest dash placeholders`() {
        assertEquals(3, homeSnapshotMetrics.size)
        homeSnapshotMetrics.forEach { metric ->
            assertEquals("—", metric.placeholderValue)
        }
    }
}
