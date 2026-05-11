package com.example.market2u.network

import com.example.market2u.model.ApiResponse
import com.example.market2u.model.LoginResponse
import com.example.market2u.model.Order
import com.example.market2u.model.Product
import com.example.market2u.model.User
import retrofit2.Call
import retrofit2.http.Body
import retrofit2.http.GET
import retrofit2.http.POST
import retrofit2.http.Path

interface ApiService {

    @POST("auth/login")
    fun login(@Body user: User): Call<ApiResponse<LoginResponse>>

    @POST("auth/register")
    fun register(@Body user: User): Call<ApiResponse<User>>

    @GET("products")
    fun getProducts(): Call<ApiResponse<List<Product>>>

    @GET("products/{id}")
    fun getProductDetail(@Path("id") id: Int): Call<ApiResponse<Product>>

    @GET("orders")
    fun getOrders(): Call<ApiResponse<List<Order>>>
}
