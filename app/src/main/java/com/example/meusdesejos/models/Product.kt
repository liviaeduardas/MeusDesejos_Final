package com.example.meusdesejos.models

// Modelo do app (imutável). Campos com "?" são opcionais: a API nem sempre envia.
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
