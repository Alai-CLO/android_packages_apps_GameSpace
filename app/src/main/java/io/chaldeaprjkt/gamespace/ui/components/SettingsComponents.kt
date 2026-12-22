/*
 * Copyright (C) 2024-2026 Lunaris AOSP
 * SPDX-License-Identifier: Apache-2.0
 */
@file:OptIn(androidx.compose.material3.ExperimentalMaterial3ExpressiveApi::class)

package io.chaldeaprjkt.gamespace.ui.components

import androidx.compose.animation.animateColorAsState
import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.background
import androidx.compose.foundation.interaction.MutableInteractionSource
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.heightIn
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.selection.selectable
import androidx.compose.foundation.selection.selectableGroup
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.rounded.KeyboardArrowRight
import androidx.compose.material.icons.rounded.Check
import androidx.compose.material3.AlertDialog
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.RadioButton
import androidx.compose.material3.Slider
import androidx.compose.material3.Surface
import androidx.compose.material3.Switch
import androidx.compose.material3.SwitchDefaults
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.remember
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.Shape
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.semantics.Role
import androidx.compose.ui.semantics.contentDescription
import androidx.compose.ui.semantics.heading
import androidx.compose.ui.semantics.semantics
import androidx.compose.ui.unit.dp
import io.chaldeaprjkt.gamespace.ui.theme.ExpressiveShapes
import io.chaldeaprjkt.gamespace.ui.theme.EyebrowTextStyle
import io.chaldeaprjkt.gamespace.ui.theme.GameSpaceTheme
import io.chaldeaprjkt.gamespace.ui.theme.GlassTier
import io.chaldeaprjkt.gamespace.ui.theme.glassBorderBrush
import io.chaldeaprjkt.gamespace.ui.theme.glassFillColor
import io.chaldeaprjkt.gamespace.ui.theme.rememberGameSpaceHaptics
import io.chaldeaprjkt.gamespace.ui.theme.tone

@Composable
fun SettingsHeading(
    title: String,
    subtitle: String,
    eyebrow: String? = null,
) {
    val colors = GameSpaceTheme.colors
    Column(verticalArrangement = Arrangement.spacedBy(4.dp)) {
        if (!eyebrow.isNullOrBlank()) {
            Text(
                text = eyebrow.uppercase(),
                style = EyebrowTextStyle,
                color = colors.primary,
            )
        }
        Text(
            text = title,
            modifier = Modifier.semantics { heading() },
            style = MaterialTheme.typography.headlineLarge,
            color = colors.onSurface,
        )
        Text(
            text = subtitle,
            style = MaterialTheme.typography.bodyMedium,
            color = colors.onSurfaceVariant,
        )
    }
}

@Composable
fun SettingsSectionHeader(
    title: String,
    icon: ImageVector,
    toneIndex: Int = 0,
    subtitle: String? = null,
) {
    val colors = GameSpaceTheme.colors
    val tone = colors.tone(toneIndex % 3)
    Row(
        modifier = Modifier.padding(horizontal = 4.dp),
        horizontalArrangement = Arrangement.spacedBy(10.dp),
        verticalAlignment = Alignment.CenterVertically,
    ) {
        ShapedIcon(
            icon = icon,
            shape = ExpressiveShapes.Cookie8,
            container = tone.container,
            content = tone.content,
            size = 34.dp,
            iconSize = 18.dp,
        )
        Column(modifier = Modifier.weight(1f)) {
            Text(
                text = title,
                modifier = Modifier.semantics { heading() },
                style = MaterialTheme.typography.titleMedium,
                color = colors.onSurface,
            )
            if (!subtitle.isNullOrBlank()) {
                Text(
                    text = subtitle,
                    style = MaterialTheme.typography.labelMedium,
                    color = colors.onSurfaceVariant,
                )
            }
        }
    }
}

@Composable
fun SettingsSection(
    title: String,
    icon: ImageVector,
    toneIndex: Int = 0,
    subtitle: String? = null,
    content: @Composable () -> Unit,
) {
    Column(verticalArrangement = Arrangement.spacedBy(10.dp)) {
        SettingsSectionHeader(
            title = title,
            icon = icon,
            toneIndex = toneIndex,
            subtitle = subtitle,
        )
        content()
    }
}

