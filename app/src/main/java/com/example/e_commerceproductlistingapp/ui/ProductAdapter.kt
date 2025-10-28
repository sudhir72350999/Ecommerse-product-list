package com.example.e_commerceproductlistingapp.ui

import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.ImageView
import android.widget.TextView
import androidx.recyclerview.widget.RecyclerView
import com.example.e_commerceproductlistingapp.R
import com.example.e_commerceproductlistingapp.data.model.Product

class ProductAdapter(
    val product: Product?,
    private val onItemClick: (Product) -> Unit
): RecyclerView.Adapter<ProductAdapter.ProductViewHolder>()
{
    override fun onCreateViewHolder(
        parent: ViewGroup,
        viewType: Int
    ): ProductViewHolder {
        val view = LayoutInflater.from(parent.context).inflate(R.layout.item_product,parent,false)
        return ProductViewHolder(view)
    }

    override fun onBindViewHolder(
        holder: ProductViewHolder,
        position: Int
    ) {
        val product = product[position]
        holder.title.text = product.title
        holder.price.text = "${product.price}"

        Glide.with(holder.itemView.context)
            .load(product.image)
            .into(holder.image)


        holder.itemView.setOnClickListener {
            onItemClick(product)
        }
    }

    override fun getItemCount(): Int {
        return product.size
    }

    inner class  ProductViewHolder(itemView: View): RecyclerView.ViewHolder(itemView){
        val title : TextView = itemView.findViewById(R.id.title)
        val price : TextView = itemView.findViewById(R.id.price)
        val image : ImageView = itemView.findViewById(R.id.image)
    }


}