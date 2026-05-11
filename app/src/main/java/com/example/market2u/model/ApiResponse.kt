package com.example.market2u.model

data class ApiResponse<T>(
    var success: Boolean,
    var message: String,
    var data: T? = null
)
