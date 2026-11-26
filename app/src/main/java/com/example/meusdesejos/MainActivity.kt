package com.example.meusdesejos

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.material3.Text
import androidx.compose.runtime.mutableStateListOf
import androidx.compose.runtime.remember
import androidx.lifecycle.viewmodel.compose.viewModel
import androidx.navigation3.runtime.NavEntry
import androidx.navigation3.ui.NavDisplay
import com.example.meusdesejos.ui.composables.ProductDetailPage
import com.example.meusdesejos.ui.composables.ProductListPage
import com.example.meusdesejos.ui.composables.PurchasedPage
import com.example.meusdesejos.ui.theme.MeusDesejosTheme

// ---------- Activity (única do app) ----------

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        enableEdgeToEdge()
        setContent {
            MeusDesejosTheme {
                // um único ViewModel compartilhado pelas 3 telas
                val wishlistViewModel: WishlistViewModel = viewModel()

                // pilha de telas
                val backStack = remember { mutableStateListOf<Any>(AppRoute.ProductList) }
                NavDisplay(
                    backStack = backStack,
                    onBack = { backStack.removeLastOrNull() },
                    entryProvider = { key ->
                        when (key) {
                            is AppRoute.ProductList -> NavEntry(key) {
                                ProductListPage(
                                    viewModel = wishlistViewModel,
                                    onProductClick = { product ->
                                        backStack.add(AppRoute.ProductDetail(product.id))
                                    },
                                    onPurchasedClick = {
                                        backStack.add(AppRoute.Purchased)
                                    }
                                )
                            }

                            is AppRoute.ProductDetail -> NavEntry(key) {
                                ProductDetailPage(
                                    viewModel = wishlistViewModel,
                                    productId = key.id,
                                    onBack = { backStack.removeLastOrNull() }
                                )
                            }

                            is AppRoute.Purchased -> NavEntry(key) {
                                PurchasedPage(
                                    viewModel = wishlistViewModel,
                                    onProductClick = { product ->
                                        backStack.add(AppRoute.ProductDetail(product.id))
                                    },
                                    onBack = { backStack.removeLastOrNull() }
                                )
                            }

                            else -> NavEntry(key) {
                                Text("404 : Página não encontrada")
                            }
                        }
                    }
                )
            }
        }
    }
}

// Rotas (telas) do app
sealed class AppRoute {
    data object ProductList : AppRoute()
    data class ProductDetail(val id: String) : AppRoute()
    data object Purchased : AppRoute()
}
