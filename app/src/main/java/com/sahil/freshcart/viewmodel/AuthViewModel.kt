package com.sahil.freshcart.viewmodel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.sahil.freshcart.repository.AuthRepository
import kotlinx.coroutines.launch

class AuthViewModel : ViewModel() {

    private val repository = AuthRepository()

    fun login(email: String, password: String, onResult: (Boolean, String?) -> Unit) {
        viewModelScope.launch {
            try {
                repository.login(email, password)
                onResult(true, null)
            } catch (e: Exception) {
                onResult(false, e.message)
            }
            fun signup(email: String, password: String, result: (Boolean, String?) -> Unit) {
                viewModelScope.launch {
                    try {
                        repository.signup(email, password)
                        result(true, null)
                    } catch (e: Exception) {
                        result(false, e.message)
                    }
                }
            }

            fun isLoggedIn(): Boolean = repository.isLoggedIn()

            fun logout() {
                viewModelScope.launch {
                    repository.logout()
                }
            }
        }
    }
}
