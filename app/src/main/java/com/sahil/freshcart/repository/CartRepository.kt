package com.sahil.freshcart.repository

// 1. Add these imports
import io.github.jan.supabase.SupabaseClient
import io.github.jan.supabase.postgrest.from

// 2. Create a class and pass SupabaseClient in the constructor
class CartRepository(private val supabase: SupabaseClient) {

    suspend fun updateQuantity(cartId: String, qty: Int) {
        // Now 'supabase' refers to the class property defined above
        supabase.from("cart")
            .update(mapOf("quantity" to qty)) {
                filter {
                    eq("id", cartId)
                }
            }
    }

    suspend fun deleteItem(cartId: String) {
        supabase.from("cart")
            .delete {
                filter {
                    eq("id", cartId)
                }
            }
    }
}
