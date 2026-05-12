package com.kampus.ecommerce.ui.detail

import android.os.Bundle
import android.view.View
import android.widget.Button
import android.widget.ImageView
import android.widget.ProgressBar
import android.widget.TextView
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity
import androidx.lifecycle.ViewModelProvider
import com.bumptech.glide.Glide
import com.kampus.ecommerce.R

class DetailActivity : AppCompatActivity() {

    private lateinit var viewModel: DetailViewModel

    private lateinit var progressBar: ProgressBar
    private lateinit var ivImage: ImageView
    private lateinit var tvTitle: TextView
    private lateinit var tvPrice: TextView
    private lateinit var tvRating: TextView
    private lateinit var tvDescription: TextView
    private lateinit var btnAddToCart: Button

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_detail)

        // Inisialisasi view
        progressBar  = findViewById(R.id.progressBar)
        ivImage      = findViewById(R.id.ivDetailImage)
        tvTitle      = findViewById(R.id.tvDetailTitle)
        tvPrice      = findViewById(R.id.tvDetailPrice)
        tvRating     = findViewById(R.id.tvDetailRating)
        tvDescription = findViewById(R.id.tvDetailDescription)
        btnAddToCart = findViewById(R.id.btnAddToCart)

        viewModel = ViewModelProvider(this)[DetailViewModel::class.java]

        val productId = intent.getIntExtra("product_id", 1)
        viewModel.loadProduct(productId)

        observeViewModel()
    }

    private fun observeViewModel() {

        viewModel.isLoading.observe(this) { loading ->
            progressBar.visibility = if (loading) View.VISIBLE else View.GONE
        }

        viewModel.product.observe(this) { product ->
            product?.let {
                tvTitle.text       = it.title
                tvPrice.text       = "Rp ${String.format("%,.0f", it.price * 15000)}"
                tvRating.text      = "⭐ ${it.rating} | Stok: ${it.stock}"
                tvDescription.text = it.description

                Glide.with(this)
                    .load(it.thumbnail)
                    .placeholder(android.R.drawable.ic_menu_gallery)
                    .into(ivImage)

                btnAddToCart.setOnClickListener { _ ->
                    viewModel.addToCart(it)
                }
            }
        }

        viewModel.errorMessage.observe(this) { msg ->
            msg?.let {
                Toast.makeText(this, it, Toast.LENGTH_LONG).show()
            }
        }

        viewModel.addToCartResult.observe(this) { success ->
            if (success) {
                Toast.makeText(this, "Ditambahkan ke keranjang!", Toast.LENGTH_SHORT).show()
            }
        }
    }
}