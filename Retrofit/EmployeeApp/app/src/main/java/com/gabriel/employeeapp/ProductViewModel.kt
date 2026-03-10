package com.gabriel.employeeapp

import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.gabriel.employeeapp.data.model.Product
import com.gabriel.employeeapp.data.remote.ProductApi
import com.gabriel.employeeapp.di.RetrofitClient
import kotlinx.coroutines.launch

class ProductViewModel: ViewModel() {
    private val _products = MutableStateFlow<List<Product>>(emptyList())
    val products: StateFlow<List<Product>> get() = _products
    
    private val _selectedProduct = MutableStateFlow<Product?>(null)
    val selectedProduct: StateFlow<Product?> get() = _selectedProduct
    
    private val _isLoading = MutableStateFlow(false)
    val isLoading: StateFlow<Boolean> get() = _isLoading
    
    private val _error = MutableStateFlow<String?>(null)
    val error: StateFlow<String?> get() = _error
    
    private val productApi = RetrofitClient.instance.create(ProductApi::class.java)

    init {
        fetchProducts()
    }

    fun fetchProducts() {
        viewModelScope.launch {
            try {
                _isLoading.value = true
                _error.value = null
                val response = productApi.getProducts()
                _products.value = response
            } catch (e: Exception) {
                _error.value = e.message ?: "Unknown error occurred"
            } finally {
                _isLoading.value = false
            }
        }
    }
    
    fun fetchProduct(id: Int) {
        viewModelScope.launch {
            try {
                _isLoading.value = true
                _error.value = null
                val response = productApi.getProduct(id)
                _selectedProduct.value = response
            } catch (e: Exception) {
                _error.value = e.message ?: "Unknown error occurred"
            } finally {
                _isLoading.value = false
            }
        }
    }
    
    fun createProduct(product: Product, onSuccess: () -> Unit = {}) {
        viewModelScope.launch {
            try {
                _isLoading.value = true
                _error.value = null
                productApi.createProduct(product)
                fetchProducts()
                onSuccess()
            } catch (e: Exception) {
                _error.value = e.message ?: "Failed to create product"
            } finally {
                _isLoading.value = false
            }
        }
    }
    
    fun updateProduct(product: Product, onSuccess: () -> Unit = {}) {
        viewModelScope.launch {
            try {
                _isLoading.value = true
                _error.value = null
                productApi.updateProduct(product)
                fetchProducts()
                onSuccess()
            } catch (e: Exception) {
                _error.value = e.message ?: "Failed to update product"
            } finally {
                _isLoading.value = false
            }
        }
    }
    
    fun deleteProduct(id: Int, onSuccess: () -> Unit = {}) {
        viewModelScope.launch {
            try {
                _isLoading.value = true
                _error.value = null
                productApi.deleteProduct(id)
                fetchProducts()
                onSuccess()
            } catch (e: Exception) {
                _error.value = e.message ?: "Failed to delete product"
            } finally {
                _isLoading.value = false
            }
        }
    }
    
    fun selectProduct(product: Product?) {
        _selectedProduct.value = product
    }
}
