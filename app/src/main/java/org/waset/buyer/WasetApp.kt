package org.waset.buyer

import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import org.waset.buyer.core.designsystem.theme.WasetTheme
import org.waset.buyer.core.localization.WasetLocaleProvider
import org.waset.buyer.core.navigation.WasetNavGraph

@Composable
fun WasetApp(
    viewModel: WasetAppViewModel,
) {
    val preferences by viewModel.preferences.collectAsStateWithLifecycle()

    WasetLocaleProvider(language = preferences.language) {
        WasetTheme(themeMode = preferences.themeMode) {
            WasetNavGraph(
                preferences = preferences,
                onLanguageSelected = viewModel::setLanguage,
                onThemeSelected = viewModel::setThemeMode,
            )
        }
    }
}
