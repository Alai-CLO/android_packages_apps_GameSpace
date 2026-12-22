/*
 * Copyright (C) 2026 LightningOS
 * SPDX-License-Identifier: Apache-2.0
 */
package io.chaldeaprjkt.gamespace.ui.theme

import androidx.compose.material3.ColorScheme
import androidx.compose.material3.darkColorScheme
import androidx.compose.material3.lightColorScheme
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.luminance

enum class GameSpaceThemeMode(val storageKey: String) {
    SYSTEM("system"),
    DARK("dark"),
    AMOLED("amoled"),
    LIGHT("light");

    companion object {
        fun fromKey(key: String?): GameSpaceThemeMode =
            entries.firstOrNull { it.storageKey == key } ?: SYSTEM
    }
}

data class GameSpaceColors(
    val surface: Color,
    val surfaceContainerLowest: Color,
    val surfaceContainerLow: Color,
    val surfaceContainer: Color,
    val surfaceContainerHigh: Color,
    val surfaceContainerHighest: Color,
    val surfaceBright: Color,
    val onSurface: Color,
    val onSurfaceVariant: Color,
    val primary: Color,
    val onPrimary: Color,
    val primaryContainer: Color,
    val onPrimaryContainer: Color,
    val secondary: Color,
    val onSecondary: Color,
    val secondaryContainer: Color,
    val onSecondaryContainer: Color,
    val tertiary: Color,
    val onTertiary: Color,
    val tertiaryContainer: Color,
    val onTertiaryContainer: Color,
    val error: Color,
    val onError: Color,
    val errorContainer: Color,
    val onErrorContainer: Color,
    val outline: Color,
    val outlineVariant: Color,
)

val lightGameColors = GameSpaceColors(
    surface = Color(0xFFF7F9FC),
    surfaceContainerLowest = Color(0xFFFFFFFF),
    surfaceContainerLow = Color(0xFFEFF3F8),
    surfaceContainer = Color(0xFFE7ECF4),
    surfaceContainerHigh = Color(0xFFDFE6F0),
    surfaceContainerHighest = Color(0xFFD5DEE9),
    surfaceBright = Color(0xFFFFFFFF),
    onSurface = Color(0xFF0F172A),
    onSurfaceVariant = Color(0xFF475569),
    primary = Color(0xFF006874),
    onPrimary = Color(0xFFFFFFFF),
    primaryContainer = Color(0xFFB4EEF5),
    onPrimaryContainer = Color(0xFF002024),
    secondary = Color(0xFF285B8E),
    onSecondary = Color(0xFFFFFFFF),
    secondaryContainer = Color(0xFFD6E6FA),
    onSecondaryContainer = Color(0xFF0C243E),
    tertiary = Color(0xFF146C53),
    onTertiary = Color(0xFFFFFFFF),
    tertiaryContainer = Color(0xFFC2F3E1),
    onTertiaryContainer = Color(0xFF02261C),
    error = Color(0xFFBA1A1A),
    onError = Color(0xFFFFFFFF),
    errorContainer = Color(0xFFFFDAD6),
    onErrorContainer = Color(0xFF410002),
    outline = Color(0xFF747E8C),
    outlineVariant = Color(0xFFC4CDD8),
)

val darkGameColors = GameSpaceColors(
    surface = Color(0xFF0E1117),
    surfaceContainerLowest = Color(0xFF090C10),
    surfaceContainerLow = Color(0xFF151922),
    surfaceContainer = Color(0xFF1A1F2B),
    surfaceContainerHigh = Color(0xFF222836),
    surfaceContainerHighest = Color(0xFF2C3344),
    surfaceBright = Color(0xFF202634),
    onSurface = Color(0xFFF1F5F9),
    onSurfaceVariant = Color(0xFF94A3B8),
    primary = Color(0xFF5CE1E6),
    onPrimary = Color(0xFF002B30),
    primaryContainer = Color(0xFF123C47),
    onPrimaryContainer = Color(0xFFB8F6FA),
    secondary = Color(0xFF93C5FD),
    onSecondary = Color(0xFF0A2540),
    secondaryContainer = Color(0xFF1E2D45),
    onSecondaryContainer = Color(0xFFD6E8FF),
    tertiary = Color(0xFF86EFAC),
    onTertiary = Color(0xFF052E16),
    tertiaryContainer = Color(0xFF143A2C),
    onTertiaryContainer = Color(0xFFC6FCEC),
    error = Color(0xFFFFB4AB),
    onError = Color(0xFF690005),
    errorContainer = Color(0xFF7A1C1C),
    onErrorContainer = Color(0xFFFFDAD6),
    outline = Color(0xFF525D70),
    outlineVariant = Color(0xFF333B4C),
)

