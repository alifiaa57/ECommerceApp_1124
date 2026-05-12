package com.kampus.ecommerce.ui.login

import com.kampus.ecommerce.data.api.RetrofitClient
import com.kampus.ecommerce.data.repository.ProductRepository
import kotlinx.coroutines.CoroutineScope
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.Job

class LoginPresenter(
    private var view: LoginContract.View?,
    private val repository: ProductRepository = ProductRepository(RetrofitClient.apiService)
) : LoginContract.Presenter {

    private val job = Job()
    private val scope = CoroutineScope(Dispatchers.Main + job)

    override fun doLogin(username: String, pass: String) {
        if (username.isEmpty() || pass.isEmpty()) {
            view?.onLoginError("Username dan Password tidak boleh kosong!")
            return
        }

        view?.showLoading()

        if (username == "admin" && pass == "admin123") {
            view?.hideLoading()
            view?.onLoginSuccess("dummy_token")
        } else {
            view?.hideLoading()
            view?.onLoginError("Username atau password salah!")
        }
    }

    override fun onDestroy() {
        job.cancel()
        view = null
    }
}