package com.example.e_commerceproductlistingapp.ui

import android.location.Geocoder
import android.os.Bundle
import android.widget.ImageView
import android.widget.TextView
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import com.bumptech.glide.Glide
import com.example.e_commerceproductlistingapp.R
import com.example.e_commerceproductlistingapp.data.model.Product

class ProductDetailActivity : AppCompatActivity() {

    private lateinit var image : ImageView
    private lateinit var  title : TextView
    private lateinit var  price : TextView
    private lateinit var  description: TextView

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_product_detail)
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main)) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }


        image = findViewById(R.id.image)
        title = findViewById(R.id.title)
        price = findViewById(R.id.price)
        description = findViewById(R.id.productDescription)


        val  product = intent.getSerializableExtra("product") as Product

        title.text = product.title
        price.text = "${product.price}"
        description.text = product.description

        Glide.with(this).load(product.image).into(image)
    }
}