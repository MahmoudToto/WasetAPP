package org.waset.buyer.feature.profile

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ReceiptLong
import androidx.compose.material.icons.filled.DarkMode
import androidx.compose.material.icons.filled.Favorite
import androidx.compose.material.icons.filled.Language
import androidx.compose.material.icons.filled.LightMode
import androidx.compose.material.icons.filled.LocationOn
import androidx.compose.material.icons.filled.SupportAgent
import androidx.compose.material.icons.filled.SystemUpdateAlt
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.stringResource
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import org.waset.buyer.R
import org.waset.buyer.core.designsystem.component.WasetLogoutButton
import org.waset.buyer.core.designsystem.component.WasetProfileHeader
import org.waset.buyer.core.designsystem.component.WasetProfileShortcutCard
import org.waset.buyer.core.designsystem.component.WasetScreenContainer
import org.waset.buyer.core.designsystem.component.WasetSettingsOptionRow
import org.waset.buyer.core.designsystem.component.WasetSettingsSection
import org.waset.buyer.core.designsystem.component.WasetTopAppBar
import org.waset.buyer.core.designsystem.theme.WasetSpacing
import org.waset.buyer.core.settings.AppLanguage
import org.waset.buyer.core.settings.AppThemeMode
import org.waset.buyer.core.settings.UserPreferences

@Composable
fun ProfileSettingsScreen(
    viewModel: ProfileSettingsViewModel,
    preferences: UserPreferences,
    onLanguageSelected: (AppLanguage) -> Unit,
    onThemeSelected: (AppThemeMode) -> Unit,
) {
    val uiState by viewModel.uiState.collectAsStateWithLifecycle()

    Column {
        WasetTopAppBar(title = stringResource(R.string.profile))
        WasetScreenContainer(
            modifier = Modifier.weight(1f),
            contentPadding = PaddingValues(horizontal = WasetSpacing.screen),
        ) {
            LazyColumn(
                verticalArrangement = Arrangement.spacedBy(WasetSpacing.xl),
                contentPadding = PaddingValues(bottom = WasetSpacing.xxl),
            ) {
                item { WasetProfileHeader(profile = uiState.profile) }
                item {
                    Row(horizontalArrangement = Arrangement.spacedBy(WasetSpacing.sm)) {
                        WasetProfileShortcutCard(
                            title = stringResource(R.string.orders_shortcut),
                            icon = Icons.AutoMirrored.Filled.ReceiptLong,
                            onClick = {},
                            modifier = Modifier.weight(1f),
                        )
                        WasetProfileShortcutCard(
                            title = stringResource(R.string.addresses),
                            icon = Icons.Default.LocationOn,
                            onClick = {},
                            modifier = Modifier.weight(1f),
                        )
                    }
                }
                item {
                    Row(horizontalArrangement = Arrangement.spacedBy(WasetSpacing.sm)) {
                        WasetProfileShortcutCard(
                            title = stringResource(R.string.wishlist),
                            icon = Icons.Default.Favorite,
                            onClick = {},
                            modifier = Modifier.weight(1f),
                        )
                        WasetProfileShortcutCard(
                            title = stringResource(R.string.support),
                            icon = Icons.Default.SupportAgent,
                            onClick = {},
                            modifier = Modifier.weight(1f),
                        )
                    }
                }
                item {
                    WasetSettingsSection(title = stringResource(R.string.language)) {
                        WasetSettingsOptionRow(
                            title = stringResource(R.string.arabic),
                            subtitle = null,
                            selected = preferences.language == AppLanguage.Arabic,
                            onClick = { onLanguageSelected(AppLanguage.Arabic) },
                            leadingIcon = Icons.Default.Language,
                        )
                        WasetSettingsOptionRow(
                            title = stringResource(R.string.english),
                            subtitle = null,
                            selected = preferences.language == AppLanguage.English,
                            onClick = { onLanguageSelected(AppLanguage.English) },
                            leadingIcon = Icons.Default.Language,
                        )
                        WasetSettingsOptionRow(
                            title = stringResource(R.string.system),
                            subtitle = null,
                            selected = preferences.language == AppLanguage.System,
                            onClick = { onLanguageSelected(AppLanguage.System) },
                            leadingIcon = Icons.Default.SystemUpdateAlt,
                        )
                    }
                }
                item {
                    WasetSettingsSection(title = stringResource(R.string.appearance)) {
                        WasetSettingsOptionRow(
                            title = stringResource(R.string.light),
                            subtitle = null,
                            selected = preferences.themeMode == AppThemeMode.Light,
                            onClick = { onThemeSelected(AppThemeMode.Light) },
                            leadingIcon = Icons.Default.LightMode,
                        )
                        WasetSettingsOptionRow(
                            title = stringResource(R.string.dark),
                            subtitle = null,
                            selected = preferences.themeMode == AppThemeMode.Dark,
                            onClick = { onThemeSelected(AppThemeMode.Dark) },
                            leadingIcon = Icons.Default.DarkMode,
                        )
                        WasetSettingsOptionRow(
                            title = stringResource(R.string.system),
                            subtitle = null,
                            selected = preferences.themeMode == AppThemeMode.System,
                            onClick = { onThemeSelected(AppThemeMode.System) },
                            leadingIcon = Icons.Default.SystemUpdateAlt,
                        )
                    }
                }
                item { WasetLogoutButton(onClick = viewModel::logout) }
            }
        }
    }
}
