package com.example.meusdesejos.dummyjson

import com.example.meusdesejos.models.Product
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.withContext
import kotlinx.serialization.Serializable
import kotlinx.serialization.json.Json
import java.net.URL
import kotlin.math.roundToInt

// API pública e gratuita (não precisa de chave): https://dummyjson.com
object DummyJson {
    private const val PRODUCTS_URL = "https://dummyjson.com/products?limit=20"

    // A API envia muitos campos que o app não usa, então ignoramos os desconhecidos
    private val json = Json { ignoreUnknownKeys = true }

    // modelos da api (dto)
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
        // converte o modelo da API para o modelo do app
        fun toProduct(): Product {
            val priceInCents = (price * 100).roundToInt()

            // a API só informa a % de desconto; o preço antigo é calculado a partir dela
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

    // ---------- Download dos produtos (JSON) ----------
    // withContext(Dispatchers.IO) roda a chamada de rede fora da thread principal
    suspend fun downloadProducts(): List<Product> = withContext(Dispatchers.IO) {
        val jsonText = URL(PRODUCTS_URL).readText()
        json.decodeFromString<ProductsResponse>(jsonText).products.map { it.toProduct() }
    }
}

// traduz o status de disponibilidade que a API envia em inglês (campo opcional)
private fun translateAvailability(status: String?): String? {
    return when (status) {
        null -> null
        "In Stock" -> "Em estoque"
        "Low Stock" -> "Estoque baixo"
        "Out of Stock" -> "Fora de estoque"
        else -> status
    }
}
