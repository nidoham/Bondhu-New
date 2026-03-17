package com.nidoham.bondhu

import android.content.Context
import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.appcompat.app.AppCompatDelegate
import androidx.core.os.LocaleListCompat
import com.nidoham.bondhu.ui.theme.PreferenceManager

/**
 * Base activity with global settings control
 * Handles: Theme (Day/Night), Language, System UI
 * Last updated: 2026-03-17
 */
abstract class BaseActivity : ComponentActivity() {

    protected lateinit var prefs: PreferenceManager

    override fun attachBaseContext(newBase: Context) {
        prefs = PreferenceManager(newBase)
        val context = updateLocale(newBase)
        super.attachBaseContext(context)
    }

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        applyTheme()
    }

    /**
     * Apply saved theme preference
     */
    private fun applyTheme() {
        val mode = when (prefs.themeMode) {
            ThemeMode.LIGHT -> AppCompatDelegate.MODE_NIGHT_NO
            ThemeMode.DARK -> AppCompatDelegate.MODE_NIGHT_YES
            ThemeMode.SYSTEM -> AppCompatDelegate.MODE_NIGHT_FOLLOW_SYSTEM
        }
        AppCompatDelegate.setDefaultNightMode(mode)
    }

    /**
     * Update context with saved language
     */
    private fun updateLocale(context: Context): Context {
        val locale = prefs.appLocale
        return if (locale.isNotEmpty()) {
            val localeList = LocaleListCompat.forLanguageTags(locale)
            AppCompatDelegate.setApplicationLocales(localeList)
            context
        } else {
            context
        }
    }

    /**
     * Change theme at runtime
     */
    fun setThemeMode(mode: ThemeMode) {
        prefs.themeMode = mode
        AppCompatDelegate.setDefaultNightMode(
            when (mode) {
                ThemeMode.LIGHT -> AppCompatDelegate.MODE_NIGHT_NO
                ThemeMode.DARK -> AppCompatDelegate.MODE_NIGHT_YES
                ThemeMode.SYSTEM -> AppCompatDelegate.MODE_NIGHT_FOLLOW_SYSTEM
            }
        )
    }

    /**
     * Change language at runtime
     */
    fun setLanguage(languageCode: String) {
        prefs.appLocale = languageCode
        val localeList = LocaleListCompat.forLanguageTags(languageCode)
        AppCompatDelegate.setApplicationLocales(localeList)
        recreate()
    }
}

/**
 * Theme mode options
 */
enum class ThemeMode {
    LIGHT, DARK, SYSTEM
}