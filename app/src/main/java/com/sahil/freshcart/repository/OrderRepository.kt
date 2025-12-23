package com.sahil.freshcart.repository

// Add this import if SupabaseClient is in the base package
import com.sahil.freshcart.data.SupabaseClient
import io.github.jan.supabase.postgrest.from

class OrderRepository {

    private val supabase = SupabaseClient.client

    suspend fun placeOrder(userId: String, total: Double) {
        supabase.from("orders").insert(
            mapOf(
                "user_id" to userId,
                "total_price" to total,
                "status" to "Placed"
            )
        )
    }
}
