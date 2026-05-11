package com.example.market2u.model

data class Product(
    var id: Int,
    var name: String?,
    var description: String?,
    var price: Double,
    var imageUrl: String?,
    var category: String? = null,
    var brand: String? = null,
    var model: String? = null,
    var condition: String? = null,
    var storage: String? = null
)
