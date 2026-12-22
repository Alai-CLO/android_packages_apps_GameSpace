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
import androidx.compose.material3.dynamicDarkColorScheme
import androidx.compose.material3.dynamicLightColorScheme
import androidx.compose.runtime.Composable
import androidx.compose.runtime.CompositionLocalProvider
import androidx.compose.runtime.SideEffect
import androidx.compose.runtime.staticCompositionLocalOf
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.platform.LocalView
import androidx.core.view.WindowCompat

val LocalGameSpaceColors = staticCompositionLocalOf { darkGameColors }
val LocalGameSpaceDark = staticCompositionLocalOf { true }
val LocalGameSpaceFrostedGlass = staticCompositionLocalOf { true }

@Composable
fun GameSpaceTheme(
    themeMode: GameSpaceThemeMode = GameSpaceThemeMode.SYSTEM,
    frostedGlass: Boolean = false,
    applySystemBars: Boolean = true,
    content: @Composable () -> Unit,
) {
    val context = LocalContext.current
    val systemDark = isSystemInDarkTheme()
    val isDark = when (themeMode) {
        GameSpaceThemeMode.LIGHT -> false
        GameSpaceThemeMode.DARK, GameSpaceThemeMode.AMOLED -> true
        GameSpaceThemeMode.SYSTEM -> systemDark
    }

    val colorScheme = when (themeMode) {
        GameSpaceThemeMode.SYSTEM ->
            if (isDark) dynamicDarkColorScheme(context) else dynamicLightColorScheme(context)
        GameSpaceThemeMode.LIGHT -> lightGameColors.toMaterialColorScheme(false)
        GameSpaceThemeMode.DARK -> darkGameColors.toMaterialColorScheme(true)
        GameSpaceThemeMode.AMOLED -> amoledGameColors.toMaterialColorScheme(true)
    }

    val colors = when (themeMode) {
        GameSpaceThemeMode.SYSTEM -> colorScheme.toGameSpaceColors()
        GameSpaceThemeMode.LIGHT -> lightGameColors
        GameSpaceThemeMode.DARK -> darkGameColors
        GameSpaceThemeMode.AMOLED -> amoledGameColors
    }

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
    ) {
        MaterialExpressiveTheme(
            colorScheme = colorScheme,
            shapes = GameSpaceShapes,
            typography = GameSpaceTypography,
            motionScheme = MotionScheme.expressive(),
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
}

private tailrec fun Context.findActivity(): Activity? = when (this) {
    is Activity -> this
    is ContextWrapper -> baseContext.findActivity()
    else -> null
}
