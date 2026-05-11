package com.example.market2u.model

data class User(
    var id: Int,
    var name: String?,
    var email: String?,
    var password: String? = null,
    var token: String? = null,
    var role: String? = null
)
