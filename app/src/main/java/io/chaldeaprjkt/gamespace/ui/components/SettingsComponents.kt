/*
 * Copyright (C) 2024-2026 Lunaris AOSP
 * SPDX-License-Identifier: Apache-2.0
 */
@file:OptIn(androidx.compose.material3.ExperimentalMaterial3ExpressiveApi::class)

package io.chaldeaprjkt.gamespace.ui.components

import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.interaction.MutableInteractionSource
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.heightIn
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.selection.selectable
import androidx.compose.foundation.selection.selectableGroup
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.rounded.KeyboardArrowRight
import androidx.compose.material3.AlertDialog
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.RadioButton
import androidx.compose.material3.RadioButtonDefaults
import androidx.compose.material3.Slider
import androidx.compose.material3.SliderDefaults
import androidx.compose.material3.Surface
import androidx.compose.material3.Switch
import androidx.compose.material3.SwitchDefaults
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.runtime.Composable
import androidx.compose.runtime.remember
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.alpha
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.Shape
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.semantics.Role
import androidx.compose.ui.semantics.contentDescription
import androidx.compose.ui.semantics.heading
import androidx.compose.ui.semantics.semantics
import androidx.compose.ui.text.font.FontFamily
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import io.chaldeaprjkt.gamespace.ui.theme.ExpressiveShapes
import io.chaldeaprjkt.gamespace.ui.theme.EyebrowTextStyle
import io.chaldeaprjkt.gamespace.ui.theme.GameSpaceTheme
import io.chaldeaprjkt.gamespace.ui.theme.rememberGameSpaceHaptics
import io.chaldeaprjkt.gamespace.ui.theme.sectionLabel
import io.chaldeaprjkt.gamespace.ui.theme.switchUncheckedThumb
import io.chaldeaprjkt.gamespace.ui.theme.switchUncheckedTrack

