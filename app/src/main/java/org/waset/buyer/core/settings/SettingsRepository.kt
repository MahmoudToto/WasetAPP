package org.waset.buyer.core.settings

import android.content.Context
import androidx.datastore.core.DataStore
import androidx.datastore.preferences.core.Preferences
import androidx.datastore.preferences.core.edit
import androidx.datastore.preferences.core.stringPreferencesKey
import androidx.datastore.preferences.preferencesDataStore
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.map

private val Context.wasetPreferencesDataStore: DataStore<Preferences> by preferencesDataStore(
    name = "waset_user_preferences",
)

class SettingsRepository(
    private val dataStore: DataStore<Preferences>,
) {
    val preferences: Flow<UserPreferences> = dataStore.data.map { preferences ->
        UserPreferences(
            language = preferences[Keys.language]?.let(AppLanguage::valueOf) ?: AppLanguage.Arabic,
            themeMode = preferences[Keys.themeMode]?.let(AppThemeMode::valueOf) ?: AppThemeMode.System,
            accessToken = preferences[Keys.accessToken],
            guestToken = preferences[Keys.guestToken],
        )
    }

    suspend fun setLanguage(language: AppLanguage) {
        dataStore.edit { preferences ->
            preferences[Keys.language] = language.name
        }
    }

    suspend fun setThemeMode(themeMode: AppThemeMode) {
        dataStore.edit { preferences ->
            preferences[Keys.themeMode] = themeMode.name
        }
    }

    suspend fun setAccessToken(token: String?) {
        dataStore.edit { preferences ->
            if (token == null) {
                preferences.remove(Keys.accessToken)
            } else {
                preferences[Keys.accessToken] = token
            }
        }
    }

    suspend fun setGuestToken(token: String?) {
        dataStore.edit { preferences ->
            if (token == null) {
                preferences.remove(Keys.guestToken)
            } else {
                preferences[Keys.guestToken] = token
            }
        }
    }

    private object Keys {
        val language = stringPreferencesKey("language")
        val themeMode = stringPreferencesKey("theme_mode")
        val accessToken = stringPreferencesKey("access_token")
        val guestToken = stringPreferencesKey("guest_token")
    }

    companion object {
        fun create(context: Context): SettingsRepository =
            SettingsRepository(context.applicationContext.wasetPreferencesDataStore)
    }
}
