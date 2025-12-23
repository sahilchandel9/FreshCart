package com.sahil.freshcart.model

import kotlinx.serialization.Serializable

@Serializable
data class Product(
    val id: Int,             // Assuming 'id' is an integer in your DB
    val name: String,        // Assuming you have a 'name' column
    val price: Double,       // Assuming you have a 'price' column
    val description: String? = null,
    val imageUrl: String? = null
)
