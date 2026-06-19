package org.waset.buyer.core.storage

import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.firstOrNull
import kotlinx.coroutines.flow.map
import org.waset.buyer.core.settings.SettingsRepository
import org.waset.buyer.data.dto.GuestCartResponseDto
import org.waset.buyer.data.dto.GuestWishlistDto

class GuestTokenManager(
    private val settingsRepository: SettingsRepository,
) {
    val guestToken: Flow<String?> = settingsRepository.preferences.map { it.guestToken }

    suspend fun saveGuestToken(token: String?) {
        settingsRepository.setGuestToken(token)
    }

    suspend fun currentGuestToken(): String? = guestToken.firstOrNull()

    suspend fun saveFromGuestCart(response: GuestCartResponseDto) {
        (response.guestToken ?: response.data?.guestToken)?.let { settingsRepository.setGuestToken(it) }
    }

    suspend fun saveFromGuestWishlist(response: GuestWishlistDto) {
        response.guestToken?.let { settingsRepository.setGuestToken(it) }
    }
}
