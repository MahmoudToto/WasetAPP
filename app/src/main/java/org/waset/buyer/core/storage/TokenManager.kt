package org.waset.buyer.core.storage

import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.map
import org.waset.buyer.core.settings.SettingsRepository

interface TokenProvider {
    fun currentAccessToken(): String?
}

class TokenManager(
    private val settingsRepository: SettingsRepository,
) : TokenProvider {
    val accessToken: Flow<String?> = settingsRepository.preferences.map { it.accessToken }

    override fun currentAccessToken(): String? = null

    suspend fun saveAccessToken(token: String?) {
        settingsRepository.setAccessToken(token)
    }
}
