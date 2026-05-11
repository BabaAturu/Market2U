package com.example.market2u.network

object ApiClient {
    private var apiService: ApiService? = null

    val instance: ApiService
        get() {
            if (apiService == null) {
                apiService = RetrofitInstance.getRetrofitInstance().create(ApiService::class.java)
            }
            return apiService!!
        }
}
