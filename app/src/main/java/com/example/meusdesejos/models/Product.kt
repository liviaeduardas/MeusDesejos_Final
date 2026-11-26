package com.example.meusdesejos.models

data class Product(
    val id: String,
    val name: String,
    val priceInCents: Int,
    val oldPriceInCents: Int?,
    val brand: String?,
    val category: String?,
    val description: String?,
    val availability: String?,
    val imageUrl: String?
)
