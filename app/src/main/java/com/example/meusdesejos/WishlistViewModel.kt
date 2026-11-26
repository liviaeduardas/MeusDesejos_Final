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

class WishlistViewModel : ViewModel() {

    var productsState by mutableStateOf<SuspendState<List<Product>>>(LoadingState())
        private set

    var purchasedIds by mutableStateOf<Set<String>>(emptySet())
        private set

    init {
        loadProducts()
    }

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
