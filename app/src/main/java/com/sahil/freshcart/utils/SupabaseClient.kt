package com.sahil.freshcart.utils

import io.github.jan.supabase.createSupabaseClient

object SupabaseClient {

    val client = createSupabaseClient(
        supabaseUrl = "https://snyxudcgxvsmxbuurjrp.supabase.co",
        supabaseKey = "eyJhbGciOiJIUzI1NiIsInR5cCI6IkpXVCJ9.eyJpc3MiOi"
    ) {
    }
}