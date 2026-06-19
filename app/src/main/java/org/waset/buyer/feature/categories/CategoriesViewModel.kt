package org.waset.buyer.feature.categories

import androidx.lifecycle.ViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow

data class CategoriesUiState(
    val isReadyForApi: Boolean = true,
)

class CategoriesViewModel : ViewModel() {
    private val state = MutableStateFlow(CategoriesUiState())
    val uiState: StateFlow<CategoriesUiState> = state.asStateFlow()
}
