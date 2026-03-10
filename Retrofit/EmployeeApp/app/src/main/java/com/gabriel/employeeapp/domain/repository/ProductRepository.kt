package com.gabriel.employeeapp.domain.repository

import com.gabriel.employeeapp.data.model.Product

interface ProductRepository {
    suspend fun getProducts(): List<Product>
    suspend fun getProduct(id: Int): Product
    suspend fun createProduct(product: Product): Product
    suspend fun updateProduct(product: Product): Product
    suspend fun deleteProduct(id: Int)
}
