/*
 * Copyright (C) 2024-2026 Lunaris AOSP
 * SPDX-License-Identifier: Apache-2.0
 */
package io.chaldeaprjkt.gamespace.ui.components

import androidx.compose.animation.animateColorAsState
import androidx.compose.animation.core.animateFloatAsState
import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.background
import androidx.compose.foundation.interaction.MutableInteractionSource
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.BoxWithConstraints
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.WindowInsets
import androidx.compose.foundation.layout.WindowInsetsSides
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.heightIn
import androidx.compose.foundation.layout.only
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.safeDrawing
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.widthIn
import androidx.compose.foundation.layout.windowInsetsPadding
import androidx.compose.foundation.selection.selectable
import androidx.compose.foundation.selection.selectableGroup
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.rounded.GpsFixed
import androidx.compose.material.icons.rounded.SportsEsports
import androidx.compose.material.icons.rounded.Tune
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.remember
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.draw.scale
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.platform.LocalDensity
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.semantics.Role
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import io.chaldeaprjkt.gamespace.R
import io.chaldeaprjkt.gamespace.ui.theme.ExpressiveShapes
import io.chaldeaprjkt.gamespace.ui.theme.GameSpaceMotion
import io.chaldeaprjkt.gamespace.ui.theme.GameSpaceTheme
import io.chaldeaprjkt.gamespace.ui.theme.GlassTier
import io.chaldeaprjkt.gamespace.ui.theme.glassBorderBrush
import io.chaldeaprjkt.gamespace.ui.theme.glassFillColor
import io.chaldeaprjkt.gamespace.ui.theme.rememberGameSpaceHaptics

@Composable
internal fun SettingsNavigation(selected: Int, onSelect: (Int) -> Unit) {
    val colors = GameSpaceTheme.colors
    val isDark = GameSpaceTheme.isDark
    val frosted = GameSpaceTheme.frostedGlass
    val haptics = rememberGameSpaceHaptics()

    val labels = listOf(
        R.string.settings_tab_games,
        R.string.settings_tab_settings,
        R.string.tile_crosshair,
    )
    val icons = listOf(
        Icons.Rounded.SportsEsports,
        Icons.Rounded.Tune,
        Icons.Rounded.GpsFixed,
    )
    val shapes = listOf(
        ExpressiveShapes.Cookie9,
        ExpressiveShapes.Clover4,
        ExpressiveShapes.Burst8,
    )

    Box(
        modifier = Modifier
            .fillMaxWidth()
            .windowInsetsPadding(
                WindowInsets.safeDrawing.only(
                    WindowInsetsSides.Horizontal + WindowInsetsSides.Bottom
                )
            )
            .padding(horizontal = 20.dp, vertical = 12.dp),
        contentAlignment = Alignment.Center,
    ) {
        Surface(
            modifier = Modifier
                .widthIn(max = 460.dp)
                .fillMaxWidth(),
            shape = CircleShape,
            color = colors.surfaceContainerHigh,
            shadowElevation = if (isDark) 8.dp else 4.dp,
        ) {
            BoxWithConstraints {
                val stacked = maxWidth < 380.dp || LocalDensity.current.fontScale > 1.25f
                Row(
                    modifier = Modifier
                        .padding(6.dp)
                        .heightIn(min = 54.dp)
                        .selectableGroup(),
                    horizontalArrangement = Arrangement.spacedBy(4.dp),
                    verticalAlignment = Alignment.CenterVertically,
                ) {
                    labels.forEachIndexed { index, label ->
                        val isSelected = index == selected
                        SettingsNavigationItem(
                            label = stringResource(label),
                            icon = icons[index],
                            badgeShape = shapes[index],
                            selected = isSelected,
                            stacked = stacked,
                            onClick = {
                                if (!isSelected) {
                                    haptics.tick()
                                    onSelect(index)
                                }
                            },
                            modifier = Modifier.weight(1f),
                        )
                    }
                }
            }
        }
    }
}

@Composable
private fun SettingsNavigationItem(
    label: String,
    icon: ImageVector,
    badgeShape: androidx.compose.ui.graphics.Shape,
    selected: Boolean,
    stacked: Boolean,
    onClick: () -> Unit,
    modifier: Modifier = Modifier,
) {
    val colors = GameSpaceTheme.colors
    val containerColor by animateColorAsState(
        targetValue = if (selected) colors.primaryContainer else Color.Transparent,
        animationSpec = GameSpaceMotion.fastEffects(),
        label = "navContainer",
    )
    val contentColor by animateColorAsState(
        targetValue = if (selected) colors.onPrimaryContainer else colors.onSurfaceVariant,
        animationSpec = GameSpaceMotion.fastEffects(),
        label = "navContent",
    )
    val badgeScale by animateFloatAsState(
        targetValue = if (selected) 1f else 0.92f,
        animationSpec = GameSpaceMotion.fastSpatial(),
        label = "navBadgeScale",
    )
    val interactionSource = remember { MutableInteractionSource() }
    Surface(
        modifier = modifier,
        shape = CircleShape,
        color = containerColor,
        contentColor = contentColor,
    ) {
        val itemModifier = Modifier
            .clip(CircleShape)
            .selectable(
                selected = selected,
                interactionSource = interactionSource,
                indication = null,
                role = Role.Tab,
                onClick = onClick,
            )
            .fillMaxWidth()
            .heightIn(min = 50.dp)
            .padding(horizontal = if (stacked) 6.dp else 10.dp, vertical = 7.dp)

        if (stacked) {
            Column(
                modifier = itemModifier,
                horizontalAlignment = Alignment.CenterHorizontally,
                verticalArrangement = Arrangement.spacedBy(3.dp),
            ) {
                Box(
                    modifier = Modifier
                        .size(26.dp)
                        .scale(badgeScale)
                        .clip(badgeShape)
                        .background(if (selected) colors.primary else Color.Transparent),
                    contentAlignment = Alignment.Center,
                ) {
                    Icon(
                        imageVector = icon,
                        contentDescription = null,
                        tint = if (selected) colors.onPrimary else contentColor,
                        modifier = Modifier.size(17.dp),
                    )
                }
                Text(
                    text = label,
                    style = MaterialTheme.typography.labelSmall.copy(
                        fontWeight = FontWeight.SemiBold,
                    ),
                    maxLines = 1,
                    overflow = TextOverflow.Ellipsis,
                    textAlign = TextAlign.Center,
                )
            }
        } else {
            Row(
                modifier = itemModifier,
                horizontalArrangement = Arrangement.spacedBy(8.dp, Alignment.CenterHorizontally),
                verticalAlignment = Alignment.CenterVertically,
            ) {
                Box(
                    modifier = Modifier
                        .size(30.dp)
                        .scale(badgeScale)
                        .clip(badgeShape)
                        .background(if (selected) colors.primary else Color.Transparent),
                    contentAlignment = Alignment.Center,
                ) {
                    Icon(
                        imageVector = icon,
                        contentDescription = null,
                        tint = if (selected) colors.onPrimary else contentColor,
                        modifier = Modifier.size(18.dp),
                    )
                }
                Text(
                    text = label,
                    style = MaterialTheme.typography.labelLarge.copy(
                        fontWeight = FontWeight.SemiBold,
                    ),
                    maxLines = 1,
                    overflow = TextOverflow.Ellipsis,
                )
            }
        }
    }
}
