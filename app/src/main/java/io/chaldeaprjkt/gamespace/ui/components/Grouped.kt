/*
 * Copyright (C) 2026 LightningOS
 * SPDX-License-Identifier: Apache-2.0
 */
package io.chaldeaprjkt.gamespace.ui.components

import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.Surface
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Shape
import androidx.compose.ui.unit.dp
import io.chaldeaprjkt.gamespace.ui.theme.ExpressiveShapes
import io.chaldeaprjkt.gamespace.ui.theme.GameSpaceTheme

/** Continuous Command card deck: single 1.dp hairline outer frame + inset row dividers. */
@Composable
fun GroupedColumn(
    count: Int,
    modifier: Modifier = Modifier,
    item: @Composable (index: Int, shape: Shape) -> Unit,
) {
    val colors = GameSpaceTheme.colors
    if (count <= 0) return
    Surface(
        modifier = modifier.fillMaxWidth(),
        shape = RoundedCornerShape(16.dp),
        color = colors.surfaceContainerLow,
        border = BorderStroke(1.dp, colors.outlineVariant),
    ) {
        Column(Modifier.fillMaxWidth()) {
            repeat(count) { i ->
                item(i, ExpressiveShapes.grouped(i, count))
                if (i < count - 1) {
                    HorizontalDivider(
                        modifier = Modifier.padding(horizontal = 14.dp),
                        thickness = 1.dp,
                        color = colors.outlineVariant,
                    )
                }
            }
        }
    }
}
