package org.waset.buyer.core.notifications

import org.waset.buyer.core.deeplink.DeepLinkRoute

class NotificationHandler(
    private val deepLinkHandler: NotificationDeepLinkHandler = NotificationDeepLinkHandler(),
) {
    fun handle(payload: NotificationPayload): DeepLinkRoute = deepLinkHandler.resolve(payload)
}
