package org.waset.buyer.feature.profile

import androidx.lifecycle.ViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import org.waset.buyer.core.sampledata.WasetSampleData
import org.waset.buyer.domain.model.UserProfile

data class ProfileSettingsUiState(
    val profile: UserProfile = WasetSampleData.profile,
)

class ProfileSettingsViewModel : ViewModel() {
    private val state = MutableStateFlow(ProfileSettingsUiState())
    val uiState: StateFlow<ProfileSettingsUiState> = state.asStateFlow()

    fun logout() {
        // TODO: Clear access token after full authentication is implemented.
    }
}
