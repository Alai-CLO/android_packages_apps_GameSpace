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

// Canonical Command Light Palette (matches Settings, AlaiPlus & LMOFreeform Sidebar)
val lightGameColors = GameSpaceColors(
    surface = Color(0xFFF6F6F8),
    surfaceContainerLowest = Color(0xFFFFFFFF),
    surfaceContainerLow = Color(0xFFFFFFFF),
    surfaceContainer = Color(0xFFF2F3F6),
    surfaceContainerHigh = Color(0xFFFFFFFF),
    surfaceContainerHighest = Color(0xFFE7E9EF),
    surfaceBright = Color(0xFFF1F2F6),
    onSurface = Color(0xFF0F1116),
    onSurfaceVariant = Color(0xFF555C6B),
    primary = Color(0xFF0F1116),
    onPrimary = Color(0xFFFFFFFF),
    primaryContainer = Color(0xFFF2F3F6),
    onPrimaryContainer = Color(0xFF0F1116),
    secondary = Color(0xFF555C6B),
    onSecondary = Color(0xFFFFFFFF),
    secondaryContainer = Color(0xFFECEEF3),
    onSecondaryContainer = Color(0xFF0F1116),
    tertiary = Color(0xFF1B8A3E),
    onTertiary = Color(0xFFFFFFFF),
    tertiaryContainer = Color(0xFFE1F4E6),
    onTertiaryContainer = Color(0xFF0D4B21),
    error = Color(0xFFC62828),
    onError = Color(0xFFFFFFFF),
    errorContainer = Color(0xFFFDE8E8),
    onErrorContainer = Color(0xFF7F1D1D),
    outline = Color(0xFFAEB5C2),
    outlineVariant = Color(0x170F1219),
)

// Canonical Command Dark Palette (matches Settings, AlaiPlus & LMOFreeform Sidebar)
val darkGameColors = GameSpaceColors(
    surface = Color(0xFF08090C),
    surfaceContainerLowest = Color(0xFF0D0F14),
    surfaceContainerLow = Color(0xFF111318),
    surfaceContainer = Color(0xFF161920),
    surfaceContainerHigh = Color(0xFF111318),
    surfaceContainerHighest = Color(0xFF20232C),
    surfaceBright = Color(0xFF191C23),
    onSurface = Color(0xFFF3F4F7),
    onSurfaceVariant = Color(0xFF939AAA),
    primary = Color(0xFFF3F4F7),
    onPrimary = Color(0xFF08090C),
    primaryContainer = Color(0xFF191C23),
    onPrimaryContainer = Color(0xFFF3F4F7),
    secondary = Color(0xFF939AAA),
    onSecondary = Color(0xFF08090C),
    secondaryContainer = Color(0xFF1E222B),
    onSecondaryContainer = Color(0xFFF3F4F7),
    tertiary = Color(0xFF34C759),
    onTertiary = Color(0xFF06210E),
    tertiaryContainer = Color(0xFF0F3320),
    onTertiaryContainer = Color(0xFF4ADE80),
    error = Color(0xFFFF5B57),
    onError = Color(0xFF2B0909),
    errorContainer = Color(0xFF361416),
    onErrorContainer = Color(0xFFFF9B98),
    outline = Color(0xFF3D4352),
    outlineVariant = Color(0x14FFFFFF),
)

val amoledGameColors = GameSpaceColors(
    surface = Color(0xFF000000),
    surfaceContainerLowest = Color(0xFF050608),
    surfaceContainerLow = Color(0xFF0A0B0E),
    surfaceContainer = Color(0xFF111318),
    surfaceContainerHigh = Color(0xFF0A0B0E),
    surfaceContainerHighest = Color(0xFF191C23),
    surfaceBright = Color(0xFF13151B),
    onSurface = Color(0xFFF3F4F7),
    onSurfaceVariant = Color(0xFF939AAA),
    primary = Color(0xFFF3F4F7),
    onPrimary = Color(0xFF000000),
    primaryContainer = Color(0xFF13151B),
    onPrimaryContainer = Color(0xFFF3F4F7),
    secondary = Color(0xFF939AAA),
    onSecondary = Color(0xFF000000),
    secondaryContainer = Color(0xFF161920),
    onSecondaryContainer = Color(0xFFF3F4F7),
    tertiary = Color(0xFF34C759),
    onTertiary = Color(0xFF06210E),
    tertiaryContainer = Color(0xFF0D2B1B),
    onTertiaryContainer = Color(0xFF4ADE80),
    error = Color(0xFFFF5B57),
    onError = Color(0xFF2B0909),
    errorContainer = Color(0xFF311012),
    onErrorContainer = Color(0xFFFF9B98),
    outline = Color(0xFF343A47),
    outlineVariant = Color(0x14FFFFFF),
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
            background = surface,
            onBackground = onSurface,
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
            background = surface,
            onBackground = onSurface,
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

fun GameSpaceColors.tone(index: Int): Tone = Tone(surfaceBright, onSurface)

val GameSpaceColors.sectionLabel: Color
    get() = if (surface.luminance() > 0.5f) Color(0xFF7E8594) else Color(0xFF6B7282)

val GameSpaceColors.cardBorder: Color
    get() = outlineVariant

val GameSpaceColors.switchUncheckedThumb: Color
    get() = if (surface.luminance() > 0.5f) Color(0xFF596170) else Color(0xFFA0A8BA)

val GameSpaceColors.switchUncheckedTrack: Color
    get() = if (surface.luminance() > 0.5f) Color(0xFFE7E9EF) else Color(0xFF20232C)

val GameSpaceColors.positive: Color
    get() = if (surface.luminance() > 0.5f) Color(0xFF1B8A3E) else Color(0xFF34C759)

val GameSpaceColors.caution: Color
    get() = if (surface.luminance() > 0.5f) Color(0xFF9A6200) else Color(0xFFFBBF24)

val GameSpaceColors.danger: Color
    get() = error
