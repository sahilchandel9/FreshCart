package com.sahil.freshcart.ui.auth.home

import android.os.Bundle
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity
import androidx.lifecycle.ViewModelProvider
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.RecyclerView
import com.sahil.freshcart.R
import com.sahil.freshcart.data.SupabaseClient
import com.sahil.freshcart.viewmodel.CartViewModel
import com.sahil.freshcart.viewmodel.HomeViewModel
import io.github.jan.supabase.auth.auth

class HomeActivity : AppCompatActivity() {

    private lateinit var homeViewModel: HomeViewModel
    private lateinit var cartViewModel: CartViewModel

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_home)

        // RecyclerView setup
        val recyclerProducts = findViewById<RecyclerView>(R.id.recyclerProducts)
        recyclerProducts.layoutManager = LinearLayoutManager(this)

        // ViewModels
        homeViewModel = ViewModelProvider(this)[HomeViewModel::class.java]
        cartViewModel = ViewModelProvider(this)[CartViewModel::class.java]

        // Logged-in user ID
        val userId = SupabaseClient.client.auth.currentUserOrNull()?.id

        if (userId == null) {
            Toast.makeText(this, "User not logged in", Toast.LENGTH_SHORT).show()
            finish()
            return
        }

        // Observe products
        homeViewModel.products.observe(this) { products ->
             val adapter = ProductAdapter(products) { product ->
                cartViewModel.addToCart(userId, product.id.toString())
                Toast.makeText(this, "Added to cart", Toast.LENGTH_SHORT).show()
            }
            recyclerProducts.adapter = adapter
        }

        // Fetch products
        homeViewModel.fetchProducts()
    }
}