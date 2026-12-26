package com.sonatoni.jubosangha.feature.home

import org.junit.Assert.assertEquals
import org.junit.Assert.assertFalse
import org.junit.Assert.assertTrue
import org.junit.Test

class HomeViewModelTest {

    @Test
    fun `initial state is Bengali and light theme`() {
        val vm = HomeViewModel()
        val state = vm.uiState.value
        assertEquals(AppLanguage.BN, state.language)
        assertFalse(state.darkTheme)
        assertEquals("সোনাতনী যুব সংঘ", state.organizationNameBn)
        assertEquals("Sonatoni Youth Association", state.organizationNameEn)
    }

    @Test
    fun `toggleLanguage switches between Bengali and English`() {
        val vm = HomeViewModel()
        vm.toggleLanguage()
        assertEquals(AppLanguage.EN, vm.uiState.value.language)
        vm.toggleLanguage()
        assertEquals(AppLanguage.BN, vm.uiState.value.language)
    }

    @Test
    fun `toggleTheme switches dark mode`() {
        val vm = HomeViewModel()
        vm.toggleTheme()
        assertTrue(vm.uiState.value.darkTheme)
        vm.toggleTheme()
        assertFalse(vm.uiState.value.darkTheme)
    }

    @Test
    fun `dashboard state contains no demo or hardcoded business metrics`() {
        val state = HomeViewModel().uiState.value
        val fields = state::class.java.declaredFields.map { it.name }.toSet()
        assertFalse(fields.contains("totalMembers"))
        assertFalse(fields.contains("activeMembers"))
        assertFalse(fields.contains("pendingApplications"))
        assertFalse(fields.contains("totalDonations"))
        assertFalse(fields.contains("monthlyIncome"))
        assertFalse(fields.contains("monthlyExpense"))
    }
}
