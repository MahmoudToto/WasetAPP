package org.waset.buyer.feature.categories

import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.ui.res.stringResource
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import org.waset.buyer.R
import org.waset.buyer.core.designsystem.component.WasetEmptyState
import org.waset.buyer.core.designsystem.component.WasetScreenContainer
import org.waset.buyer.core.designsystem.component.WasetTopAppBar

@Composable
fun CategoriesScreen(
    viewModel: CategoriesViewModel,
) {
    val uiState by viewModel.uiState.collectAsStateWithLifecycle()
    androidx.compose.foundation.layout.Column {
        WasetTopAppBar(title = stringResource(R.string.categories))
        WasetScreenContainer {
            WasetEmptyState(
                title = stringResource(R.string.categories_placeholder_title),
                message = stringResource(R.string.splash_subtitle),
            )
        }
    }
}
