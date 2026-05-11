package com.example.market2u.model

data class Order(
    var id: Int,
    var userId: Int,
    var totalAmount: Double,
    var status: String?,
    var items: List<Product>?,
    var orderDate: String?
)
