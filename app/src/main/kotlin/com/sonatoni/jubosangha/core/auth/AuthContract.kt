package com.sonatoni.jubosangha.core.auth

/**
 * Backend-free authentication boundary.
 *
 * No implementation in this app accepts credentials or grants a role. Real authentication
 * and server-validated authorization must be supplied by a future backend provider.
 */
sealed interface AuthResult {
    data class Error(val message: String) : AuthResult
    data object BackendRequired : AuthResult
}

interface AuthenticationService {
    suspend fun login(emailOrPhone: String, password: String): AuthResult
    suspend fun register(name: String, emailOrPhone: String, password: String): AuthResult
    suspend fun logout()
}

object BackendNotConfiguredAuthentication : AuthenticationService {
    override suspend fun login(emailOrPhone: String, password: String) = AuthResult.BackendRequired
    override suspend fun register(name: String, emailOrPhone: String, password: String) = AuthResult.BackendRequired
    override suspend fun logout() = Unit
}
