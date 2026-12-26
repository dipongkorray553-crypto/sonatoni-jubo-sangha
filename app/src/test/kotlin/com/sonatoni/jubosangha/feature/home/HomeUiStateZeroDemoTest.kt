package com.sonatoni.jubosangha.feature.home

import org.junit.Assert.assertFalse
import org.junit.Assert.assertTrue
import org.junit.Test

class HomeUiStateZeroDemoTest {
    @Test
    fun presentationStateDoesNotExposeDashboardBusinessValues() {
        val state = HomeViewModel().uiState.value
        val names = state::class.java.declaredFields.map { it.name }.toSet()

        assertFalse(names.contains("totalMembers"))
        assertFalse(names.contains("activeMembers"))
        assertFalse(names.contains("pendingApplications"))
        assertFalse(names.contains("totalDonations"))
        assertFalse(names.contains("monthlyIncome"))
        assertFalse(names.contains("monthlyExpense"))
        assertTrue(names.contains("organizationNameBn") || names.contains("language"))
    }
}
