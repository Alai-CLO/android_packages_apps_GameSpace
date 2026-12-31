/*
 * Copyright (C) 2026 LightningOS
 * SPDX-License-Identifier: Apache-2.0
 */
package io.chaldeaprjkt.gamespace.ui.theme

import android.view.WindowManager
import androidx.compose.foundation.border
import androidx.compose.runtime.Composable
import androidx.compose.runtime.DisposableEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.Shape
import androidx.compose.ui.graphics.lerp
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.platform.LocalDensity
import androidx.compose.ui.platform.LocalView
import androidx.compose.ui.unit.dp
import androidx.compose.ui.window.DialogWindowProvider
import com.android.axion.blur.AxBlurRim
import com.android.axion.blur.AxBlurSurfaceDefaults
import com.android.axion.blur.LocalAxBlurEnabled
import com.android.axion.blur.axBlurBackground
import com.android.axion.blur.rememberAxBlurEnabled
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
    enabled: Boolean = true,
    fallbackColor: Color = colors.surfaceContainerLow,
    accentHint: Color? = null,
    scrollFactor: Float = 0f,
    tier: GlassTier = GlassTier.CARD,
): Modifier {
    val baseTint = if (accentHint != null) lerp(fallbackColor, accentHint, 0.05f) else fallbackColor
    val tintColor = AxBlurSurfaceDefaults.tintColor(baseTint)
    val blurActive = enabled && LocalAxBlurEnabled.current && rememberAxBlurEnabled()
    val base = this
        .clip(shape)
        .axBlurBackground(
            enabled = enabled,
            fallbackColor = fallbackColor,
            tintColor = tintColor,
            shape = shape,
            rim = AxBlurRim.None,
        )
    return if (blurActive) base else base.border(1.dp, colors.outlineVariant, shape)
}
