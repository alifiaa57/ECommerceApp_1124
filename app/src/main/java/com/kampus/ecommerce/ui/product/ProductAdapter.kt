package com.kampus.ecommerce.ui.product

import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.ImageView
import android.widget.TextView
import androidx.recyclerview.widget.RecyclerView
import com.bumptech.glide.Glide
import com.kampus.ecommerce.R
import com.kampus.ecommerce.data.model.Product

class ProductAdapter(
    private val onItemClick: (Product) -> Unit
) : RecyclerView.Adapter<ProductAdapter.ProductViewHolder>() {

    private var products: List<Product> = emptyList()
    inner class ProductViewHolder(itemView: View) : RecyclerView.ViewHolder(itemView) {

        private val ivThumbnail: ImageView = itemView.findViewById(R.id.ivProductThumbnail)
        private val tvTitle: TextView      = itemView.findViewById(R.id.tvProductTitle)
        private val tvPrice: TextView      = itemView.findViewById(R.id.tvProductPrice)
        private val tvRating: TextView     = itemView.findViewById(R.id.tvProductRating)

        fun bind(product: Product) {
            tvTitle.text  = product.title
            tvPrice.text  = "Rp ${String.format("%,.0f", product.price * 15000)}"
            tvRating.text = "⭐ ${product.rating}"

            Glide.with(itemView.context)
                .load(product.thumbnail)
                .placeholder(android.R.drawable.ic_menu_gallery)
                .error(android.R.drawable.ic_menu_close_clear_cancel)
                .into(ivThumbnail)

            itemView.setOnClickListener { onItemClick(product) }
        }
    }
    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): ProductViewHolder {
        val view = LayoutInflater.from(parent.context)
            .inflate(R.layout.item_product, parent, false)
        return ProductViewHolder(view)
    }

    override fun onBindViewHolder(holder: ProductViewHolder, position: Int) {
        holder.bind(products[position])
    }

    override fun getItemCount(): Int = products.size
    fun updateData(newProducts: List<Product>) {
        products = newProducts
        notifyDataSetChanged()
    }
}