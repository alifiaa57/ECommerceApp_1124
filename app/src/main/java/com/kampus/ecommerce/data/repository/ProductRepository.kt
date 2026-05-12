package com.kampus.ecommerce.data.repository

import com.kampus.ecommerce.data.api.ApiService
import com.kampus.ecommerce.data.model.LoginRequest
import com.kampus.ecommerce.data.model.LoginResponse
import com.kampus.ecommerce.data.model.Product
import com.kampus.ecommerce.data.model.ProductListResponse
import retrofit2.Response

class ProductRepository(private val apiService: ApiService) {

    suspend fun login(username: String, password: String): Response<LoginResponse> {
        return apiService.login(LoginRequest(username, password))
    }

    suspend fun getProducts(): Response<ProductListResponse> {
        return apiService.getProducts()
    }

    // nama method disesuaikan dengan yang dipanggil DetailViewModel
    suspend fun getProductById(id: Int): Response<Product> {
        return apiService.getProductDetail(id)
    }

    suspend fun getProductDetail(id: Int): Response<Product> {
        return apiService.getProductDetail(id)
    }
}