@Composable
fun CookieToggleRow(
    icon: ImageVector,
    title: String,
    summary: String?,
    checked: Boolean,
    onCheckedChange: (Boolean) -> Unit,
    shape: Shape = ExpressiveShapes.grouped(0, 1),
    index: Int = 0,
    enabled: Boolean = true,
) {
    val colors = GameSpaceTheme.colors
    val isDark = GameSpaceTheme.isDark
    val frosted = GameSpaceTheme.frostedGlass
    val haptics = rememberGameSpaceHaptics()
    val tone = colors.tone(index % 3)
    val iconContainer = if (enabled) tone.container else colors.surfaceContainerHighest
    val iconTint = if (enabled) tone.content else colors.onSurfaceVariant
    Surface(
        onClick = {
            if (enabled) {
                haptics.tick()
                onCheckedChange(!checked)
            }
        },
        enabled = enabled,
        shape = shape,
        color = colors.surfaceContainerHigh,
        modifier = Modifier.fillMaxWidth(),
    ) {
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .padding(horizontal = 16.dp, vertical = 14.dp),
            horizontalArrangement = Arrangement.spacedBy(14.dp),
            verticalAlignment = Alignment.CenterVertically,
        ) {
            ShapedIcon(
                icon = icon,
                shape = ExpressiveShapes.cycle(index),
                container = iconContainer,
                content = iconTint,
                size = 44.dp,
                iconSize = 21.dp,
            )
            Column(Modifier.weight(1f), verticalArrangement = Arrangement.spacedBy(2.dp)) {
                Text(
                    text = title,
                    style = MaterialTheme.typography.titleSmall,
                    color = if (enabled) colors.onSurface else colors.onSurfaceVariant,
                )
                if (!summary.isNullOrEmpty()) {
                    Text(
                        text = summary,
                        style = MaterialTheme.typography.bodySmall,
                        color = colors.onSurfaceVariant,
                    )
                }
            }
            Switch(
                checked = checked,
                enabled = enabled,
                onCheckedChange = {
                    haptics.tick()
                    onCheckedChange(it)
                },
                thumbContent = if (checked) {
                    {
                        Icon(
                            imageVector = Icons.Rounded.Check,
                            contentDescription = null,
                            modifier = Modifier.size(SwitchDefaults.IconSize),
                        )
                    }
                } else null,
                colors = SwitchDefaults.colors(
                    checkedThumbColor = colors.onPrimary,
                    checkedTrackColor = colors.primary,
                    checkedBorderColor = colors.primary,
                    uncheckedThumbColor = colors.surfaceContainerHighest,
                    uncheckedTrackColor = colors.surfaceContainer,
                    uncheckedBorderColor = colors.outline,
                ),
            )
        }
    }
}

@Composable
fun CookieActionRow(
    icon: ImageVector,
    title: String,
    summary: String?,
    shape: Shape = ExpressiveShapes.grouped(0, 1),
    index: Int = 0,
    danger: Boolean = false,
    showTrailingArrow: Boolean = true,
    onClick: () -> Unit,
) {
    val colors = GameSpaceTheme.colors
    val isDark = GameSpaceTheme.isDark
    val frosted = GameSpaceTheme.frostedGlass
    val haptics = rememberGameSpaceHaptics()
    val tone = colors.tone(index % 3)
    val container = if (danger) colors.errorContainer else tone.container
    val tint = if (danger) colors.error else tone.content
    Surface(
        onClick = {
            haptics.click()
            onClick()
        },
        shape = shape,
        color = colors.surfaceContainerHigh,
        modifier = Modifier.fillMaxWidth(),
    ) {
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .heightIn(min = 68.dp)
                .padding(horizontal = 16.dp, vertical = 13.dp),
            horizontalArrangement = Arrangement.spacedBy(14.dp),
            verticalAlignment = Alignment.CenterVertically,
        ) {
            ShapedIcon(
                icon = icon,
                shape = ExpressiveShapes.cycle(index),
                container = container,
                content = tint,
                size = 44.dp,
                iconSize = 21.dp,
            )
            Column(Modifier.weight(1f), verticalArrangement = Arrangement.spacedBy(2.dp)) {
                Text(
                    text = title,
                    style = MaterialTheme.typography.titleSmall,
                    color = if (danger) colors.error else colors.onSurface,
                )
                if (!summary.isNullOrEmpty()) {
                    Text(
                        text = summary,
                        style = MaterialTheme.typography.bodySmall,
                        color = colors.onSurfaceVariant,
                    )
                }
            }
            if (showTrailingArrow) {
                Icon(
                    imageVector = Icons.AutoMirrored.Rounded.KeyboardArrowRight,
                    contentDescription = null,
                    tint = if (danger) colors.error else colors.onSurfaceVariant,
                    modifier = Modifier.size(20.dp),
                )
            }
        }
    }
}

