package org.waset.buyer.core.network

data class ApiResponse<T>(
    val data: T? = null,
    val message: String? = null,
    val errors: Map<String, List<String>>? = null,
    val success: Boolean = data != null,
)

data class ApiResponseDto<T>(
    val success: Boolean? = null,
    val message: String? = null,
    val data: T? = null,
    val errors: Map<String, List<String>>? = null,
)
