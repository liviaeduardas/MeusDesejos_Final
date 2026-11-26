package com.example.meusdesejos.ui.composables

import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Button
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.ElevatedCard
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.material3.TopAppBar
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.alpha
import androidx.compose.ui.draw.clip
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.text.style.TextDecoration
import androidx.compose.ui.unit.dp
import com.example.meusdesejos.WishlistViewModel
import com.example.meusdesejos.formatPrice
import com.example.meusdesejos.models.ErrorState
import com.example.meusdesejos.models.LoadingState
import com.example.meusdesejos.models.Product
import com.example.meusdesejos.models.SuccessState

// ---------- Tela 1: carrega, mostra erro, lista vazia ou a lista ----------
@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun ProductListPage(
    viewModel: WishlistViewModel,
    onProductClick: (Product) -> Unit,
    onPurchasedClick: () -> Unit
) {
    val state = viewModel.productsState
    val isLoading = state is LoadingState

    Scaffold(
        modifier = Modifier.fillMaxSize(),
        topBar = {
            TopAppBar(
                title = { Text("Meus Desejos") },
                actions = {
                    TextButton(onClick = onPurchasedClick) {
                        Text("Comprados (${viewModel.purchasedIds.size})")
                    }
                    // só deixa atualizar se NÃO estiver carregando
                    TextButton(
                        enabled = !isLoading,
                        onClick = { viewModel.loadProducts() }
                    ) {
                        Text("Atualizar")
                    }
                }
            )
        }
    ) { innerPadding ->
        when (state) {
            // estado de erro: mensagem + botão para tentar de novo
            is ErrorState -> {
                Column(
                    Modifier
                        .fillMaxSize()
                        .padding(innerPadding)
                        .padding(24.dp),
                    verticalArrangement = Arrangement.Center,
                    horizontalAlignment = Alignment.CenterHorizontally
                ) {
                    Text(state.message, textAlign = TextAlign.Center)
                    Spacer(Modifier.height(16.dp))
                    Button(onClick = { viewModel.loadProducts() }) {
                        Text("Tentar novamente")
                    }
                }
            }

            // estado de carregamento: bolinha girando
            is LoadingState -> {
                Box(
                    Modifier
                        .fillMaxSize()
                        .padding(innerPadding),
                    contentAlignment = Alignment.Center
                ) {
                    CircularProgressIndicator()
                }
            }

            is SuccessState -> {
                // lista vazia
                if (state.data.isEmpty()) {
                    Box(
                        Modifier
                            .fillMaxSize()
                            .padding(innerPadding),
                        contentAlignment = Alignment.Center
                    ) {
                        Text("Nenhum produto encontrado.")
                    }
                } else {
                    LazyColumn(
                        Modifier
                            .fillMaxSize()
                            .padding(innerPadding)
                    ) {
                        items(state.data, key = { it.id }) { product ->
                            ProductListTile(
                                product = product,
                                isPurchased = viewModel.isPurchased(product.id),
                                onClick = { onProductClick(product) }
                            )
                        }
                    }
                }
            }
        }
    }
}

// ---------- Item da lista ----------
// Se o produto foi comprado: nome riscado, foto em preto e branco e card apagado.
@Composable
fun ProductListTile(product: Product, isPurchased: Boolean, onClick: () -> Unit) {
    ElevatedCard(
        Modifier
            .fillMaxWidth()
            .padding(horizontal = 16.dp, vertical = 6.dp)
            .alpha(if (isPurchased) 0.5f else 1f)
            .clickable { onClick() }
    ) {
        Row(
            Modifier.padding(12.dp),
            verticalAlignment = Alignment.CenterVertically
        ) {
            ProductImage(
                imageUrl = product.imageUrl,
                isPurchased = isPurchased,
                modifier = Modifier
                    .size(72.dp)
                    .clip(RoundedCornerShape(12.dp))
            )
            Spacer(Modifier.width(12.dp))
            Column {
                Text(
                    product.name,
                    fontWeight = FontWeight.Bold,
                    style = MaterialTheme.typography.titleMedium,
                    textDecoration = if (isPurchased) TextDecoration.LineThrough else TextDecoration.None,
                    maxLines = 2
                )
                // marca é opcional (String?)
                product.brand?.let { brand ->
                    Text(brand, style = MaterialTheme.typography.labelMedium)
                }
                Text(
                    formatPrice(product.priceInCents),
                    fontWeight = FontWeight.Bold,
                    color = MaterialTheme.colorScheme.primary
                )
            }
        }
    }
}
