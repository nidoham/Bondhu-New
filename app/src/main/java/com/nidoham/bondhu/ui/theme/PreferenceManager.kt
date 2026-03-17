package com.nidoham.bondhu.ui.theme

import android.content.Context
import android.content.SharedPreferences
import androidx.core.content.edit
import com.nidoham.bondhu.ThemeMode

/**
 * App preferences manager
 * Last updated: 2026-03-17
 */
class PreferenceManager(context: Context) {

    private val prefs: SharedPreferences = context.getSharedPreferences(
        PREFS_NAME,
        Context.MODE_PRIVATE
    )

    var themeMode: ThemeMode
        get() = ThemeMode.valueOf(
            prefs.getString(KEY_THEME, ThemeMode.SYSTEM.name) ?: ThemeMode.SYSTEM.name
        )
        set(value) = prefs.edit { putString(KEY_THEME, value.name) }

    var appLocale: String
        get() = prefs.getString(KEY_LOCALE, "") ?: ""
        set(value) = prefs.edit { putString(KEY_LOCALE, value) }

    var isFirstLaunch: Boolean
        get() = prefs.getBoolean(KEY_FIRST_LAUNCH, true)
        set(value) = prefs.edit { putBoolean(KEY_FIRST_LAUNCH, value) }

    companion object {
        private const val PREFS_NAME = "bondhu_prefs"
        private const val KEY_THEME = "theme_mode"
        private const val KEY_LOCALE = "app_locale"
        private const val KEY_FIRST_LAUNCH = "first_launch"
    }
}