val amoledGameColors = GameSpaceColors(
    surface = Color(0xFF000000),
    surfaceContainerLowest = Color(0xFF000000),
    surfaceContainerLow = Color(0xFF0A0D12),
    surfaceContainer = Color(0xFF10141D),
    surfaceContainerHigh = Color(0xFF181E2B),
    surfaceContainerHighest = Color(0xFF222A3B),
    surfaceBright = Color(0xFF151B26),
    onSurface = Color(0xFFF1F5F9),
    onSurfaceVariant = Color(0xFF94A3B8),
    primary = Color(0xFF5CE1E6),
    onPrimary = Color(0xFF002B30),
    primaryContainer = Color(0xFF0F3540),
    onPrimaryContainer = Color(0xFFB8F6FA),
    secondary = Color(0xFF93C5FD),
    onSecondary = Color(0xFF0A2540),
    secondaryContainer = Color(0xFF19273D),
    onSecondaryContainer = Color(0xFFD6E8FF),
    tertiary = Color(0xFF86EFAC),
    onTertiary = Color(0xFF052E16),
    tertiaryContainer = Color(0xFF103326),
    onTertiaryContainer = Color(0xFFC6FCEC),
    error = Color(0xFFFFB4AB),
    onError = Color(0xFF690005),
    errorContainer = Color(0xFF6E1717),
    onErrorContainer = Color(0xFFFFDAD6),
    outline = Color(0xFF3A4354),
    outlineVariant = Color(0xFF232936),
)

fun ColorScheme.toGameSpaceColors(): GameSpaceColors = GameSpaceColors(
    surface = surface,
    surfaceContainerLowest = surfaceContainerLowest,
    surfaceContainerLow = surfaceContainerLow,
    surfaceContainer = surfaceContainer,
    surfaceContainerHigh = surfaceContainerHigh,
    surfaceContainerHighest = surfaceContainerHighest,
    surfaceBright = surfaceBright,
    onSurface = onSurface,
    onSurfaceVariant = onSurfaceVariant,
    primary = primary,
    onPrimary = onPrimary,
    primaryContainer = primaryContainer,
    onPrimaryContainer = onPrimaryContainer,
    secondary = secondary,
    onSecondary = onSecondary,
    secondaryContainer = secondaryContainer,
    onSecondaryContainer = onSecondaryContainer,
    tertiary = tertiary,
    onTertiary = onTertiary,
    tertiaryContainer = tertiaryContainer,
    onTertiaryContainer = onTertiaryContainer,
    error = error,
    onError = onError,
    errorContainer = errorContainer,
    onErrorContainer = onErrorContainer,
    outline = outline,
    outlineVariant = outlineVariant,
)

fun GameSpaceColors.toMaterialColorScheme(dark: Boolean): ColorScheme =
    if (dark) {
        darkColorScheme(
            primary = primary,
            onPrimary = onPrimary,
            primaryContainer = primaryContainer,
            onPrimaryContainer = onPrimaryContainer,
            secondary = secondary,
            onSecondary = onSecondary,
            secondaryContainer = secondaryContainer,
            onSecondaryContainer = onSecondaryContainer,
            tertiary = tertiary,
            onTertiary = onTertiary,
            tertiaryContainer = tertiaryContainer,
            onTertiaryContainer = onTertiaryContainer,
            error = error,
            onError = onError,
            errorContainer = errorContainer,
            onErrorContainer = onErrorContainer,
            surface = surface,
            surfaceContainerLowest = surfaceContainerLowest,
            surfaceContainerLow = surfaceContainerLow,
            surfaceContainer = surfaceContainer,
            surfaceContainerHigh = surfaceContainerHigh,
            surfaceContainerHighest = surfaceContainerHighest,
            surfaceBright = surfaceBright,
            onSurface = onSurface,
            onSurfaceVariant = onSurfaceVariant,
            outline = outline,
            outlineVariant = outlineVariant,
        )
    } else {
        lightColorScheme(
            primary = primary,
            onPrimary = onPrimary,
            primaryContainer = primaryContainer,
            onPrimaryContainer = onPrimaryContainer,
            secondary = secondary,
            onSecondary = onSecondary,
            secondaryContainer = secondaryContainer,
            onSecondaryContainer = onSecondaryContainer,
            tertiary = tertiary,
            onTertiary = onTertiary,
            tertiaryContainer = tertiaryContainer,
            onTertiaryContainer = onTertiaryContainer,
            error = error,
            onError = onError,
            errorContainer = errorContainer,
            onErrorContainer = onErrorContainer,
            surface = surface,
            surfaceContainerLowest = surfaceContainerLowest,
            surfaceContainerLow = surfaceContainerLow,
            surfaceContainer = surfaceContainer,
            surfaceContainerHigh = surfaceContainerHigh,
            surfaceContainerHighest = surfaceContainerHighest,
            surfaceBright = surfaceBright,
            onSurface = onSurface,
            onSurfaceVariant = onSurfaceVariant,
            outline = outline,
            outlineVariant = outlineVariant,
        )
    }

data class Tone(val container: Color, val content: Color)

fun GameSpaceColors.tone(index: Int): Tone = when (index.mod(4)) {
    0 -> Tone(primaryContainer, onPrimaryContainer)
    1 -> Tone(secondaryContainer, onSecondaryContainer)
    2 -> Tone(tertiaryContainer, onTertiaryContainer)
    else -> Tone(primary, onPrimary)
}

val GameSpaceColors.positive: Color
    get() = if (surface.luminance() > 0.5f) Color(0xFF1B8A3E) else Color(0xFF4ADE80)

val GameSpaceColors.caution: Color
    get() = if (surface.luminance() > 0.5f) Color(0xFFC77700) else Color(0xFFFBBF24)

val GameSpaceColors.danger: Color
    get() = error
