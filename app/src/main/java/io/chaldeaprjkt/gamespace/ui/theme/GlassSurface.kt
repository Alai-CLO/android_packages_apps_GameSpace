/*
 * Copyright (C) 2026 LightningOS
 * SPDX-License-Identifier: Apache-2.0
 */
package io.chaldeaprjkt.gamespace.ui.theme

import androidx.compose.animation.animateColorAsState
import androidx.compose.animation.core.animateFloatAsState
import androidx.compose.animation.core.tween
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.Shape
import androidx.compose.ui.graphics.lerp
import androidx.compose.ui.unit.dp

enum class GlassTier {
    SUBTLE,
    CARD,
    OVERLAY,
}

fun glassFillColor(
    colors: GameSpaceColors,
    isDark: Boolean,
    scrollFactor: Float = 0f,
    accentHint: Color? = null,
    tier: GlassTier = GlassTier.CARD,
): Color {
    val clamped = scrollFactor.coerceIn(0f, 1f)
    val base = if (isDark) {
        when (tier) {
            GlassTier.SUBTLE -> lerp(Color(0xFF16171E), colors.surfaceContainer, 0.25f)
            GlassTier.CARD -> lerp(Color(0xFF1B1D25), colors.surfaceContainerHigh, 0.28f)
            GlassTier.OVERLAY -> lerp(Color(0xFF20222B), colors.surfaceContainerHighest, 0.30f)
        }
    } else {
        when (tier) {
            GlassTier.SUBTLE -> lerp(Color.White, colors.surfaceContainer, 0.14f)
            GlassTier.CARD -> lerp(Color.White, colors.surfaceContainerHigh, 0.12f)
            GlassTier.OVERLAY -> lerp(Color.White, colors.surfaceContainerHighest, 0.16f)
        }
    }
    val tinted = if (accentHint != null) lerp(base, accentHint, 0.08f) else base
    val baseAlpha = when (tier) {
        GlassTier.SUBTLE -> if (isDark) 0.72f else 0.78f
        GlassTier.CARD -> if (isDark) 0.78f else 0.84f
        GlassTier.OVERLAY -> if (isDark) 0.86f else 0.90f
    }
    val alpha = (baseAlpha + 0.06f * clamped).coerceIn(0.65f, 0.94f)
    return tinted.copy(alpha = alpha)
}

fun glassBorderBrush(isDark: Boolean, intensity: Float = 1f): Brush {
    val k = intensity.coerceIn(0f, 1.5f)
    return if (isDark) {
        Brush.verticalGradient(
            0f to Color.White.copy(alpha = (0.34f * k).coerceAtMost(0.48f)),
            0.35f to Color.White.copy(alpha = (0.12f * k).coerceAtMost(0.22f)),
            1f to Color.White.copy(alpha = 0.04f * k),
        )
    } else {
        Brush.verticalGradient(
            0f to Color.White.copy(alpha = (0.94f * k).coerceAtMost(0.98f)),
            0.4f to Color.White.copy(alpha = (0.38f * k).coerceAtMost(0.52f)),
            1f to Color.Black.copy(alpha = (0.08f * k).coerceAtMost(0.14f)),
        )
    }
}

fun glassSheenBrush(isDark: Boolean): Brush = if (isDark) {
    Brush.linearGradient(
        listOf(
            Color.White.copy(alpha = 0.08f),
            Color.Transparent,
            Color.Black.copy(alpha = 0.06f),
        ),
    )
} else {
    Brush.linearGradient(
        listOf(
            Color.White.copy(alpha = 0.28f),
            Color.White.copy(alpha = 0.04f),
            Color.Transparent,
        ),
    )
}

@Composable
fun Modifier.gameSpaceGlass(
    shape: Shape,
    colors: GameSpaceColors = GameSpaceTheme.colors,
    isDark: Boolean = GameSpaceTheme.isDark,
    enabled: Boolean = GameSpaceTheme.frostedGlass,
    fallbackColor: Color = colors.surfaceContainer,
    accentHint: Color? = null,
    scrollFactor: Float = 0f,
    tier: GlassTier = GlassTier.CARD,
): Modifier {
    val targetFill = if (enabled) {
        glassFillColor(colors, isDark, scrollFactor, accentHint, tier)
    } else {
        fallbackColor
    }
    val fill by animateColorAsState(
        targetValue = targetFill,
        animationSpec = tween(200),
        label = "glassFill",
    )
    val borderIntensity by animateFloatAsState(
        targetValue = if (enabled) 1f + 0.12f * scrollFactor.coerceIn(0f, 1f) else 0f,
        animationSpec = tween(200),
        label = "glassBorder",
    )
    val base = this
        .clip(shape)
        .background(fill, shape)
    return if (borderIntensity > 0.01f) {
        base
            .background(glassSheenBrush(isDark), shape)
            .border(1.dp, glassBorderBrush(isDark, borderIntensity), shape)
    } else {
        base
    }
}
