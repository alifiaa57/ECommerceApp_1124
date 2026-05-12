package com.kampus.ecommerce.ui.product

import com.kampus.ecommerce.data.api.RetrofitClient
import com.kampus.ecommerce.data.repository.ProductRepository
import kotlinx.coroutines.CoroutineScope
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.Job
import kotlinx.coroutines.launch
import kotlinx.coroutines.withContext

class ProductPresenter(
    private var view: ProductContract.View?,
    private val repository: ProductRepository = ProductRepository(RetrofitClient.apiService)
) : ProductContract.Presenter {

    private val job = Job()
    private val scope = CoroutineScope(Dispatchers.Main + job)

    override fun loadProducts() {
        view?.showLoading()
        scope.launch {
            try {
                val response = withContext(Dispatchers.IO) {
                    repository.getProducts()
                }
                view?.hideLoading()
                if (response.isSuccessful) {
                    val products = response.body()?.products ?: emptyList()
                    view?.onProductsLoaded(products)
                } else {
                    view?.onError("Error: ${response.code()}")
                }
            } catch (e: Exception) {
                view?.hideLoading()
                view?.onError("Tidak ada koneksi internet.")
            }
        }
    }

    override fun onDestroy() {
        job.cancel()
        view = null
    }
}