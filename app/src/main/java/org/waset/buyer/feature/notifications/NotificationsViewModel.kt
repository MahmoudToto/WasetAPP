package org.waset.buyer.feature.notifications

import androidx.lifecycle.ViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import org.waset.buyer.core.sampledata.WasetSampleData
import org.waset.buyer.domain.model.NotificationItem

data class NotificationsUiState(
    val notifications: List<NotificationItem> = WasetSampleData.notifications,
    val isRefreshing: Boolean = false,
)

class NotificationsViewModel : ViewModel() {
    private val state = MutableStateFlow(NotificationsUiState())
    val uiState: StateFlow<NotificationsUiState> = state.asStateFlow()

    fun refresh() {
        // TODO: GET /api/v1/buyer/notifications and refresh unread count when app foregrounds.
        state.value = state.value.copy(isRefreshing = false)
    }

    fun markRead(id: Long) {
        state.value = state.value.copy(
            notifications = state.value.notifications.map { item ->
                if (item.id == id) item.copy(isUnread = false) else item
            },
        )
        // TODO: PATCH /api/v1/buyer/notifications/{id}/read.
    }

    fun markAllRead() {
        state.value = state.value.copy(notifications = state.value.notifications.map { it.copy(isUnread = false) })
        // TODO: PATCH /api/v1/buyer/notifications/read-all.
    }
}
