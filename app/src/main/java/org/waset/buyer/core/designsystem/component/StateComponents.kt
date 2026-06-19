package org.waset.buyer.core.designsystem.component

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.CloudOff
import androidx.compose.material.icons.filled.Construction
import androidx.compose.material.icons.filled.ErrorOutline
import androidx.compose.material.icons.filled.Refresh
import androidx.compose.material.icons.filled.SystemUpdate
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.style.TextAlign
import org.waset.buyer.R
import org.waset.buyer.core.designsystem.theme.WasetComponentPreview
import org.waset.buyer.core.designsystem.theme.WasetDimensions
import org.waset.buyer.core.designsystem.theme.WasetSpacing
import org.waset.buyer.core.designsystem.theme.WasetTheme

@Composable
fun WasetLoadingState(
    modifier: Modifier = Modifier,
) {
    Row(
        modifier = modifier
            .fillMaxWidth()
            .padding(WasetSpacing.xl),
        horizontalArrangement = Arrangement.Center,
        verticalAlignment = Alignment.CenterVertically,
    ) {
        CircularProgressIndicator()
    }
}

@Composable
fun WasetSkeletonLoader(
    modifier: Modifier = Modifier,
) {
    Column(
        modifier = modifier.fillMaxWidth(),
        verticalArrangement = Arrangement.spacedBy(WasetSpacing.md),
    ) {
        repeat(4) {
            Box(
                modifier = Modifier
                    .fillMaxWidth()
                    .height(WasetDimensions.productImageHeight)
                    .clip(MaterialTheme.shapes.large)
                    .background(MaterialTheme.colorScheme.surfaceVariant.copy(alpha = 0.55f)),
            )
        }
    }
}

@Composable
fun WasetFullScreenLoading() {
    Box(
        modifier = Modifier.fillMaxSize(),
        contentAlignment = Alignment.Center,
    ) {
        CircularProgressIndicator()
    }
}

@Composable
fun WasetEmptyState(
    title: String,
    message: String,
    modifier: Modifier = Modifier,
    actionText: String? = null,
    onActionClick: (() -> Unit)? = null,
) {
    WasetStateMessage(
        modifier = modifier,
        icon = Icons.Default.Refresh,
        title = title,
        message = message,
        actionText = actionText,
        onActionClick = onActionClick,
    )
}

@Composable
fun WasetErrorState(
    message: String,
    modifier: Modifier = Modifier,
    onRetry: (() -> Unit)? = null,
) {
    WasetStateMessage(
        modifier = modifier,
        icon = Icons.Default.ErrorOutline,
        title = stringResource(R.string.error_title),
        message = message,
        actionText = onRetry?.let { stringResource(R.string.retry) },
        onActionClick = onRetry,
    )
}

@Composable
fun WasetNoInternetState(
    modifier: Modifier = Modifier,
    onRetry: () -> Unit,
) {
    WasetStateMessage(
        modifier = modifier,
        icon = Icons.Default.CloudOff,
        title = stringResource(R.string.no_internet_title),
        message = stringResource(R.string.no_internet_message),
        actionText = stringResource(R.string.retry),
        onActionClick = onRetry,
    )
}

@Composable
fun WasetMaintenanceState(
    modifier: Modifier = Modifier,
) {
    WasetStateMessage(
        modifier = modifier,
        icon = Icons.Default.Construction,
        title = stringResource(R.string.maintenance_title),
        message = stringResource(R.string.maintenance_message),
    )
}

@Composable
fun WasetForceUpdateState(
    modifier: Modifier = Modifier,
) {
    WasetStateMessage(
        modifier = modifier,
        icon = Icons.Default.SystemUpdate,
        title = stringResource(R.string.force_update_title),
        message = stringResource(R.string.force_update_message),
    )
}

@Composable
fun WasetRetryButton(
    text: String = stringResource(R.string.retry),
    onClick: () -> Unit,
    modifier: Modifier = Modifier,
) {
    WasetOutlinedButton(text = text, onClick = onClick, modifier = modifier)
}

@Composable
private fun WasetStateMessage(
    icon: ImageVector,
    title: String,
    message: String,
    modifier: Modifier = Modifier,
    actionText: String? = null,
    onActionClick: (() -> Unit)? = null,
) {
    Column(
        modifier = modifier
            .fillMaxWidth()
            .padding(WasetSpacing.xxl),
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.spacedBy(WasetSpacing.md),
    ) {
        Surface(
            shape = MaterialTheme.shapes.extraLarge,
            color = MaterialTheme.colorScheme.primaryContainer,
        ) {
            Icon(
                imageVector = icon,
                contentDescription = null,
                modifier = Modifier
                    .padding(WasetSpacing.lg)
                    .size(WasetDimensions.iconLg),
                tint = MaterialTheme.colorScheme.primary,
            )
        }
        Text(text = title, style = MaterialTheme.typography.titleLarge, textAlign = TextAlign.Center)
        Text(
            text = message,
            style = MaterialTheme.typography.bodyMedium,
            color = MaterialTheme.colorScheme.onSurfaceVariant,
            textAlign = TextAlign.Center,
        )
        if (actionText != null && onActionClick != null) {
            WasetPrimaryButton(text = actionText, onClick = onActionClick)
        }
    }
}

@WasetComponentPreview
@Composable
private fun WasetStatePreview() {
    WasetTheme {
        WasetEmptyState(
            title = "Nothing here yet",
            message = "This preview uses static content.",
            actionText = "Retry",
            onActionClick = {},
        )
    }
}
