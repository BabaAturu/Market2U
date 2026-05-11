package com.example.market2u.repository

import androidx.lifecycle.MutableLiveData
import com.example.market2u.model.ApiResponse
import com.example.market2u.model.Product
import com.example.market2u.network.ApiClient
import com.example.market2u.network.ApiService
import retrofit2.Call
import retrofit2.Callback
import retrofit2.Response

class ProductRepository {

    private val apiService: ApiService = ApiClient.instance

    fun getProducts(): MutableLiveData<ApiResponse<List<Product>>> {
        val productsData = MutableLiveData<ApiResponse<List<Product>>>()

        apiService.getProducts().enqueue(object : Callback<ApiResponse<List<Product>>> {
            override fun onResponse(
                call: Call<ApiResponse<List<Product>>>,
                response: Response<ApiResponse<List<Product>>>
            ) {
                if (response.isSuccessful) {
                    productsData.value = response.body()
                } else {
                    productsData.value = ApiResponse(false, "Failed to fetch products", null)
                }
            }

            override fun onFailure(call: Call<ApiResponse<List<Product>>>, t: Throwable) {
                productsData.value = ApiResponse(false, "Network error: ${t.message}", null)
            }
        })
        return productsData
    }

    fun getProductDetail(id: Int): MutableLiveData<ApiResponse<Product>> {
        val productData = MutableLiveData<ApiResponse<Product>>()

        apiService.getProductDetail(id).enqueue(object : Callback<ApiResponse<Product>> {
            override fun onResponse(call: Call<ApiResponse<Product>>, response: Response<ApiResponse<Product>>) {
                if (response.isSuccessful && response.body() != null) {
                    productData.value = response.body()
                } else {
                    productData.value = ApiResponse(false, "Failed to load product", null)
                }
            }

            override fun onFailure(call: Call<ApiResponse<Product>>, t: Throwable) {
                productData.value = ApiResponse(false, "Network error: ${t.message}", null)
            }
        })
        return productData
    }
}
