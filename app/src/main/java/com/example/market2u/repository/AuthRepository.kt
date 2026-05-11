package com.example.market2u.repository

import androidx.lifecycle.MutableLiveData
import com.example.market2u.model.ApiResponse
import com.example.market2u.model.LoginResponse
import com.example.market2u.model.User
import com.example.market2u.network.ApiClient
import com.example.market2u.network.ApiService
import retrofit2.Call
import retrofit2.Callback
import retrofit2.Response

class AuthRepository {

    private val apiService: ApiService = ApiClient.instance

    fun login(email: String, password: String): MutableLiveData<ApiResponse<User>> {
        val loginResult = MutableLiveData<ApiResponse<User>>()
        val loginUser = User(0, null, email, password)

        apiService.login(loginUser).enqueue(object : Callback<ApiResponse<LoginResponse>> {
            override fun onResponse(
                call: Call<ApiResponse<LoginResponse>>,
                response: Response<ApiResponse<LoginResponse>>
            ) {
                if (response.isSuccessful && response.body()?.data != null) {
                    val loginData = response.body()!!.data!!
                    val user = loginData.user
                    if (user != null) {
                        user.token = loginData.token
                        loginResult.value = ApiResponse(true, response.body()!!.message, user)
                    } else {
                        loginResult.value = ApiResponse(false, "User data missing", null)
                    }
                } else {
                    var errorMsg = "Login failed"
                    if (response.code() == 401) errorMsg = "Invalid email or password"
                    loginResult.value = ApiResponse(false, errorMsg, null)
                }
            }

            override fun onFailure(call: Call<ApiResponse<LoginResponse>>, t: Throwable) {
                loginResult.value = ApiResponse(false, "Network error: ${t.message}", null)
            }
        })
        return loginResult
    }

    fun register(name: String, email: String, password: String): MutableLiveData<ApiResponse<User>> {
        val registerResult = MutableLiveData<ApiResponse<User>>()
        val user = User(0, name, email, password)

        apiService.register(user).enqueue(object : Callback<ApiResponse<User>> {
            override fun onResponse(call: Call<ApiResponse<User>>, response: Response<ApiResponse<User>>) {
                if (response.isSuccessful && response.body() != null) {
                    registerResult.value = response.body()
                } else {
                    registerResult.value = ApiResponse(false, "Registration failed", null)
                }
            }

            override fun onFailure(call: Call<ApiResponse<User>>, t: Throwable) {
                registerResult.value = ApiResponse(false, "Network error: ${t.message}", null)
            }
        })
        return registerResult
    }
}
