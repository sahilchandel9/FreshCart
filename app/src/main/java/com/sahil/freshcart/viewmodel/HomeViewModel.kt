package com.sahil.freshcart.viewmodel

import androidx.lifecycle.LiveData
import androidx.lifecycle.MutableLiveData
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.sahil.freshcart.data.SupabaseClient
import com.sahil.freshcart.model.Product // <-- IMPORT THE CORRECT MODEL
import io.github.jan.supabase.postgrest.postgrest
import kotlinx.coroutines.launch

class HomeViewModel : ViewModel() {

    // Make sure this uses the imported Product model
    private val _products = MutableLiveData<List<Product>>()
    val products: LiveData<List<Product>> = _products

    fun fetchProducts() {
        viewModelScope.launch {
            try {
                val productList = SupabaseClient.client.postgrest["products"]
                    .select()
                    .decodeList<Product>() // This will now decode into your model class
                _products.postValue(productList)
            } catch (e: Exception) {
                // Handle error
            }
        }
    }
}
