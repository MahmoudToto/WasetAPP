package org.waset.buyer.core.network

import java.io.IOException
import retrofit2.HttpException

class ApiErrorHandler {
    fun readableMessage(throwable: Throwable): String = when (throwable) {
        is HttpException -> throwable.response()?.message().orEmpty().ifBlank { "Request failed" }
        is IOException -> "Network connection failed"
        else -> throwable.message ?: "Unexpected error"
    }
}
