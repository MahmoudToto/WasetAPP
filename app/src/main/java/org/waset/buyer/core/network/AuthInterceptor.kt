package org.waset.buyer.core.network

import okhttp3.Interceptor
import okhttp3.Response
import org.waset.buyer.core.storage.TokenProvider

class AuthInterceptor(
    private val tokenProvider: TokenProvider,
) : Interceptor {
    override fun intercept(chain: Interceptor.Chain): Response {
        val original = chain.request()
        val requestBuilder = original.newBuilder()
            .header("Accept", "application/json")

        tokenProvider.currentAccessToken()?.let { token ->
            requestBuilder.header("Authorization", "Bearer $token")
        }

        return chain.proceed(requestBuilder.build())
    }
}
