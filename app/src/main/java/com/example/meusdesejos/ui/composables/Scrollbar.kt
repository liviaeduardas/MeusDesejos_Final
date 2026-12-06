package com.example.meusdesejos.ui.composables

import androidx.compose.foundation.ScrollState
import androidx.compose.foundation.lazy.LazyListState
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.drawWithContent
import androidx.compose.ui.geometry.CornerRadius
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.geometry.Size
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.unit.Dp
import androidx.compose.ui.unit.dp

private val scrollbarColor = Color.Gray.copy(alpha = 0.6f)

fun Modifier.verticalScrollbar(
    state: LazyListState,
    width: Dp = 4.dp
): Modifier = drawWithContent {
    drawContent()
    val totalItems = state.layoutInfo.totalItemsCount
    val visibleItems = state.layoutInfo.visibleItemsInfo

    if (visibleItems.isNotEmpty() && visibleItems.size < totalItems) {
        val barWidth = width.toPx()
        val barHeight = size.height * visibleItems.size / totalItems
        val barTop = size.height * visibleItems.first().index / totalItems
        drawRoundRect(
            color = scrollbarColor,
            topLeft = Offset(size.width - barWidth, barTop),
            size = Size(barWidth, barHeight),
            cornerRadius = CornerRadius(barWidth / 2)
        )
    }
}

fun Modifier.verticalScrollbar(
    state: ScrollState,
    width: Dp = 4.dp
): Modifier = drawWithContent {
    drawContent()
   
    if (state.maxValue > 0) {
        val barWidth = width.toPx()
        val viewportHeight = size.height
        val contentHeight = viewportHeight + state.maxValue
        val barHeight = viewportHeight * viewportHeight / contentHeight
        val barTop = state.value * viewportHeight / contentHeight
        drawRoundRect(
            color = scrollbarColor,
            topLeft = Offset(size.width - barWidth, barTop),
            size = Size(barWidth, barHeight),
            cornerRadius = CornerRadius(barWidth / 2)
        )
    }
}
