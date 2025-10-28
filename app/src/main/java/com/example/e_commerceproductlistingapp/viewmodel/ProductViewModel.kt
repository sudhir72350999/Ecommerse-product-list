package com.example.e_commerceproductlistingapp.viewmodel

import androidx.lifecycle.LiveData
import androidx.lifecycle.MutableLiveData
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.e_commerceproductlistingapp.data.model.Product
import com.example.e_commerceproductlistingapp.data.repository.ProductRepository
import kotlinx.coroutines.launch
import java.lang.Exception

class ProductViewModel: ViewModel() {
    private val productRepository = ProductRepository()

    private val _products= MutableLiveData<Product?>()
    val products : LiveData<Product?> = _products


    private val _error = MutableLiveData<String>()
    var error : LiveData<String> = _error


    fun fetchProducts(){
        try {
            viewModelScope.launch {
                val productlist = productRepository.getProducts()
                _products.value = productlist
            }

        }
        catch (e: Exception){
            _error.value= e.message
        }
    }

}