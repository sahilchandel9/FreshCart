package com.sahil.freshcart.model // Don't forget to add the package declaration

data class Order( // Changed from `Order.kt` to Order
    val id: String,
    val total_price: Double,
    val status: String
)
