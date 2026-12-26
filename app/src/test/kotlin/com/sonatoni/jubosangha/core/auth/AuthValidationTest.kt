package com.sonatoni.jubosangha.core.auth

import com.sonatoni.jubosangha.core.navigation.Routes
import kotlinx.coroutines.test.runTest
import org.junit.Assert.assertEquals
import org.junit.Assert.assertTrue
import org.junit.Test

class AuthValidationTest {
    @Test
    fun backendOnlyAuthContractNeverPretendsToAuthenticate() = runTest {
        val login = BackendNotConfiguredAuthentication.login("member@example.com", "12345678")
        val register = BackendNotConfiguredAuthentication.register("Member", "member@example.com", "12345678")

        assertTrue(login is AuthResult.BackendRequired)
        assertTrue(register is AuthResult.BackendRequired)
        BackendNotConfiguredAuthentication.logout()
    }

    @Test
    fun authAndProtectedRouteConstantsAreExplicit() {
        assertEquals("member_login", Routes.MEMBER_LOGIN)
        assertEquals("member_register", Routes.MEMBER_REGISTER)
        assertEquals("admin_login", Routes.ADMIN_LOGIN)
        assertEquals("admin", Routes.ADMIN)
        assertEquals("application_approval", Routes.APPLICATION_APPROVAL)
    }
}
