package org.waset.buyer

import android.content.Context
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import org.waset.buyer.core.network.ApiErrorHandler
import org.waset.buyer.core.network.RetrofitClient
import org.waset.buyer.core.settings.SettingsRepository
import org.waset.buyer.core.storage.GuestTokenManager
import org.waset.buyer.core.storage.TokenManager
import org.waset.buyer.data.remote.AppConfigApiService
import org.waset.buyer.data.remote.GuestCartApiService
import org.waset.buyer.data.remote.HomeApiService
import org.waset.buyer.data.repository.AppConfigRepositoryImpl
import org.waset.buyer.data.repository.GuestCartRepositoryImpl
import org.waset.buyer.data.repository.HomeRepositoryImpl
import org.waset.buyer.domain.repository.AppConfigRepository
import org.waset.buyer.domain.repository.GuestCartRepository
import org.waset.buyer.domain.repository.HomeRepository

object WasetAppGraph {
    lateinit var settingsRepository: SettingsRepository
        private set
    lateinit var guestTokenManager: GuestTokenManager
        private set
    lateinit var appConfigRepository: AppConfigRepository
        private set
    lateinit var homeRepository: HomeRepository
        private set
    lateinit var guestCartRepository: GuestCartRepository
        private set

    val cartBadgeState = CartBadgeState()

    fun initialize(context: Context) {
        if (::settingsRepository.isInitialized) return

        val repository = SettingsRepository.create(context.applicationContext)
        val tokenManager = TokenManager(repository)
        val errorHandler = ApiErrorHandler()

        settingsRepository = repository
        guestTokenManager = GuestTokenManager(repository)
        appConfigRepository = AppConfigRepositoryImpl(
            api = RetrofitClient.create<AppConfigApiService>(tokenManager),
            errorHandler = errorHandler,
        )
        homeRepository = HomeRepositoryImpl(
            api = RetrofitClient.create<HomeApiService>(tokenManager),
            errorHandler = errorHandler,
        )
        guestCartRepository = GuestCartRepositoryImpl(
            api = RetrofitClient.create<GuestCartApiService>(tokenManager),
            guestTokenManager = guestTokenManager,
            errorHandler = errorHandler,
        )
    }
}

class CartBadgeState {
    private val mutableCount = MutableStateFlow(0)
    val count: StateFlow<Int> = mutableCount.asStateFlow()

    fun setCount(count: Int) {
        mutableCount.value = count.coerceAtLeast(0)
    }
}
