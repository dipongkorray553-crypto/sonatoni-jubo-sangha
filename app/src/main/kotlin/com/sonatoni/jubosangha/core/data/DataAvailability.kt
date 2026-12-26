package com.sonatoni.jubosangha.core.data

/**
 * Explicit business-data state. There is intentionally no demo/fallback dataset.
 * A backend-unavailable state must never be rendered as real zero or stale data.
 */
sealed interface DataAvailability<out T> {
    data object Loading : DataAvailability<Nothing>
    data object BackendRequired : DataAvailability<Nothing>
    data class Available<T>(val data: T) : DataAvailability<T>
    data class Error(val message: String) : DataAvailability<Nothing>
}
