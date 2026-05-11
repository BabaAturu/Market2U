package com.example.market2u.viewmodel

import androidx.lifecycle.LiveData
import androidx.lifecycle.ViewModel
import com.example.market2u.model.ApiResponse
import com.example.market2u.model.Product
import com.example.market2u.repository.ProductRepository

class ProductViewModel : ViewModel() {

    private val productRepository = ProductRepository()
    private var products: LiveData<ApiResponse<List<Product>>>? = null

    fun getProducts(): LiveData<ApiResponse<List<Product>>> {
        if (products == null) {
            products = productRepository.getProducts()
        }
        return products!!
    }

    fun getProductDetail(id: Int): LiveData<ApiResponse<Product>> {
        return productRepository.getProductDetail(id)
    }
}
