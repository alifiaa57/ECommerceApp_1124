package com.kampus.ecommerce.data.api

import com.kampus.ecommerce.data.model.LoginRequest
import com.kampus.ecommerce.data.model.LoginResponse
import com.kampus.ecommerce.data.model.Product
import com.kampus.ecommerce.data.model.ProductListResponse
import retrofit2.Response
import retrofit2.http.Body
import retrofit2.http.GET
import retrofit2.http.POST
import retrofit2.http.Path

interface ApiService {

    @POST("auth/login")
    suspend fun login(@Body request: LoginRequest): Response<LoginResponse>

    @GET("products")
    suspend fun getProducts(): Response<ProductListResponse>

    @GET("products/{id}")
    suspend fun getProductDetail(@Path("id") id: Int): Response<Product>
}