package org.waset.buyer.core.localization

import androidx.annotation.StringRes

sealed interface LocalizedText {
    data class Resource(@param:StringRes val resId: Int) : LocalizedText
    data class Dynamic(val value: String) : LocalizedText
}
