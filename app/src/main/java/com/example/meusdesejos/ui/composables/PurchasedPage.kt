package com.example.meusdesejos.ui.composables

import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.material3.TopAppBar
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import com.example.meusdesejos.WishlistViewModel
import com.example.meusdesejos.formatPrice
import com.example.meusdesejos.models.Product
import androidx.compose.foundation.lazy.rememberLazyListState

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun PurchasedPage(
    viewModel: WishlistViewModel,
    onProductClick: (Product) -> Unit,
    onBack: () -> Unit
) {
    val purchased = viewModel.purchasedProducts()
    val totalInCents = purchased.sumOf { it.priceInCents }
    val listState = rememberLazyListState()

    Scaffold(
        modifier = Modifier.fillMaxSize(),
        topBar = {
            TopAppBar(
                title = { Text("Itens Comprados") },
                navigationIcon = {
                    TextButton(onClick = onBack) {
                        Text("Voltar")
                    }
                }
            )
        }
    ) { innerPadding ->
        if (purchased.isEmpty()) {
            Box(
                Modifier
                    .fillMaxSize()
                    .padding(innerPadding)
                    .padding(24.dp),
                contentAlignment = Alignment.Center
            ) {
                Text(
                    "Você ainda não marcou nenhum item como comprado.",
                    textAlign = TextAlign.Center
                )
            }
        } else {
            LazyColumn(
                state = listState,
                modifier = Modifier
                    .fillMaxSize()
                    .padding(innerPadding)
                    .verticalScrollbar(listState)
            ) {
                item {
                    Text(
                        "Total gasto: ${formatPrice(totalInCents)}",
                        style = MaterialTheme.typography.titleMedium,
                        fontWeight = FontWeight.Bold,
                        modifier = Modifier.padding(16.dp)
                    )
                }
                items(purchased, key = { it.id }) { product ->
                    ProductListTile(
                        product = product,
                        isPurchased = false,
                        onClick = { onProductClick(product) }
                    )
                }
            }
        }
    }
}
