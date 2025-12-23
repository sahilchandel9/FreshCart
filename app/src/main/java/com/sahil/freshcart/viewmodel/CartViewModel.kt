package com.sahil.freshcart.viewmodel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.sahil.freshcart.data.SupabaseClient
import io.github.jan.supabase.postgrest.from
import kotlinx.coroutines.launch
import kotlinx.serialization.Serializable

@Serializable
data class CartItem(
    val user_id: String,
    val product_id: String,
    val quantity: Int = 1
)

class CartViewModel : ViewModel() {

    fun addToCart(userId: String, productId: String) {
        viewModelScope.launch {
            try {
                val item = CartItem(user_id = userId, product_id = productId)
                SupabaseClient.client
                    .from("cart")
                    .insert(item)
            } catch (e: Exception) {
                e.printStackTrace()
            }
        }
    }
}
