package com.win11.desktop.components

import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.width
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.Dp
import androidx.compose.ui.unit.dp

@Composable
fun FlowColumnLayout(
    items: List<@Composable () -> Unit>,
    itemHeight: Dp,
    itemSpacing: Dp,
    columnSpacing: Dp,
    availableHeight: Dp,
    modifier: Modifier = Modifier
) {
    val totalItemHeight = itemHeight + itemSpacing
    val maxPerColumn = if (totalItemHeight > 0.dp) {
        ((availableHeight + itemSpacing) / totalItemHeight).toInt().coerceAtLeast(1)
    } else {
        items.size
    }

    val columns = items.chunked(maxPerColumn)

    Row(modifier = modifier) {
        columns.forEachIndexed { colIndex, columnItems ->
            if (colIndex > 0) {
                Spacer(modifier = Modifier.width(columnSpacing))
            }
            Column {
                columnItems.forEachIndexed { itemIndex, item ->
                    if (itemIndex > 0) {
                        Spacer(modifier = Modifier.height(itemSpacing))
                    }
                    item()
                }
            }
        }
    }
}
