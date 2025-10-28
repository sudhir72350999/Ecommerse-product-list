package com.example.e_commerceproductlistingapp

import android.content.Intent
import android.os.Bundle
import android.widget.Toast
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import androidx.lifecycle.ViewModelProvider
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.RecyclerView
import com.example.e_commerceproductlistingapp.ui.ProductAdapter
import com.example.e_commerceproductlistingapp.ui.ProductDetailActivity
import com.example.e_commerceproductlistingapp.viewmodel.ProductViewModel

class MainActivity : AppCompatActivity() {
    private lateinit var recyclerView: RecyclerView

    private lateinit var viewModel: ProductViewModel


    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_main)
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main)) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }


        recyclerView = findViewById(R.id.recyclerViewProducts)
        recyclerView.layoutManager = LinearLayoutManager(this)

        viewModel = ViewModelProvider(this).get(ProductViewModel::class.java)

        viewModel.products.observe(this) { product ->
            recyclerView.adapter = ProductAdapter(product) { products ->
                val intent = Intent(
                    this, ProductDetailActivity::class.java
                )
                intent.putExtra("product", product)
                startActivity(intent)
            }
        }

        viewModel.error.observe(this) { error ->
            Toast.makeText(
                this, error, Toast.LENGTH_LONG
            ).show()
        }
    }


}