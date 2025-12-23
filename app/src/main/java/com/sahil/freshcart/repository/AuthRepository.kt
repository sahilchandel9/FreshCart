package com.sahil.freshcart.repository

import com.sahil.freshcart.utils.SupabaseClient
import io.github.jan.supabase.auth
import io.github.jan.supabase.auth.providers.builtin.Email
class AuthRepository {

    suspend fun login(email: String, password: String) {
        SupabaseClient.client.auth.signInWith(Email) {
            this.email = email
            this.password = password
        }
    }

    suspend fun signup(email: String, password: String) {
        SupabaseClient.client.auth.signUpWith(Email) {
            this.email = email
            this.password = password
        }
    }

    fun isLoggedIn(): Boolean {
        return SupabaseClient.client.auth.currentUserOrNull() != null
    }

    suspend fun logout() {
        SupabaseClient.client.auth.signOut()
    }
}