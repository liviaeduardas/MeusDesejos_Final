package com.example.meusdesejos.dummyjson

import com.example.meusdesejos.models.Product
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.withContext
import kotlinx.serialization.Serializable
import kotlinx.serialization.json.Json
import java.net.URL
import kotlin.math.roundToInt

object DummyJson {
    private const val PRODUCTS_URL = "https://dummyjson.com/products?limit=20"

    private val json = Json { ignoreUnknownKeys = true }

    @Serializable
    data class ProductsResponse(
        val products: List<ProductDto>
    )

    @Serializable
    data class ProductDto(
        val id: Int,
        val title: String,
        val price: Double,
        val description: String? = null,
        val category: String? = null,
        val discountPercentage: Double? = null,
        val brand: String? = null,
        val availabilityStatus: String? = null,
        val thumbnail: String? = null
    ) {
        fun toProduct(): Product {
            val priceInCents = (price * 100).roundToInt()

            val oldPriceInCents = if (discountPercentage != null && discountPercentage > 0.0 && discountPercentage < 100.0) {
                (price * 100 / (1 - discountPercentage / 100)).roundToInt()
            } else {
                null
            }

            return Product(
                id = id.toString(),
                name = title,
                priceInCents = priceInCents,
                oldPriceInCents = oldPriceInCents,
                brand = brand,
                category = category,
                description = description,
                availability = translateAvailability(availabilityStatus),
                imageUrl = thumbnail
            )
        }
    }

    suspend fun downloadProducts(): List<Product> = withContext(Dispatchers.IO) {
        val jsonText = URL(PRODUCTS_URL).readText()
        json.decodeFromString<ProductsResponse>(jsonText).products.map { it.toProduct() }
    }
}

private fun translateAvailability(status: String?): String? {
    return when (status) {
        null -> null
        "In Stock" -> "Em estoque"
        "Low Stock" -> "Estoque baixo"
        "Out of Stock" -> "Fora de estoque"
        else -> status
    }
}
