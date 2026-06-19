package org.waset.buyer.core.localization

import android.content.Context
import android.content.res.Configuration
import android.os.LocaleList
import android.text.TextUtils
import androidx.compose.runtime.Composable
import androidx.compose.runtime.CompositionLocalProvider
import androidx.compose.runtime.remember
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.platform.LocalLayoutDirection
import androidx.compose.ui.unit.LayoutDirection
import java.util.Locale
import org.waset.buyer.core.settings.AppLanguage

object LocaleManager {
    fun localizedContext(context: Context, language: AppLanguage): Context {
        if (language == AppLanguage.System) return context

        val locale = when (language) {
            AppLanguage.Arabic -> Locale.forLanguageTag("ar")
            AppLanguage.English -> Locale.forLanguageTag("en")
            AppLanguage.System -> Locale.getDefault()
        }
        val config = Configuration(context.resources.configuration)
        config.setLocales(LocaleList(locale))
        return context.createConfigurationContext(config)
    }

    fun layoutDirection(language: AppLanguage): LayoutDirection {
        val locale = when (language) {
            AppLanguage.Arabic -> Locale.forLanguageTag("ar")
            AppLanguage.English -> Locale.forLanguageTag("en")
            AppLanguage.System -> Locale.getDefault()
        }
        return if (TextUtils.getLayoutDirectionFromLocale(locale) == android.view.View.LAYOUT_DIRECTION_RTL) {
            LayoutDirection.Rtl
        } else {
            LayoutDirection.Ltr
        }
    }
}

@Composable
fun WasetLocaleProvider(
    language: AppLanguage,
    content: @Composable () -> Unit,
) {
    val context = LocalContext.current
    val localizedContext = remember(context, language) {
        LocaleManager.localizedContext(context, language)
    }
    CompositionLocalProvider(
        LocalContext provides localizedContext,
        LocalLayoutDirection provides LocaleManager.layoutDirection(language),
        content = content,
    )
}
