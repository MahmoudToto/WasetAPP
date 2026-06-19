package org.waset.buyer.feature.splash

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import kotlinx.coroutines.Job
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch
import org.waset.buyer.WasetAppGraph
import org.waset.buyer.core.result.AppResult
import org.waset.buyer.domain.repository.AppConfigRepository

data class SplashUiState(
    val isLoading: Boolean = true,
    val errorMessage: String? = null,
    val isMaintenanceMode: Boolean = false,
    val isForceUpdate: Boolean = false,
    val canContinue: Boolean = false,
)

class SplashViewModel(
    private val appConfigRepository: AppConfigRepository = WasetAppGraph.appConfigRepository,
) : ViewModel() {
    private val state = MutableStateFlow(SplashUiState())
    val uiState: StateFlow<SplashUiState> = state.asStateFlow()
    private var startupJob: Job? = null

    fun prepareStartup() {
        startupJob?.cancel()
        startupJob = viewModelScope.launch {
            state.value = SplashUiState(isLoading = true)
            state.value = when (val result = appConfigRepository.getAppConfig()) {
                is AppResult.Success -> {
                    val config = result.data
                    SplashUiState(
                        isLoading = false,
                        isMaintenanceMode = config.maintenanceMode,
                        isForceUpdate = config.forceUpdate,
                        canContinue = !config.maintenanceMode && !config.forceUpdate,
                    )
                }
                is AppResult.Error -> SplashUiState(
                    isLoading = false,
                    errorMessage = result.message,
                )
                AppResult.Empty -> SplashUiState(
                    isLoading = false,
                    errorMessage = "App configuration is unavailable",
                )
                AppResult.Loading -> SplashUiState(isLoading = true)
            }
        }
    }

    fun retry() {
        prepareStartup()
    }
}
