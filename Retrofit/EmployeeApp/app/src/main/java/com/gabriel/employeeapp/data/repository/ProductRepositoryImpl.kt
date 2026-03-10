package com.gabriel.employeeapp.data.repository
import android.app.Application
import com.gabriel.employeeapp.data.remote.ProductApi
import com.gabriel.employeeapp.data.model.Product
import com.gabriel.employeeapp.domain.repository.ProductRepository

class ProductRepositoryImpl constructor (
    private val api: ProductApi,
    private val appContext: Application
): ProductRepository {
    override suspend fun getProducts(): List<Product> {
        return api.getProducts()
    }
    
    override suspend fun getProduct(id: Int): Product {
        return api.getProduct(id)
    }
    
    override suspend fun createProduct(product: Product): Product {
        return api.createProduct(product)
    }
    
    override suspend fun updateProduct(product: Product): Product {
        return api.updateProduct(product)
    }
    
    override suspend fun deleteProduct(id: Int) {
        api.deleteProduct(id)
    }
}
