package com.example.market2u.viewmodel

import androidx.lifecycle.LiveData
import androidx.lifecycle.ViewModel
import com.example.market2u.model.ApiResponse
import com.example.market2u.model.Order
import com.example.market2u.repository.OrderRepository

class OrderViewModel : ViewModel() {

    private val orderRepository = OrderRepository()

    fun getOrders(): LiveData<ApiResponse<List<Order>>> {
        return orderRepository.getOrders()
    }
}
