/*
 * Copyright (C) 2024-2026 Lunaris AOSP
 * SPDX-License-Identifier: Apache-2.0
 */

@file:OptIn(
    androidx.compose.material3.ExperimentalMaterial3Api::class,
    androidx.compose.material3.ExperimentalMaterial3ExpressiveApi::class,
)

package io.chaldeaprjkt.gamespace.ui.components

import androidx.compose.animation.core.FiniteAnimationSpec
import androidx.compose.animation.core.tween
import androidx.compose.foundation.LocalOverscrollFactory
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.ColumnScope
import androidx.compose.foundation.layout.WindowInsets
import androidx.compose.foundation.layout.WindowInsetsSides
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.only
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.safeDrawing
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.layout.windowInsetsPadding
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.ModalBottomSheet
import androidx.compose.material3.MotionScheme
import androidx.compose.material3.SheetState
import androidx.compose.material3.rememberModalBottomSheetState
import androidx.compose.runtime.Composable
import androidx.compose.runtime.CompositionLocalProvider
import androidx.compose.runtime.remember
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.draw.drawBehind
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.unit.dp
import io.chaldeaprjkt.gamespace.ui.theme.ApplySheetCrossWindowBlur
import io.chaldeaprjkt.gamespace.ui.theme.GameSpaceTheme

@Composable
internal fun SettingsModalBottomSheet(
    onDismissRequest: () -> Unit,
    modifier: Modifier = Modifier,
    sheetState: SheetState = rememberModalBottomSheetState(),
    containerColor: Color = Color.Unspecified,
    content: @Composable ColumnScope.() -> Unit,
) {
    val colors = GameSpaceTheme.colors
    val isDark = GameSpaceTheme.isDark
    val blurEnabled = GameSpaceTheme.blurEnabled
    val resolvedContainer = when {
        containerColor != Color.Unspecified -> containerColor
        blurEnabled -> if (isDark) Color(0xFF111318).copy(alpha = 0.78f) else Color(0xFFFFFFFF).copy(alpha = 0.82f)
        else -> colors.surfaceContainerLow
    }
    val scrimColor = when {
        blurEnabled -> if (isDark) Color(0xFF08090C).copy(alpha = 0.36f) else Color(0xFF0F1116).copy(alpha = 0.22f)
        else -> if (isDark) Color(0xFF08090C).copy(alpha = 0.56f) else Color(0xFF0F1116).copy(alpha = 0.36f)
    }
    val topHairline = if (isDark) Color.White.copy(alpha = 0.14f) else Color(0xFF0F1219).copy(alpha = 0.11f)
    val handleColor = if (isDark) Color.White.copy(alpha = 0.26f) else Color(0xFF0F1219).copy(alpha = 0.22f)
    val topSheen = if (blurEnabled) {
        Brush.verticalGradient(
            0f to if (isDark) Color.White.copy(alpha = 0.05f) else Color.White.copy(alpha = 0.32f),
            1f to Color.Transparent,
        )
    } else {
        null
    }

    val contentMotionScheme = MaterialTheme.motionScheme
    val sheetMotionScheme =
        remember(contentMotionScheme) {
            object : MotionScheme by contentMotionScheme {
                override fun <T> defaultSpatialSpec(): FiniteAnimationSpec<T> =
                    tween(durationMillis = 260)
            }
        }
    MaterialTheme(motionScheme = sheetMotionScheme) {
        ModalBottomSheet(
            onDismissRequest = onDismissRequest,
            modifier = modifier.windowInsetsPadding(WindowInsets.safeDrawing.only(WindowInsetsSides.Top)),
            sheetState = sheetState,
            shape = RoundedCornerShape(topStart = 22.dp, topEnd = 22.dp),
            containerColor = resolvedContainer,
            scrimColor = scrimColor,
            dragHandle = {
                Box(
                    modifier = Modifier
                        .fillMaxWidth()
                        .then(if (topSheen != null) Modifier.background(topSheen) else Modifier)
                        .drawBehind {
                            drawLine(
                                color = topHairline,
                                start = Offset(0f, 0.5.dp.toPx()),
                                end = Offset(size.width, 0.5.dp.toPx()),
                                strokeWidth = 1.dp.toPx(),
                            )
                        }
                        .padding(top = 12.dp, bottom = 10.dp),
                    contentAlignment = Alignment.Center,
                ) {
                    Box(
                        modifier = Modifier
                            .width(40.dp)
                            .height(4.dp)
                            .clip(RoundedCornerShape(2.dp))
                            .background(handleColor),
                    )
                }
            },
        ) {
            ApplySheetCrossWindowBlur(isDark = isDark, blurEnabled = blurEnabled)
            CompositionLocalProvider(LocalOverscrollFactory provides null) {
                MaterialTheme(motionScheme = contentMotionScheme) { content() }
            }
        }
    }
}
