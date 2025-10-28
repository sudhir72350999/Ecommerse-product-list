package com.example.e_commerceproductlistingapp.data.remote

import com.example.e_commerceproductlistingapp.data.model.Product
import retrofit2.http.GET

interface ApiService {

    @GET("products")
    suspend fun getProducts(): List<Product?>

}