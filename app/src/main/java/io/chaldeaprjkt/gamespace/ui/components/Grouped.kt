/*
 * Copyright (C) 2026 LightningOS
 * SPDX-License-Identifier: Apache-2.0
 */
package io.chaldeaprjkt.gamespace.ui.components

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Shape
import androidx.compose.ui.unit.dp
import io.chaldeaprjkt.gamespace.ui.theme.ExpressiveShapes

/** Connected Material 3 Expressive list: 2.dp gaps, 28.dp outer corners, 6.dp inner corners. */
@Composable
fun GroupedColumn(
    count: Int,
    modifier: Modifier = Modifier,
    item: @Composable (index: Int, shape: Shape) -> Unit,
) {
    Column(modifier, verticalArrangement = Arrangement.spacedBy(2.dp)) {
        repeat(count) { i -> item(i, ExpressiveShapes.grouped(i, count)) }
    }
}
