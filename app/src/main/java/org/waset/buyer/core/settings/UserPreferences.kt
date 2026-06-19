package org.waset.buyer.core.settings

data class UserPreferences(
    val language: AppLanguage = AppLanguage.Arabic,
    val themeMode: AppThemeMode = AppThemeMode.System,
    val accessToken: String? = null,
    val guestToken: String? = null,
)
