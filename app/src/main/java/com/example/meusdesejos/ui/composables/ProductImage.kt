package com.example.meusdesejos.ui.composables

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Box
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.ColorFilter
import androidx.compose.ui.graphics.ColorMatrix
import androidx.compose.ui.layout.ContentScale
import coil3.compose.AsyncImage

// Foto do produto. A URL é opcional (String?): sem URL, mostramos um quadro "Sem foto".
// Se o item foi comprado, a foto fica em preto e branco.
@Composable
fun ProductImage(imageUrl: String?, isPurchased: Boolean, modifier: Modifier = Modifier) {
    if (imageUrl == null) {
        Box(
            modifier.background(MaterialTheme.colorScheme.primaryContainer),
            contentAlignment = Alignment.Center
        ) {
            Text("Sem foto")
        }
    } else {
        val grayFilter = if (isPurchased) {
            ColorFilter.colorMatrix(ColorMatrix().apply { setToSaturation(0f) })
        } else {
            null
        }
        AsyncImage(
            model = imageUrl,
            contentDescription = null,
            modifier = modifier,
            contentScale = ContentScale.Crop,
            colorFilter = grayFilter
        )
    }
}