@Composable
fun SettingsHeading(
    title: String,
    subtitle: String,
    eyebrow: String? = null,
) {
    val colors = GameSpaceTheme.colors
    Column(verticalArrangement = Arrangement.spacedBy(3.dp)) {
        if (!eyebrow.isNullOrBlank()) {
            Text(
                text = eyebrow.uppercase(),
                style = EyebrowTextStyle,
                color = colors.sectionLabel,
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
    Column(
        modifier = Modifier
            .fillMaxWidth()
            .padding(start = 4.dp, end = 4.dp, top = 4.dp, bottom = 0.dp),
        verticalArrangement = Arrangement.spacedBy(2.dp),
    ) {
        Text(
            text = title.uppercase(),
            modifier = Modifier.semantics { heading() },
            fontFamily = FontFamily.Monospace,
            fontSize = 10.5.sp,
            fontWeight = FontWeight.Bold,
            letterSpacing = 1.1.sp,
            color = colors.sectionLabel,
        )
        if (!subtitle.isNullOrBlank()) {
            Text(
                text = subtitle,
                style = MaterialTheme.typography.bodySmall,
                color = colors.onSurfaceVariant,
            )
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
    Column(verticalArrangement = Arrangement.spacedBy(8.dp)) {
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
    val haptics = rememberGameSpaceHaptics()
    Surface(
        onClick = {
            if (enabled) {
                haptics.tick()
                onCheckedChange(!checked)
            }
        },
        enabled = enabled,
        shape = shape,
        color = colors.surfaceContainerLow,
        modifier = Modifier
            .fillMaxWidth()
            .alpha(if (enabled) 1f else 0.52f),
    ) {
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .heightIn(min = 60.dp)
                .padding(horizontal = 14.dp, vertical = 12.dp),
            horizontalArrangement = Arrangement.spacedBy(12.dp),
            verticalAlignment = Alignment.CenterVertically,
        ) {
            ShapedIcon(
                icon = icon,
                shape = RoundedCornerShape(9.dp),
                container = colors.surfaceBright,
                content = if (enabled) colors.onSurface else colors.onSurfaceVariant,
                size = 34.dp,
                iconSize = 18.dp,
            )
            Column(Modifier.weight(1f), verticalArrangement = Arrangement.spacedBy(2.dp)) {
                Text(
                    text = title,
                    style = MaterialTheme.typography.titleSmall.copy(fontWeight = FontWeight.SemiBold),
                    color = colors.onSurface,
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
                colors = SwitchDefaults.colors(
                    checkedThumbColor = colors.onPrimary,
                    checkedTrackColor = colors.primary,
                    checkedBorderColor = Color.Transparent,
                    uncheckedThumbColor = colors.switchUncheckedThumb,
                    uncheckedTrackColor = colors.switchUncheckedTrack,
                    uncheckedBorderColor = colors.outline,
                    disabledCheckedThumbColor = colors.onPrimary.copy(alpha = 0.6f),
                    disabledCheckedTrackColor = colors.primary.copy(alpha = 0.4f),
                    disabledUncheckedThumbColor = colors.outline.copy(alpha = 0.6f),
                    disabledUncheckedTrackColor = colors.switchUncheckedTrack.copy(alpha = 0.4f),
                    disabledUncheckedBorderColor = colors.outlineVariant,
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
    val haptics = rememberGameSpaceHaptics()
    val container = if (danger) colors.errorContainer else colors.surfaceBright
    val tint = if (danger) colors.error else colors.onSurface
    Surface(
        onClick = {
            haptics.click()
            onClick()
        },
        shape = shape,
        color = colors.surfaceContainerLow,
        modifier = Modifier.fillMaxWidth(),
    ) {
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .heightIn(min = 60.dp)
                .padding(horizontal = 14.dp, vertical = 12.dp),
            horizontalArrangement = Arrangement.spacedBy(12.dp),
            verticalAlignment = Alignment.CenterVertically,
        ) {
            ShapedIcon(
                icon = icon,
                shape = RoundedCornerShape(9.dp),
                container = container,
                content = tint,
                size = 34.dp,
                iconSize = 18.dp,
            )
            Column(Modifier.weight(1f), verticalArrangement = Arrangement.spacedBy(2.dp)) {
                Text(
                    text = title,
                    style = MaterialTheme.typography.titleSmall.copy(fontWeight = FontWeight.SemiBold),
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
                    tint = if (danger) colors.error else colors.sectionLabel,
                    modifier = Modifier.size(18.dp),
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
    Surface(
        modifier = modifier.fillMaxWidth(),
        shape = shape,
        color = colors.surfaceContainerLow,
    ) {
        Column(
            modifier = Modifier.padding(horizontal = 14.dp, vertical = 12.dp),
            verticalArrangement = Arrangement.spacedBy(6.dp),
        ) {
            Row(
                modifier = Modifier.fillMaxWidth(),
                verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.spacedBy(12.dp),
            ) {
                ShapedIcon(
                    icon = icon,
                    shape = RoundedCornerShape(9.dp),
                    container = colors.surfaceBright,
                    content = colors.onSurface,
                    size = 34.dp,
                    iconSize = 18.dp,
                )
                Text(
                    text = title,
                    modifier = Modifier.weight(1f),
                    style = MaterialTheme.typography.titleSmall.copy(fontWeight = FontWeight.SemiBold),
                    color = colors.onSurface,
                )
                Surface(
                    color = colors.surfaceBright,
                    shape = RoundedCornerShape(8.dp),
                    border = BorderStroke(1.dp, colors.outlineVariant),
                ) {
                    Text(
                        text = valueLabel,
                        modifier = Modifier.padding(horizontal = 10.dp, vertical = 4.dp),
                        fontFamily = FontFamily.Monospace,
                        fontSize = 10.5.sp,
                        fontWeight = FontWeight.Bold,
                        color = colors.onSurface,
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
                colors = SliderDefaults.colors(
                    thumbColor = colors.primary,
                    activeTrackColor = colors.primary,
                    inactiveTrackColor = colors.switchUncheckedTrack,
                    activeTickColor = Color.Transparent,
                    inactiveTickColor = Color.Transparent,
                ),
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
        containerColor = colors.surfaceContainerLow,
        shape = RoundedCornerShape(18.dp),
        title = {
            Text(
                text = title,
                style = MaterialTheme.typography.titleLarge,
                color = colors.onSurface,
            )
        },
        text = {
            LazyColumn(
                modifier = Modifier
                    .heightIn(max = 360.dp)
                    .selectableGroup(),
                verticalArrangement = Arrangement.spacedBy(2.dp),
            ) {
                items(options) { (value, label) ->
                    val isSelected = selected == value
                    Row(
                        modifier = Modifier
                            .fillMaxWidth()
                            .clip(RoundedCornerShape(10.dp))
                            .background(if (isSelected) colors.surfaceBright else Color.Transparent)
                            .border(
                                width = if (isSelected) 1.dp else 0.dp,
                                color = if (isSelected) colors.outlineVariant else Color.Transparent,
                                shape = RoundedCornerShape(10.dp),
                            )
                            .selectable(
                                selected = isSelected,
                                role = Role.RadioButton,
                                onClick = {
                                    haptics.confirm()
                                    onSelect(value)
                                    onDismiss()
                                },
                            )
                            .padding(vertical = 11.dp, horizontal = 10.dp),
                        horizontalArrangement = Arrangement.spacedBy(12.dp),
                        verticalAlignment = Alignment.CenterVertically,
                    ) {
                        RadioButton(
                            selected = isSelected,
                            onClick = null,
                            colors = RadioButtonDefaults.colors(
                                selectedColor = colors.primary,
                                unselectedColor = colors.outline,
                            ),
                        )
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
                Text(
                    text = stringResource(android.R.string.cancel),
                    color = colors.onSurface,
                )
            }
        },
    )
}

@Composable
fun ExpressiveActionCard(
    onClick: () -> Unit,
    modifier: Modifier = Modifier,
    shape: Shape = RoundedCornerShape(16.dp),
    containerColor: Color = GameSpaceTheme.colors.surfaceContainerLow,
    border: BorderStroke? = BorderStroke(1.dp, GameSpaceTheme.colors.outlineVariant),
    content: @Composable () -> Unit,
) {
    val interaction = remember { MutableInteractionSource() }
    Surface(
        onClick = onClick,
        modifier = modifier.pressScale(interaction, pressed = 0.975f),
        shape = shape,
        color = containerColor,
        border = border,
        interactionSource = interaction,
        content = content,
    )
}
