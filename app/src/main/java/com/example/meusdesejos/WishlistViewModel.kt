package com.example.meusdesejos

import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.setValue
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.meusdesejos.dummyjson.DummyJson
import com.example.meusdesejos.models.ErrorState
import com.example.meusdesejos.models.LoadingState
import com.example.meusdesejos.models.Product
import com.example.meusdesejos.models.SuccessState
import com.example.meusdesejos.models.SuspendState
import kotlinx.coroutines.launch

// O ViewModel guarda o estado das telas e responde às ações do usuário.
// Ele sobrevive a rotações de tela, então a lista não é baixada de novo à toa.
class WishlistViewModel : ViewModel() {

    // estado da lista de produtos: carregando, erro ou sucesso
    var productsState by mutableStateOf<SuspendState<List<Product>>>(LoadingState())
        private set

    // ids dos produtos que o usuário marcou como comprados
    var purchasedIds by mutableStateOf<Set<String>>(emptySet())
        private set

    init {
        loadProducts()
    }

    // Operação assíncrona: baixa os produtos da API usando uma coroutine
    fun loadProducts() {
        viewModelScope.launch {
            productsState = LoadingState()
            productsState = try {
                SuccessState(data = DummyJson.downloadProducts())
            } catch (_: Exception) {
                ErrorState(message = "Não foi possível carregar os produtos. Verifique sua internet.")
            }
        }
    }

    // ação do usuário: marcar um produto como comprado
    fun markAsPurchased(productId: String) {
        purchasedIds = purchasedIds + productId
    }

    fun isPurchased(productId: String): Boolean = productId in purchasedIds

    fun findProduct(productId: String): Product? {
        val state = productsState
        return if (state is SuccessState) state.data.find { it.id == productId } else null
    }

    fun purchasedProducts(): List<Product> {
        val state = productsState
        return if (state is SuccessState) state.data.filter { it.id in purchasedIds } else emptyList()
    }
}
