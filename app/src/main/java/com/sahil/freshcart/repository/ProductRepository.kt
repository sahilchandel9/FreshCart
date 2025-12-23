
package com.sahil.freshcart.repository

import com.sahil.freshcart.data.SupabaseClient
import com.sahil.freshcart.model.Product
// 👇 ADD THIS IMPORT
import io.github.jan.supabase.postgrest.from

class ProductRepository {

    private val supabase = SupabaseClient.client

    suspend fun getProducts(): List<Product> {
        return supabase
            .from("products")
            .select()
            .decodeList<Product>()
    }
}
