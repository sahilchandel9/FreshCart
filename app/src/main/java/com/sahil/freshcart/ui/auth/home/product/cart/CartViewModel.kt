package com.sahil.freshcart.ui.auth.home.product.cart

import androidx.lifecycle.LiveData
import androidx.lifecycle.MutableLiveData
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import kotlinx.coroutines.launch

// 1. Define the CartItem data model (you might move this to a separate file later)
data class CartItem(
    val id: String,
    val name: String,
    val price: Double,
    val quantity: Int
)

class CartViewModel : ViewModel() {

    // 2. MutableLiveData to hold the cart list
    private val _cartItems = MutableLiveData<List<CartItem>>()
    val cartItems: LiveData<List<CartItem>> = _cartItems

    // 3. Function to fetch cart data (Stub implementation)
    fun fetchCart(userId: String) {
        viewModelScope.launch {
            // TODO: Replace this with your actual Supabase repository call
            // val items = repository.getCartItems(userId)

            // For now, we simulate an empty list or mock data so the code builds
            _cartItems.value = emptyList()
        }
    }
}
