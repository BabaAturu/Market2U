package com.example.market2u.viewmodel

import androidx.lifecycle.LiveData
import androidx.lifecycle.ViewModel
import com.example.market2u.model.ApiResponse
import com.example.market2u.model.User
import com.example.market2u.repository.AuthRepository

class AuthViewModel : ViewModel() {

    private val authRepository = AuthRepository()

    fun login(email: String, password: String): LiveData<ApiResponse<User>> {
        return authRepository.login(email, password)
    }

    fun register(name: String, email: String, password: String): LiveData<ApiResponse<User>> {
        return authRepository.register(name, email, password)
    }
}
