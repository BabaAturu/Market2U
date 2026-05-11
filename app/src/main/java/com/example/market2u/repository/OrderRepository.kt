package com.example.market2u.repository

import androidx.lifecycle.MutableLiveData
import com.example.market2u.model.ApiResponse
import com.example.market2u.model.Order
import com.example.market2u.network.ApiClient
import com.example.market2u.network.ApiService
import retrofit2.Call
import retrofit2.Callback
import retrofit2.Response

class OrderRepository {

    private val apiService: ApiService = ApiClient.instance

    fun getOrders(): MutableLiveData<ApiResponse<List<Order>>> {
        val ordersData = MutableLiveData<ApiResponse<List<Order>>>()

        apiService.getOrders().enqueue(object : Callback<ApiResponse<List<Order>>> {
            override fun onResponse(
                call: Call<ApiResponse<List<Order>>>,
                response: Response<ApiResponse<List<Order>>>
            ) {
                if (response.isSuccessful) {
                    ordersData.value = response.body()
                } else {
                    ordersData.value = ApiResponse(false, "Failed to fetch orders", null)
                }
            }

            override fun onFailure(call: Call<ApiResponse<List<Order>>>, t: Throwable) {
                ordersData.value = ApiResponse(false, "Network error: ${t.message}", null)
            }
        })
        return ordersData
    }
}
