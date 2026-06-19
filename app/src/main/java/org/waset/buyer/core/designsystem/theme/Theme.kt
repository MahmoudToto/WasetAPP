package org.waset.buyer.core.designsystem.theme

import androidx.compose.foundation.isSystemInDarkTheme
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.darkColorScheme
import androidx.compose.material3.lightColorScheme
import androidx.compose.runtime.Composable
import org.waset.buyer.core.settings.AppThemeMode

private val LightColorScheme = lightColorScheme(
    primary = WasetRose,
    onPrimary = ColorTokens.onRose,
    primaryContainer = WasetRoseContainer,
    onPrimaryContainer = ColorTokens.onRoseContainer,
    secondary = WasetNavy,
    onSecondary = ColorTokens.onDark,
    background = WasetOffWhite,
    onBackground = WasetCharcoal,
    surface = WasetCardLight,
    onSurface = WasetCharcoal,
    surfaceVariant = ColorTokens.lightSurfaceVariant,
    onSurfaceVariant = ColorTokens.lightOnSurfaceVariant,
    outline = WasetOutline,
    error = WasetError,
)

private val DarkColorScheme = darkColorScheme(
    primary = WasetRoseDark,
    onPrimary = WasetCharcoal,
    primaryContainer = ColorTokens.darkRoseContainer,
    onPrimaryContainer = ColorTokens.darkOnRoseContainer,
    secondary = ColorTokens.darkSecondary,
    onSecondary = WasetCharcoal,
    background = WasetNearBlack,
    onBackground = ColorTokens.darkOnBackground,
    surface = WasetCardDark,
    onSurface = ColorTokens.darkOnBackground,
    surfaceVariant = ColorTokens.darkSurfaceVariant,
    onSurfaceVariant = ColorTokens.darkOnSurfaceVariant,
    outline = ColorTokens.darkOutline,
    error = ColorTokens.darkError,
)

private object ColorTokens {
    val onRose = androidx.compose.ui.graphics.Color.White
    val onRoseContainer = androidx.compose.ui.graphics.Color(0xFF3A071A)
    val onDark = androidx.compose.ui.graphics.Color.White
    val lightSurfaceVariant = androidx.compose.ui.graphics.Color(0xFFF2E8ED)
    val lightOnSurfaceVariant = androidx.compose.ui.graphics.Color(0xFF6D5D64)
    val darkRoseContainer = androidx.compose.ui.graphics.Color(0xFF5B1430)
    val darkOnRoseContainer = androidx.compose.ui.graphics.Color(0xFFFFD8E6)
    val darkSecondary = androidx.compose.ui.graphics.Color(0xFFB9C7DC)
    val darkOnBackground = androidx.compose.ui.graphics.Color(0xFFEFE7EA)
    val darkSurfaceVariant = androidx.compose.ui.graphics.Color(0xFF2A2E37)
    val darkOnSurfaceVariant = androidx.compose.ui.graphics.Color(0xFFCFC5CB)
    val darkOutline = androidx.compose.ui.graphics.Color(0xFF4A4147)
    val darkError = androidx.compose.ui.graphics.Color(0xFFFFB3BB)
}

@Composable
fun WasetTheme(
    themeMode: AppThemeMode = AppThemeMode.System,
    content: @Composable () -> Unit,
) {
    val darkTheme = when (themeMode) {
        AppThemeMode.Light -> false
        AppThemeMode.Dark -> true
        AppThemeMode.System -> isSystemInDarkTheme()
    }

    MaterialTheme(
        colorScheme = if (darkTheme) DarkColorScheme else LightColorScheme,
        typography = WasetTypography,
        shapes = WasetShapes,
        content = content,
    )
}
