package com.kampus.ecommerce.ui.product

import android.content.Intent
import android.os.Bundle
import android.view.View
import android.widget.ProgressBar
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity
import androidx.recyclerview.widget.GridLayoutManager
import androidx.recyclerview.widget.RecyclerView
import com.google.android.material.floatingactionbutton.FloatingActionButton
import com.kampus.ecommerce.R
import com.kampus.ecommerce.data.model.Product
import com.kampus.ecommerce.ui.cart.CartActivity
import com.kampus.ecommerce.ui.detail.DetailActivity

class ProductListActivity : AppCompatActivity(), ProductContract.View {

    private lateinit var presenter: ProductPresenter
    private lateinit var adapter: ProductAdapter
    private lateinit var rvProducts: RecyclerView
    private lateinit var progressBar: ProgressBar

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_product_list)

        rvProducts  = findViewById(R.id.rvProducts)
        progressBar = findViewById(R.id.progressBar)

        setupRecyclerView()

        presenter = ProductPresenter(this)
        presenter.loadProducts()

        findViewById<FloatingActionButton>(R.id.fabCart).setOnClickListener {
            startActivity(Intent(this, CartActivity::class.java))
        }
    }

    private fun setupRecyclerView() {
        adapter = ProductAdapter { product ->
            val intent = Intent(this, DetailActivity::class.java)
            intent.putExtra("product_id", product.id)
            startActivity(intent)
        }
        rvProducts.layoutManager = GridLayoutManager(this, 2)
        rvProducts.adapter = adapter
    }

    override fun showLoading() {
        progressBar.visibility = View.VISIBLE
        rvProducts.visibility  = View.GONE
    }

    override fun hideLoading() {
        progressBar.visibility = View.GONE
        rvProducts.visibility  = View.VISIBLE
    }

    override fun onProductsLoaded(products: List<Product>) {
        adapter.updateData(products)
    }

    override fun onError(message: String) {
        Toast.makeText(this, "Gagal: $message", Toast.LENGTH_LONG).show()
    }

    override fun onDestroy() {
        super.onDestroy()
        presenter.onDestroy()
    }
}