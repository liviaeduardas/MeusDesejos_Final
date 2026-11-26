package com.example.meusdesejos.ui.composables

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.Badge
import androidx.compose.material3.Button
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
import androidx.compose.ui.draw.clip
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextDecoration
import androidx.compose.ui.unit.dp
import com.example.meusdesejos.WishlistViewModel
import com.example.meusdesejos.formatPrice
import com.example.meusdesejos.ui.theme.GrayDark
import com.example.meusdesejos.ui.theme.GrayLight
import com.example.meusdesejos.ui.theme.GreenDark
import com.example.meusdesejos.ui.theme.GreenLight

// ---------- Tela 2: detalhes do produto ----------
@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun ProductDetailPage(
    viewModel: WishlistViewModel,
    productId: String,
    onBack: () -> Unit
) {
    val product = viewModel.findProduct(productId)
    val isPurchased = viewModel.isPurchased(productId)

    Scaffold(
        modifier = Modifier.fillMaxSize(),
        topBar = {
            TopAppBar(
                title = { Text("Detalhes do Item") },
                navigationIcon = {
                    TextButton(onClick = onBack) {
                        Text("Voltar")
                    }
                }
            )
        }
    ) { innerPadding ->
        if (product == null) {
            Box(
                Modifier
                    .fillMaxSize()
                    .padding(innerPadding),
                contentAlignment = Alignment.Center
            ) {
                Text("Produto não encontrado.")
            }
        } else {
            Column(
                Modifier
                    .fillMaxSize()
                    .padding(innerPadding)
                    .verticalScroll(rememberScrollState())
                    .padding(16.dp)
            ) {
                ProductImage(
                    imageUrl = product.imageUrl,
                    isPurchased = isPurchased,
                    modifier = Modifier
                        .fillMaxWidth()
                        .height(260.dp)
                        .clip(RoundedCornerShape(16.dp))
                )
                Spacer(Modifier.height(16.dp))

                ElevatedCard(Modifier.fillMaxWidth()) {
                    Column(Modifier.padding(16.dp)) {
                        // campos opcionais: só aparecem quando existem (não são nulos)
                        product.brand?.let { brand ->
                            Badge { Text(brand) }
                            Spacer(Modifier.height(8.dp))
                        }

                        Text(
                            product.name,
                            style = MaterialTheme.typography.headlineSmall,
                            fontWeight = FontWeight.Bold
                        )
                        Spacer(Modifier.height(8.dp))

                        Row(verticalAlignment = Alignment.CenterVertically) {
                            Text(
                                formatPrice(product.priceInCents),
                                style = MaterialTheme.typography.titleLarge,
                                fontWeight = FontWeight.Bold,
                                color = MaterialTheme.colorScheme.primary
                            )
                            product.oldPriceInCents?.let { oldPrice ->
                                Spacer(Modifier.width(8.dp))
                                Text(
                                    formatPrice(oldPrice),
                                    textDecoration = TextDecoration.LineThrough,
                                    color = GrayDark
                                )
                            }
                        }

                        product.category?.let { category ->
                            Spacer(Modifier.height(8.dp))
                            Text("Categoria: $category")
                        }
                        product.availability?.let { availability ->
                            Spacer(Modifier.height(4.dp))
                            Text(availability)
                        }
                        product.description?.let { description ->
                            Spacer(Modifier.height(12.dp))
                            Text(description)
                        }
                    }
                }
                Spacer(Modifier.height(16.dp))

                // Status do desejo + botão de ação
                ElevatedCard(Modifier.fillMaxWidth()) {
                    Column(Modifier.padding(16.dp)) {
                        Row(
                            Modifier.fillMaxWidth(),
                            horizontalArrangement = Arrangement.SpaceBetween,
                            verticalAlignment = Alignment.CenterVertically
                        ) {
                            Text("Status do Desejo", fontWeight = FontWeight.Bold)
                            if (isPurchased) {
                                Badge(containerColor = GreenLight, contentColor = GreenDark) {
                                    Text("COMPRADO")
                                }
                            } else {
                                Badge(containerColor = GrayLight, contentColor = GrayDark) {
                                    Text("PENDENTE")
                                }
                            }
                        }
                        Spacer(Modifier.height(12.dp))
                        Button(
                            enabled = !isPurchased,
                            onClick = { viewModel.markAsPurchased(product.id) },
                            modifier = Modifier.fillMaxWidth()
                        ) {
                            Text(if (isPurchased) "Comprado ✓" else "Marcar como Comprado")
                        }
                    }
                }
            }
        }
    }
}
