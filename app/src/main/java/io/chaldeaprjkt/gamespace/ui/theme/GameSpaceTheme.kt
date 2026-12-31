/*
 * Copyright (C) 2024-2026 Lunaris AOSP
 * SPDX-License-Identifier: Apache-2.0
 */
@file:OptIn(androidx.compose.material3.ExperimentalMaterial3ExpressiveApi::class)

package io.chaldeaprjkt.gamespace.ui.theme

import android.app.Activity
import android.content.Context
import android.content.ContextWrapper
import androidx.compose.foundation.isSystemInDarkTheme
import androidx.compose.material3.LocalContentColor
import androidx.compose.material3.MaterialExpressiveTheme
import androidx.compose.material3.MotionScheme
import androidx.compose.runtime.Composable
import androidx.compose.runtime.CompositionLocalProvider
import androidx.compose.runtime.SideEffect
import androidx.compose.runtime.staticCompositionLocalOf
import androidx.compose.ui.platform.LocalView
import androidx.core.view.WindowCompat

val LocalGameSpaceColors = staticCompositionLocalOf { darkGameColors }
val LocalGameSpaceDark = staticCompositionLocalOf { true }
val LocalGameSpaceFrostedGlass = staticCompositionLocalOf { true }
val LocalGameSpaceBlurEnabled = staticCompositionLocalOf { false }

@Composable
fun GameSpaceTheme(
    themeMode: GameSpaceThemeMode = GameSpaceThemeMode.SYSTEM,
    frostedGlass: Boolean = false,
    applySystemBars: Boolean = true,
    content: @Composable () -> Unit,
) {
    val systemDark = isSystemInDarkTheme()
    val isDark = when (themeMode) {
        GameSpaceThemeMode.LIGHT -> false
        GameSpaceThemeMode.DARK, GameSpaceThemeMode.AMOLED -> true
        GameSpaceThemeMode.SYSTEM -> systemDark
    }

    val colors = when (themeMode) {
        GameSpaceThemeMode.LIGHT -> lightGameColors
        GameSpaceThemeMode.DARK -> darkGameColors
        GameSpaceThemeMode.AMOLED -> amoledGameColors
        GameSpaceThemeMode.SYSTEM -> if (isDark) darkGameColors else lightGameColors
    }
    val colorScheme = colors.toMaterialColorScheme(isDark)
    val blurEnabled = rememberCrossWindowBlurEnabled()

    val view = LocalView.current
    if (applySystemBars && !view.isInEditMode) {
        val activity = view.context.findActivity()
        if (activity != null) {
            SideEffect {
                val controller = WindowCompat.getInsetsController(activity.window, view)
                controller.isAppearanceLightStatusBars = !isDark
                controller.isAppearanceLightNavigationBars = !isDark
            }
        }
    }

    CompositionLocalProvider(
        LocalGameSpaceColors provides colors,
        LocalGameSpaceDark provides isDark,
        LocalGameSpaceFrostedGlass provides frostedGlass,
        LocalGameSpaceBlurEnabled provides blurEnabled,
    ) {
        MaterialExpressiveTheme(
            colorScheme = colorScheme,
            shapes = GameSpaceShapes,
            typography = GameSpaceTypography,
            motionScheme = MotionScheme.standard(),
        ) {
            CompositionLocalProvider(
                LocalContentColor provides colors.onSurface,
                content = content,
            )
        }
    }
}

object GameSpaceTheme {
    val colors: GameSpaceColors
        @Composable get() = LocalGameSpaceColors.current
    val isDark: Boolean
        @Composable get() = LocalGameSpaceDark.current
    val frostedGlass: Boolean
        @Composable get() = LocalGameSpaceFrostedGlass.current
    val blurEnabled: Boolean
        @Composable get() = LocalGameSpaceBlurEnabled.current
}

private tailrec fun Context.findActivity(): Activity? = when (this) {
    is Activity -> this
    is ContextWrapper -> baseContext.findActivity()
    else -> null
}
