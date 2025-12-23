package com.sahil.freshcart.ui.auth.home.product.cart

import android.os.Bundle
import android.widget.Button
import androidx.appcompat.app.AppCompatActivity
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.RecyclerView
import androidx.lifecycle.ViewModelProvider
import com.sahil.freshcart.R

// Make sure you have your Supabase client set up or import it if it exists elsewhere
// import com.sahil.freshcart.SupabaseClient

class CartActivity : AppCompatActivity() {

    private lateinit var viewModel: CartViewModel

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_cart)

        val recycler = findViewById<RecyclerView>(R.id.recyclerCart)
        // Ensure you have a Button with ID btnCheckout in your XML, or remove this line
        val btnCheckout = findViewById<Button>(R.id.btnCheckout)

        recycler.layoutManager = LinearLayoutManager(this)

        // Initialize the ViewModel
        viewModel = ViewModelProvider(this)[CartViewModel::class.java]

        btnCheckout.setOnClickListener {
            // These variables (cartItems, orderRepository) were not defined in your snippet.
            // You need to access cartItems from the viewModel.
            val currentItems = viewModel.cartItems.value ?: emptyList()

            // Logic placeholder:
            // val total = currentItems.sumOf { it.quantity * it.price }
            // orderRepository.placeOrder(userId, total)
        }

        // Stubbing the User ID for now since SupabaseClient wasn't in your provided files
        val userId = "test_user_id"
        // val userId = SupabaseClient.client.auth.currentUserOrNull()?.id ?: ""

        viewModel.cartItems.observe(this) { items ->
            // Ensure you have created 'CartAdapter' as well, otherwise comment this out
            // recycler.adapter = CartAdapter(items)
        }

        viewModel.fetchCart(userId)
    }
}
