package com.example.e_commerceproductlistingapp.data.model

import java.io.Serializable

data class Product(
    val id:Int,
    val title: String?,
    val description:String?,
    val price : Double?,
    val image : String?
): Serializable
