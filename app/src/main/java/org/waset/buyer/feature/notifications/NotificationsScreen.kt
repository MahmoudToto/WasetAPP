package org.waset.buyer.feature.notifications

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.DoneAll
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.stringResource
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import org.waset.buyer.R
import org.waset.buyer.core.designsystem.component.WasetEmptyState
import org.waset.buyer.core.designsystem.component.WasetNotificationCard
import org.waset.buyer.core.designsystem.component.WasetPullToRefreshBox
import org.waset.buyer.core.designsystem.component.WasetScreenContainer
import org.waset.buyer.core.designsystem.component.WasetTopAppBar
import org.waset.buyer.core.designsystem.theme.WasetSpacing

@Composable
fun NotificationsScreen(
    viewModel: NotificationsViewModel,
    onBackClick: () -> Unit,
) {
    val uiState by viewModel.uiState.collectAsStateWithLifecycle()

    Column {
        WasetTopAppBar(
            title = stringResource(R.string.notifications),
            onNavigationClick = onBackClick,
            actions = {
                IconButton(onClick = viewModel::markAllRead) {
                    Icon(Icons.Default.DoneAll, contentDescription = stringResource(R.string.mark_all_read))
                }
            },
        )
        WasetScreenContainer(
            modifier = Modifier.weight(1f),
            contentPadding = PaddingValues(horizontal = WasetSpacing.screen),
        ) {
            WasetPullToRefreshBox(
                isRefreshing = uiState.isRefreshing,
                onRefresh = viewModel::refresh,
            ) {
                if (uiState.notifications.isEmpty()) {
                    WasetEmptyState(
                        title = stringResource(R.string.empty_notifications_title),
                        message = stringResource(R.string.empty_notifications_message),
                    )
                } else {
                    LazyColumn(
                        verticalArrangement = Arrangement.spacedBy(WasetSpacing.md),
                        contentPadding = PaddingValues(bottom = WasetSpacing.xxl),
                    ) {
                        items(uiState.notifications) { notification ->
                            WasetNotificationCard(
                                notification = notification,
                                onClick = { viewModel.markRead(notification.id) },
                            )
                        }
                    }
                }
            }
        }
    }
}
