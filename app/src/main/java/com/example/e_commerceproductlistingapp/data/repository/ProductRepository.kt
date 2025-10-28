package com.example.e_commerceproductlistingapp.data.repository

import com.example.e_commerceproductlistingapp.data.model.Product
import com.example.e_commerceproductlistingapp.data.remote.RetrofitInstance

class ProductRepository {
    suspend fun getProducts(): List<Product?> = RetrofitInstance.api.getProducts()
}