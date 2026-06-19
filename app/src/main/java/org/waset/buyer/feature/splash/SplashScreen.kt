package org.waset.buyer.feature.splash

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.stringResource
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import kotlinx.coroutines.delay
import org.waset.buyer.R
import org.waset.buyer.core.designsystem.component.WasetErrorState
import org.waset.buyer.core.designsystem.component.WasetForceUpdateState
import org.waset.buyer.core.designsystem.component.WasetMaintenanceState
import org.waset.buyer.core.designsystem.theme.WasetSpacing

@Composable
fun SplashScreen(
    viewModel: SplashViewModel,
    onFinished: () -> Unit,
) {
    val uiState by viewModel.uiState.collectAsStateWithLifecycle()

    LaunchedEffect(Unit) {
        viewModel.prepareStartup()
    }

    LaunchedEffect(uiState.canContinue) {
        if (uiState.canContinue) {
            delay(250)
            onFinished()
        }
    }

    when {
        uiState.errorMessage != null -> {
            Box(modifier = Modifier.fillMaxSize(), contentAlignment = Alignment.Center) {
                WasetErrorState(
                    message = uiState.errorMessage.orEmpty(),
                    onRetry = viewModel::retry,
                )
            }
        }
        uiState.isMaintenanceMode -> {
            Box(modifier = Modifier.fillMaxSize(), contentAlignment = Alignment.Center) {
                WasetMaintenanceState()
            }
        }
        uiState.isForceUpdate -> {
            Box(modifier = Modifier.fillMaxSize(), contentAlignment = Alignment.Center) {
                WasetForceUpdateState()
            }
        }
        else -> {
            Column(
                modifier = Modifier
                    .fillMaxSize()
                    .padding(WasetSpacing.xxl),
                horizontalAlignment = Alignment.CenterHorizontally,
                verticalArrangement = Arrangement.Center,
            ) {
                Text(
                    text = stringResource(R.string.splash_title),
                    style = MaterialTheme.typography.displaySmall,
                    color = MaterialTheme.colorScheme.primary,
                )
                Text(
                    text = stringResource(R.string.splash_subtitle),
                    style = MaterialTheme.typography.bodyLarge,
                    color = MaterialTheme.colorScheme.onSurfaceVariant,
                )
                if (uiState.isLoading) {
                    CircularProgressIndicator(modifier = Modifier.padding(top = WasetSpacing.xl))
                }
            }
        }
    }
}
