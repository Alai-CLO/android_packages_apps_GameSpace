/*
 * Copyright (C) 2026 LightningOS
 * SPDX-License-Identifier: Apache-2.0
 */
package io.chaldeaprjkt.gamespace.ui.theme

import android.view.WindowManager
import androidx.compose.animation.animateColorAsState
import androidx.compose.animation.core.tween
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.runtime.Composable
import androidx.compose.runtime.DisposableEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.Shape
import androidx.compose.ui.graphics.lerp
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.platform.LocalDensity
import androidx.compose.ui.platform.LocalView
import androidx.compose.ui.unit.dp
import androidx.compose.ui.window.DialogWindowProvider
import java.util.function.Consumer

enum class GlassTier {
    SUBTLE,
    CARD,
    OVERLAY,
}

@Composable
fun rememberCrossWindowBlurEnabled(): Boolean {
    val context = LocalContext.current
    val wm = remember(context) { context.getSystemService(WindowManager::class.java) }
    var enabled by remember(wm) { mutableStateOf(wm?.isCrossWindowBlurEnabled == true) }
    DisposableEffect(wm) {
        if (wm == null) return@DisposableEffect onDispose {}
        val listener = Consumer<Boolean> { enabled = it }
        wm.addCrossWindowBlurEnabledListener(context.mainExecutor, listener)
        enabled = wm.isCrossWindowBlurEnabled
        onDispose { wm.removeCrossWindowBlurEnabledListener(listener) }
    }
    return enabled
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
            GlassTier.SUBTLE -> Color(0xFF111318)
            GlassTier.CARD -> Color(0xFF111318)
            GlassTier.OVERLAY -> Color(0xFF0D0F14)
        }
    } else {
        Color(0xFFFFFFFF)
    }
    val tinted = if (accentHint != null) lerp(base, accentHint, 0.05f) else base
    val baseAlpha = when (tier) {
        GlassTier.SUBTLE -> if (isDark) 0.78f else 0.84f
        GlassTier.CARD -> if (isDark) 0.76f else 0.82f
        GlassTier.OVERLAY -> if (isDark) 0.72f else 0.80f
    }
    val alpha = (baseAlpha + 0.06f * clamped).coerceIn(0.68f, 0.92f)
    return tinted.copy(alpha = alpha)
}

fun glassBorderBrush(isDark: Boolean, intensity: Float = 1f): Brush {
    val k = intensity.coerceIn(0f, 1.2f)
    val color = if (isDark) {
        Color.White.copy(alpha = (0.12f * k).coerceAtMost(0.16f))
    } else {
        Color(0xFF0F1219).copy(alpha = (0.10f * k).coerceAtMost(0.14f))
    }
    return Brush.verticalGradient(listOf(color, color.copy(alpha = color.alpha * 0.75f)))
}

fun glassSheenBrush(isDark: Boolean): Brush = if (isDark) {
    Brush.verticalGradient(
        0f to Color.White.copy(alpha = 0.05f),
        0.18f to Color.Transparent,
        1f to Color.Transparent,
    )
} else {
    Brush.verticalGradient(
        0f to Color.White.copy(alpha = 0.35f),
        0.18f to Color.Transparent,
        1f to Color.Transparent,
    )
}

@Composable
fun ApplySheetCrossWindowBlur(
    isDark: Boolean,
    blurEnabled: Boolean = GameSpaceTheme.blurEnabled,
) {
    val view = LocalView.current
    val density = LocalDensity.current
    val blurRadiusPx = remember(density) { with(density) { 14.dp.roundToPx().coerceIn(24, 56) } }
    DisposableEffect(view, isDark, blurEnabled, blurRadiusPx) {
        val window = (view.parent as? DialogWindowProvider)?.window ?: return@DisposableEffect onDispose {}
        val params = window.attributes
        val hadBlurFlag = (params.flags and WindowManager.LayoutParams.FLAG_BLUR_BEHIND) != 0
        val prevRadius = params.blurBehindRadius
        val prevDim = params.dimAmount
        if (blurEnabled) {
            window.addFlags(WindowManager.LayoutParams.FLAG_BLUR_BEHIND)
            window.attributes = window.attributes.apply {
                blurBehindRadius = blurRadiusPx
                dimAmount = if (isDark) 0.40f else 0.24f
            }
        } else {
            window.clearFlags(WindowManager.LayoutParams.FLAG_BLUR_BEHIND)
            window.attributes = window.attributes.apply {
                blurBehindRadius = 0
                dimAmount = if (isDark) 0.56f else 0.36f
            }
        }
        onDispose {
            val restore = window.attributes
            if (hadBlurFlag) {
                window.addFlags(WindowManager.LayoutParams.FLAG_BLUR_BEHIND)
            } else {
                window.clearFlags(WindowManager.LayoutParams.FLAG_BLUR_BEHIND)
            }
            restore.blurBehindRadius = prevRadius
            restore.dimAmount = prevDim
            window.attributes = restore
        }
    }
}

@Composable
fun Modifier.gameSpaceGlass(
    shape: Shape,
    colors: GameSpaceColors = GameSpaceTheme.colors,
    isDark: Boolean = GameSpaceTheme.isDark,
    enabled: Boolean = GameSpaceTheme.frostedGlass && GameSpaceTheme.blurEnabled,
    fallbackColor: Color = colors.surfaceContainerLow,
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
        animationSpec = tween(180),
        label = "glassFill",
    )
    val base = this
        .clip(shape)
        .background(fill, shape)
    return if (enabled) {
        base
            .background(glassSheenBrush(isDark), shape)
            .border(1.dp, glassBorderBrush(isDark), shape)
    } else {
        base.border(1.dp, colors.outlineVariant, shape)
    }
}
