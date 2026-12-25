package com.sonatoni.core.common

/**
 * Shared configuration placeholders.
 * NO secrets/keys are stored here. Real values must be injected via secure build config
 * or environment-specific configuration when backend credentials are provided.
 */
object AppConfig {
    const val MEMBER_APP_ID = "com.sonatoni.member"
    const val ADMIN_APP_ID = "com.sonatoni.admin"
    const val SUPABASE_URL_PLACEHOLDER = "https://YOUR_PROJECT.supabase.co"
    const val SUPABASE_ANON_KEY_PLACEHOLDER = "REPLACE_WITH_ANON_KEY_ONLY" // never service-role
    const val FCM_ENABLED_PLACEHOLDER = false
}
