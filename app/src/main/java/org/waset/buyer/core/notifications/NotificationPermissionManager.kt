package org.waset.buyer.core.notifications

import android.Manifest
import android.os.Build

class NotificationPermissionManager {
    val permission: String?
        get() = if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.TIRAMISU) {
            Manifest.permission.POST_NOTIFICATIONS
        } else {
            null
        }
}
