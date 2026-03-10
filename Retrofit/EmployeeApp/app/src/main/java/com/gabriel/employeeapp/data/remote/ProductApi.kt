package com.gabriel.employeeapp.data.remote

import com.gabriel.employeeapp.data.model.Product
import retrofit2.http.*

interface ProductApi {
    @GET("/api/product")
    suspend fun getProducts(): List<Product>
    
    @GET("/api/product/{id}")
    suspend fun getProduct(@Path("id") id: Int): Product
    
    @PUT("/api/product")
    suspend fun createProduct(@Body product: Product): Product
    
    @POST("/api/product")
    suspend fun updateProduct(@Body product: Product): Product
    
    @DELETE("/api/product/{id}")
    suspend fun deleteProduct(@Path("id") id: Int)
}
