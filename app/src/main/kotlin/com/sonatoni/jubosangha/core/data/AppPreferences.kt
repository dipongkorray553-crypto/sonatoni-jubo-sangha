package com.sonatoni.jubosangha.core.data

import android.content.Context
import com.sonatoni.jubosangha.feature.home.AppLanguage

/**
 * Lightweight local preference contract for member UI settings.
 * Keeps ViewModel unit-testable on the JVM without Android mocking or extra dependencies.
 */
interface AppPreferencesStore {
    fun loadLanguage(): AppLanguage
    fun saveLanguage(language: AppLanguage)
    fun loadDarkTheme(): Boolean
    fun saveDarkTheme(darkTheme: Boolean)
}

/**
 * Default in-memory implementation for JVM unit tests and Compose previews.
 */
class InMemoryAppPreferencesStore(
    initialLanguage: AppLanguage = AppLanguage.BN,
    initialDarkTheme: Boolean = false
) : AppPreferencesStore {
    private var language: AppLanguage = initialLanguage
    private var darkTheme: Boolean = initialDarkTheme

    override fun loadLanguage(): AppLanguage = language

    override fun saveLanguage(language: AppLanguage) {
        this.language = language
    }

    override fun loadDarkTheme(): Boolean = darkTheme

    override fun saveDarkTheme(darkTheme: Boolean) {
        this.darkTheme = darkTheme
    }
}

/**
 * Android SharedPreferences-backed store for language and theme settings.
 * Uses MODE_PRIVATE and aligns with android:allowBackup="false".
 */
class SharedPreferencesAppPreferencesStore(
    context: Context
) : AppPreferencesStore {
    private val prefs = context.applicationContext.getSharedPreferences(
        PREFS_NAME,
        Context.MODE_PRIVATE
    )

    override fun loadLanguage(): AppLanguage {
        val code = prefs.getString(KEY_LANGUAGE, AppLanguage.BN.code)
        return AppLanguage.entries.firstOrNull { it.code == code } ?: AppLanguage.BN
    }

    override fun saveLanguage(language: AppLanguage) {
        prefs.edit().putString(KEY_LANGUAGE, language.code).apply()
    }

    override fun loadDarkTheme(): Boolean = prefs.getBoolean(KEY_DARK_THEME, false)

    override fun saveDarkTheme(darkTheme: Boolean) {
        prefs.edit().putBoolean(KEY_DARK_THEME, darkTheme).apply()
    }

    private companion object {
        const val PREFS_NAME = "sonatoni_member_prefs"
        const val KEY_LANGUAGE = "language_code"
        const val KEY_DARK_THEME = "dark_theme"
    }
}
