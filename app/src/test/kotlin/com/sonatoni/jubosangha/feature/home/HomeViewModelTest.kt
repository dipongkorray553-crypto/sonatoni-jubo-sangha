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
        assertEquals("Sonatoni Jubo Sangha", state.organizationNameEn)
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
    fun `default modules contain expected core areas`() {
        val modules = defaultModules()
        val ids = modules.map { it.id }
        assertTrue(ids.contains("members"))
        assertTrue(ids.contains("notices"))
        assertTrue(ids.contains("events"))
        assertTrue(ids.contains("finance"))
        assertTrue(ids.contains("meetings"))
        assertTrue(ids.contains("gallery"))
        assertEquals(6, modules.size)
    }
}
