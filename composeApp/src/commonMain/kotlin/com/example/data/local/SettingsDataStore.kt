package com.example.data.local

import android.content.Context
import androidx.datastore.core.DataStore
import androidx.datastore.preferences.core.Preferences
import androidx.datastore.preferences.core.booleanPreferencesKey
import androidx.datastore.preferences.core.edit
import androidx.datastore.preferences.core.emptyPreferences
import androidx.datastore.preferences.core.stringPreferencesKey
import androidx.datastore.preferences.preferencesDataStore
import com.example.domain.model.ReadingFontSize
import com.example.domain.model.UserSettings
import com.example.ui.theme.ThemePreference
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.catch
import kotlinx.coroutines.flow.map
import java.io.IOException

val Context.academySettingsDataStore: DataStore<Preferences> by preferencesDataStore(
    name = "academy_settings",
)

class SettingsDataStore(
    private val dataStore: DataStore<Preferences>,
) {
    constructor(context: Context) : this(context.applicationContext.academySettingsDataStore)

    private object Keys {
        val THEME_PREFERENCE = stringPreferencesKey("theme_preference")
        val READING_FONT_SIZE = stringPreferencesKey("reading_font_size")
        val OFFLINE_FIRST_MODE = booleanPreferencesKey("offline_first_mode")
        val SHOW_LINE_NUMBERS = booleanPreferencesKey("show_line_numbers_in_code")
        val AUTO_EXPAND_CODE = booleanPreferencesKey("auto_expand_code_sections")
        val INSTANT_QUIZ_FEEDBACK = booleanPreferencesKey("instant_quiz_feedback")
    }

    val settingsFlow: Flow<UserSettings> = dataStore.data
        .catch { error ->
            if (error is IOException) {
                emit(emptyPreferences())
            } else {
                throw error
            }
        }
        .map { prefs ->
            UserSettings(
                themePreference = parseEnum(
                    raw = prefs[Keys.THEME_PREFERENCE],
                    fallback = ThemePreference.DARK,
                ),
                readingFontSize = parseEnum(
                    raw = prefs[Keys.READING_FONT_SIZE],
                    fallback = ReadingFontSize.MEDIUM,
                ),
                offlineFirstMode = prefs[Keys.OFFLINE_FIRST_MODE] ?: true,
                showLineNumbersInCode = prefs[Keys.SHOW_LINE_NUMBERS] ?: true,
                autoExpandCodeSections = prefs[Keys.AUTO_EXPAND_CODE] ?: true,
                instantQuizFeedback = prefs[Keys.INSTANT_QUIZ_FEEDBACK] ?: true,
            )
        }

    suspend fun updateSettings(transform: (UserSettings) -> UserSettings) {
        dataStore.edit { prefs ->
            val current = UserSettings(
                themePreference = parseEnum(
                    raw = prefs[Keys.THEME_PREFERENCE],
                    fallback = ThemePreference.DARK,
                ),
                readingFontSize = parseEnum(
                    raw = prefs[Keys.READING_FONT_SIZE],
                    fallback = ReadingFontSize.MEDIUM,
                ),
                offlineFirstMode = prefs[Keys.OFFLINE_FIRST_MODE] ?: true,
                showLineNumbersInCode = prefs[Keys.SHOW_LINE_NUMBERS] ?: true,
                autoExpandCodeSections = prefs[Keys.AUTO_EXPAND_CODE] ?: true,
                instantQuizFeedback = prefs[Keys.INSTANT_QUIZ_FEEDBACK] ?: true,
            )
            val updated = transform(current)
            prefs[Keys.THEME_PREFERENCE] = updated.themePreference.name
            prefs[Keys.READING_FONT_SIZE] = updated.readingFontSize.name
            prefs[Keys.OFFLINE_FIRST_MODE] = updated.offlineFirstMode
            prefs[Keys.SHOW_LINE_NUMBERS] = updated.showLineNumbersInCode
            prefs[Keys.AUTO_EXPAND_CODE] = updated.autoExpandCodeSections
            prefs[Keys.INSTANT_QUIZ_FEEDBACK] = updated.instantQuizFeedback
        }
    }

    suspend fun saveSettings(settings: UserSettings) {
        updateSettings { settings }
    }

    suspend fun setThemePreference(preference: ThemePreference) {
        dataStore.edit { prefs ->
            prefs[Keys.THEME_PREFERENCE] = preference.name
        }
    }

    private inline fun <reified T : Enum<T>> parseEnum(raw: String?, fallback: T): T {
        if (raw.isNullOrBlank()) return fallback
        return runCatching { enumValueOf<T>(raw) }.getOrDefault(fallback)
    }
}
