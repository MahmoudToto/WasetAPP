package org.waset.buyer.core.notifications

class FcmTokenManager {
    suspend fun syncToken(token: String) {
        // TODO: POST /api/v1/buyer/device-tokens once Firebase Messaging is added.
        check(token.isNotBlank())
    }
}