@Composable
fun CookieSliderRow(
    icon: ImageVector,
    title: String,
    value: Float,
    valueLabel: String,
    valueRange: ClosedFloatingPointRange<Float>,
    onValueChange: (Float) -> Unit,
    shape: Shape = ExpressiveShapes.grouped(0, 1),
    index: Int = 0,
    modifier: Modifier = Modifier,
) {
    val colors = GameSpaceTheme.colors
    val isDark = GameSpaceTheme.isDark
    val frosted = GameSpaceTheme.frostedGlass
    val tone = colors.tone(index % 3)
    Surface(
        modifier = modifier.fillMaxWidth(),
        shape = shape,
        color = colors.surfaceContainerHigh,
    ) {
        Column(
            modifier = Modifier.padding(horizontal = 16.dp, vertical = 14.dp),
            verticalArrangement = Arrangement.spacedBy(8.dp),
        ) {
            Row(
                modifier = Modifier.fillMaxWidth(),
                verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.spacedBy(12.dp),
            ) {
                ShapedIcon(
                    icon = icon,
                    shape = ExpressiveShapes.cycle(index),
                    container = tone.container,
                    content = tone.content,
                    size = 40.dp,
                    iconSize = 19.dp,
                )
                Text(
                    text = title,
                    modifier = Modifier.weight(1f),
                    style = MaterialTheme.typography.titleSmall,
                    color = colors.onSurface,
                )
                Surface(
                    color = colors.primaryContainer,
                    shape = CircleShape,
                ) {
                    Text(
                        text = valueLabel,
                        modifier = Modifier.padding(horizontal = 12.dp, vertical = 5.dp),
                        style = MaterialTheme.typography.labelLarge,
                        color = colors.onPrimaryContainer,
                    )
                }
            }
            Slider(
                value = value.coerceIn(valueRange),
                onValueChange = onValueChange,
                valueRange = valueRange,
                modifier = Modifier
                    .fillMaxWidth()
                    .semantics { contentDescription = title },
            )
        }
    }
}

@Composable
fun <T> SettingsChoiceDialog(
    title: String,
    options: List<Pair<T, String>>,
    selected: T,
    onSelect: (T) -> Unit,
    onDismiss: () -> Unit,
) {
    val colors = GameSpaceTheme.colors
    val haptics = rememberGameSpaceHaptics()
    AlertDialog(
        onDismissRequest = onDismiss,
        containerColor = colors.surfaceContainerHigh,
        title = {
            Text(
                text = title,
                style = MaterialTheme.typography.headlineSmall,
                color = colors.onSurface,
            )
        },
        text = {
            LazyColumn(
                modifier = Modifier
                    .heightIn(max = 360.dp)
                    .selectableGroup(),
                verticalArrangement = Arrangement.spacedBy(4.dp),
            ) {
                items(options) { (value, label) ->
                    val isSelected = selected == value
                    Row(
                        modifier = Modifier
                            .fillMaxWidth()
                            .clip(MaterialTheme.shapes.medium)
                            .background(if (isSelected) colors.primaryContainer.copy(alpha = 0.55f) else Color.Transparent)
                            .selectable(
                                selected = isSelected,
                                role = Role.RadioButton,
                                onClick = {
                                    haptics.confirm()
                                    onSelect(value)
                                    onDismiss()
                                },
                            )
                            .padding(vertical = 12.dp, horizontal = 12.dp),
                        horizontalArrangement = Arrangement.spacedBy(14.dp),
                        verticalAlignment = Alignment.CenterVertically,
                    ) {
                        RadioButton(selected = isSelected, onClick = null)
                        Text(
                            text = label,
                            style = MaterialTheme.typography.bodyLarge,
                            color = colors.onSurface,
                        )
                    }
                }
            }
        },
        confirmButton = {
            TextButton(onClick = onDismiss) {
                Text(stringResource(android.R.string.cancel))
            }
        },
    )
}

@Composable
fun ExpressiveActionCard(
    onClick: () -> Unit,
    modifier: Modifier = Modifier,
    shape: Shape = MaterialTheme.shapes.large,
    containerColor: Color = GameSpaceTheme.colors.surfaceContainer,
    border: BorderStroke? = null,
    content: @Composable () -> Unit,
) {
    val interaction = remember { MutableInteractionSource() }
    Surface(
        onClick = onClick,
        modifier = modifier.pressScale(interaction, pressed = 0.965f),
        shape = shape,
        color = containerColor,
        border = border,
        interactionSource = interaction,
        content = content,
    )
}
