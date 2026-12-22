/*
 * Copyright (C) 2024-2026 Lunaris AOSP
 * SPDX-License-Identifier: Apache-2.0
 */

@file:OptIn(
    androidx.compose.material3.ExperimentalMaterial3ExpressiveApi::class,
    androidx.compose.foundation.layout.ExperimentalLayoutApi::class,
)

package io.chaldeaprjkt.gamespace.ui.screens

import androidx.compose.animation.AnimatedVisibility
import androidx.compose.animation.animateColorAsState
import androidx.compose.animation.core.animateDpAsState
import androidx.compose.animation.expandVertically
import androidx.compose.animation.fadeIn
import androidx.compose.animation.fadeOut
import androidx.compose.animation.shrinkVertically
import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.Canvas
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.gestures.detectDragGestures
import androidx.compose.foundation.interaction.MutableInteractionSource
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.ExperimentalLayoutApi
import androidx.compose.foundation.layout.FlowRow
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.absoluteOffset
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.heightIn
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.LazyListState
import androidx.compose.foundation.selection.selectable
import androidx.compose.foundation.selection.selectableGroup
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.rounded.CenterFocusStrong
import androidx.compose.material.icons.rounded.Check
import androidx.compose.material.icons.rounded.MyLocation
import androidx.compose.material.icons.rounded.Opacity
import androidx.compose.material.icons.rounded.OpenWith
import androidx.compose.material.icons.rounded.Palette
import androidx.compose.material.icons.rounded.RestartAlt
import androidx.compose.material.icons.rounded.SwapHoriz
import androidx.compose.material.icons.rounded.SwapVert
import androidx.compose.material.icons.rounded.ZoomOutMap
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableFloatStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.alpha
import androidx.compose.ui.draw.clip
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.drawscope.Stroke
import androidx.compose.ui.graphics.luminance
import androidx.compose.ui.input.pointer.pointerInput
import androidx.compose.ui.platform.LocalDensity
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.semantics.Role
import androidx.compose.ui.semantics.contentDescription
import androidx.compose.ui.semantics.role
import androidx.compose.ui.semantics.semantics
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.Dp
import androidx.compose.ui.unit.dp
import io.chaldeaprjkt.gamespace.R
import io.chaldeaprjkt.gamespace.ui.components.CookieActionRow
import io.chaldeaprjkt.gamespace.ui.components.CookieSliderRow
import io.chaldeaprjkt.gamespace.ui.components.CookieToggleRow
import io.chaldeaprjkt.gamespace.ui.components.GroupedColumn
import io.chaldeaprjkt.gamespace.ui.components.MorphButton
import io.chaldeaprjkt.gamespace.ui.components.SettingsHeading
import io.chaldeaprjkt.gamespace.ui.components.SettingsSection
import io.chaldeaprjkt.gamespace.ui.components.pressScale
import io.chaldeaprjkt.gamespace.ui.theme.ExpressiveShapes
import io.chaldeaprjkt.gamespace.ui.theme.GameSpaceMotion
import io.chaldeaprjkt.gamespace.ui.theme.GameSpaceTheme
import io.chaldeaprjkt.gamespace.ui.theme.TelemetryCompactStyle
import io.chaldeaprjkt.gamespace.ui.theme.positive
import io.chaldeaprjkt.gamespace.ui.theme.rememberGameSpaceHaptics
import kotlin.math.roundToInt
import io.chaldeaprjkt.gamespace.ui.viewmodel.SettingsViewModel

private val crosshairStyles =
    listOf(
        R.drawable.crosshair_style_1,
        R.drawable.crosshair_style_2,
        R.drawable.crosshair_style_3,
        R.drawable.crosshair_style_4,
        R.drawable.crosshair_style_5,
        R.drawable.crosshair_style_6,
        R.drawable.crosshair_style_7,
        R.drawable.crosshair_style_8,
    )

@Composable
fun CrosshairScreen(viewModel: SettingsViewModel, listState: LazyListState, bottomPadding: Dp) {
    val colors = GameSpaceTheme.colors
    val haptics = rememberGameSpaceHaptics()
    val reticleColors =
        listOf(
            0xFF00FF00.toInt() to R.string.crosshair_color_green,
            0xFFFF0000.toInt() to R.string.crosshair_color_red,
            0xFF00FFFF.toInt() to R.string.crosshair_color_cyan,
            0xFFFFFF00.toInt() to R.string.crosshair_color_yellow,
            0xFFFFFFFF.toInt() to R.string.crosshair_color_white,
            0xFF2196F3.toInt() to R.string.crosshair_color_blue,
        )

    LazyColumn(
        state = listState,
        contentPadding =
            PaddingValues(start = 20.dp, end = 20.dp, top = 4.dp, bottom = bottomPadding + 16.dp),
        verticalArrangement = Arrangement.spacedBy(22.dp),
    ) {
        item(key = "heading") {
            SettingsHeading(
                title = stringResource(R.string.crosshair_settings_title),
                subtitle = stringResource(R.string.settings_crosshair_subtitle),
                eyebrow = stringResource(R.string.library_crosshair_pill),
            )
        }

        item(key = "preview") { CrosshairScopePreview(viewModel) }

        item(key = "enabled") {
            GroupedColumn(count = 1) { _, shape ->
                CookieToggleRow(
                    icon = Icons.Rounded.CenterFocusStrong,
                    title = stringResource(R.string.crosshair_settings_title),
                    summary = stringResource(R.string.crosshair_settings_summary),
                    checked = viewModel.crosshairEnabled,
                    onCheckedChange = viewModel::updateCrosshairEnabled,
                    shape = shape,
                    index = 2,
                )
            }
        }

        item(key = "controls") {
            AnimatedVisibility(
                visible = viewModel.crosshairEnabled,
                enter = fadeIn() + expandVertically(),
                exit = fadeOut() + shrinkVertically(),
            ) {
                Column(verticalArrangement = Arrangement.spacedBy(24.dp)) {
                    SettingsSection(
                        title = stringResource(R.string.crosshair_appearance),
                        icon = Icons.Rounded.Palette,
                        toneIndex = 0,
                    ) {
                        GroupedColumn(count = 3) { index, shape ->
                            when (index) {
                                0 -> {
                                    Surface(
                                        shape = shape,
                                        color = colors.surfaceContainer,
                                        border =
                                            BorderStroke(
                                                1.dp,
                                                colors.outlineVariant.copy(alpha = 0.4f),
                                            ),
                                    ) {
                                        Column(
                                            Modifier.padding(18.dp),
                                            verticalArrangement = Arrangement.spacedBy(16.dp),
                                        ) {
                                            Text(
                                                text = stringResource(R.string.crosshair_style_title),
                                                style = MaterialTheme.typography.titleMedium,
                                                fontWeight = FontWeight.SemiBold,
                                                color = colors.onSurface,
                                            )
                                            Column(
                                                Modifier.selectableGroup(),
                                                verticalArrangement = Arrangement.spacedBy(10.dp),
                                            ) {
                                                crosshairStyles.chunked(4).forEachIndexed { row, styles ->
                                                    Row(horizontalArrangement = Arrangement.spacedBy(10.dp)) {
                                                        styles.forEachIndexed { col, drawable ->
                                                            val style = row * 4 + col + 1
                                                            val selected = viewModel.crosshairStyle == style
                                                            val label =
                                                                stringResource(
                                                                    R.string.crosshair_style_entry,
                                                                    style,
                                                                )
                                                            val interaction = remember {
                                                                MutableInteractionSource()
                                                            }
                                                            val bg by
                                                                animateColorAsState(
                                                                    targetValue =
                                                                        if (selected) colors.primaryContainer
                                                                        else colors.surfaceContainerHigh,
                                                                    animationSpec =
                                                                        GameSpaceMotion.fastEffects(),
                                                                    label = "style_bg",
                                                                )
                                                            val fg by
                                                                animateColorAsState(
                                                                    targetValue =
                                                                        if (selected) colors.onPrimaryContainer
                                                                        else colors.onSurfaceVariant,
                                                                    animationSpec =
                                                                        GameSpaceMotion.fastEffects(),
                                                                    label = "style_fg",
                                                                )
                                                            Surface(
                                                                selected = selected,
                                                                onClick = {
                                                                    haptics.tick()
                                                                    viewModel.updateCrosshairStyle(style)
                                                                },
                                                                interactionSource = interaction,
                                                                modifier =
                                                                    Modifier.weight(1f)
                                                                        .heightIn(min = 64.dp)
                                                                        .pressScale(interaction)
                                                                        .semantics {
                                                                            role = Role.RadioButton
                                                                            contentDescription = label
                                                                        },
                                                                shape =
                                                                    if (selected) ExpressiveShapes.Cookie9
                                                                    else RoundedCornerShape(16.dp),
                                                                color = bg,
                                                                contentColor = fg,
                                                                border =
                                                                    if (selected)
                                                                        BorderStroke(
                                                                            1.5.dp,
                                                                            colors.primary,
                                                                        )
                                                                    else null,
                                                            ) {
                                                                Box(contentAlignment = Alignment.Center) {
                                                                    Icon(
                                                                        painter = painterResource(drawable),
                                                                        contentDescription = null,
                                                                        modifier = Modifier.size(28.dp),
                                                                    )
                                                                }
                                                            }
                                                        }
                                                    }
                                                }
                                            }

                                            Text(
                                                text = stringResource(R.string.crosshair_color_title),
                                                style = MaterialTheme.typography.titleMedium,
                                                fontWeight = FontWeight.SemiBold,
                                                color = colors.onSurface,
                                            )
                                            FlowRow(
                                                Modifier.fillMaxWidth().selectableGroup(),
                                                horizontalArrangement = Arrangement.spacedBy(12.dp),
                                                verticalArrangement = Arrangement.spacedBy(10.dp),
                                            ) {
                                                reticleColors.forEach { (colorInt, labelRes) ->
                                                    val selected = viewModel.crosshairColor == colorInt
                                                    val label = stringResource(labelRes)
                                                    val swatchColor = Color(colorInt)
                                                    val swatchShape =
                                                        if (selected) ExpressiveShapes.Cookie9
                                                        else CircleShape
                                                    val swatchSize by
                                                        animateDpAsState(
                                                            targetValue = if (selected) 44.dp else 34.dp,
                                                            animationSpec = GameSpaceMotion.fastSpatial(),
                                                            label = "swatch_size",
                                                        )
                                                    Box(
                                                        modifier =
                                                            Modifier.size(48.dp)
                                                                .clip(swatchShape)
                                                                .selectable(
                                                                    selected = selected,
                                                                    role = Role.RadioButton,
                                                                    onClick = {
                                                                        haptics.tick()
                                                                        viewModel.updateCrosshairColor(colorInt)
                                                                    },
                                                                )
                                                                .semantics { contentDescription = label },
                                                        contentAlignment = Alignment.Center,
                                                    ) {
                                                        Box(
                                                            modifier =
                                                                Modifier.size(swatchSize)
                                                                    .background(
                                                                        swatchColor,
                                                                        swatchShape,
                                                                    ),
                                                            contentAlignment = Alignment.Center,
                                                        ) {
                                                            if (selected) {
                                                                Icon(
                                                                    imageVector = Icons.Rounded.Check,
                                                                    contentDescription = null,
                                                                    modifier = Modifier.size(20.dp),
                                                                    tint =
                                                                        if (swatchColor.luminance() > 0.45f)
                                                                            Color.Black
                                                                        else Color.White,
                                                                )
                                                            }
                                                        }
                                                    }
                                                }
                                            }
                                        }
                                    }
                                }
                                1 ->
                                    CookieSliderRow(
                                        icon = Icons.Rounded.ZoomOutMap,
                                        title = stringResource(R.string.crosshair_size_title),
                                        value = viewModel.crosshairSize.toFloat(),
                                        valueLabel =
                                            stringResource(
                                                R.string.settings_value_dp,
                                                viewModel.crosshairSize,
                                            ),
                                        valueRange = 24f..64f,
                                        onValueChange = {
                                            viewModel.updateCrosshairSize(it.roundToInt())
                                        },
                                        shape = shape,
                                        index = 1,
                                    )
                                else ->
                                    CookieSliderRow(
                                        icon = Icons.Rounded.Opacity,
                                        title = stringResource(R.string.crosshair_opacity_title),
                                        value = viewModel.crosshairOpacity,
                                        valueLabel =
                                            stringResource(
                                                R.string.settings_value_percent,
                                                (viewModel.crosshairOpacity * 100).roundToInt(),
                                            ),
                                        valueRange = 0.2f..1f,
                                        onValueChange = viewModel::updateCrosshairOpacity,
                                        shape = shape,
                                        index = 2,
                                    )
                            }
                        }
                    }

                    SettingsSection(
                        title = stringResource(R.string.crosshair_position),
                        icon = Icons.Rounded.OpenWith,
                        toneIndex = 1,
                    ) {
                        GroupedColumn(count = 3) { index, shape ->
                            when (index) {
                                0 ->
                                    CookieSliderRow(
                                        icon = Icons.Rounded.SwapHoriz,
                                        title = stringResource(R.string.crosshair_offset_x_title),
                                        value = viewModel.crosshairOffsetX.toFloat(),
                                        valueLabel =
                                            stringResource(
                                                R.string.settings_value_dp,
                                                viewModel.crosshairOffsetX,
                                            ),
                                        valueRange = -100f..100f,
                                        onValueChange = {
                                            viewModel.updateCrosshairOffsets(
                                                it.roundToInt(),
                                                viewModel.crosshairOffsetY,
                                            )
                                        },
                                        shape = shape,
                                        index = 0,
                                    )
                                1 ->
                                    CookieSliderRow(
                                        icon = Icons.Rounded.SwapVert,
                                        title = stringResource(R.string.crosshair_offset_y_title),
                                        value = viewModel.crosshairOffsetY.toFloat(),
                                        valueLabel =
                                            stringResource(
                                                R.string.settings_value_dp,
                                                viewModel.crosshairOffsetY,
                                            ),
                                        valueRange = -100f..100f,
                                        onValueChange = {
                                            viewModel.updateCrosshairOffsets(
                                                viewModel.crosshairOffsetX,
                                                it.roundToInt(),
                                            )
                                        },
                                        shape = shape,
                                        index = 1,
                                    )
                                else ->
                                    CookieActionRow(
                                        icon = Icons.Rounded.RestartAlt,
                                        title =
                                            stringResource(R.string.crosshair_reset_position_title),
                                        summary = stringResource(R.string.crosshair_scope_hint),
                                        shape = shape,
                                        index = 2,
                                        showTrailingArrow = false,
                                    ) {
                                        viewModel.updateCrosshairOffsets(0, 0)
                                    }
                            }
                        }
                    }
                }
            }
        }
    }
}

@Composable
private fun CrosshairScopePreview(viewModel: SettingsViewModel) {
    val colors = GameSpaceTheme.colors
    val haptics = rememberGameSpaceHaptics()
    val density = LocalDensity.current
    val gridColor = colors.outlineVariant.copy(alpha = 0.28f)
    val accentRingColor = colors.primary.copy(alpha = 0.34f)
    val label = stringResource(R.string.crosshair_preview)

    val animatedX by
        animateDpAsState(
            targetValue = viewModel.crosshairOffsetX.dp,
            animationSpec = GameSpaceMotion.fastSpatial(),
            label = "reticle_x",
        )
    val animatedY by
        animateDpAsState(
            targetValue = viewModel.crosshairOffsetY.dp,
            animationSpec = GameSpaceMotion.fastSpatial(),
            label = "reticle_y",
        )

    var accumX by remember { mutableFloatStateOf(0f) }
    var accumY by remember { mutableFloatStateOf(0f) }

    Surface(
        shape = ExpressiveShapes.diagonal(0, 30, 14),
        color = colors.surfaceContainerHigh,
        border = BorderStroke(1.dp, colors.outlineVariant.copy(alpha = 0.45f)),
    ) {
        Box(
            modifier =
                Modifier.fillMaxWidth()
                    .height(276.dp)
                    .background(
                        Brush.radialGradient(
                            listOf(
                                colors.primary.copy(alpha = 0.14f),
                                colors.surfaceContainerHigh,
                            )
                        )
                    )
                    .pointerInput(viewModel.crosshairEnabled) {
                        if (!viewModel.crosshairEnabled) return@pointerInput
                        detectDragGestures(
                            onDragStart = {
                                accumX = viewModel.crosshairOffsetX.toFloat()
                                accumY = viewModel.crosshairOffsetY.toFloat()
                            },
                            onDrag = { change, dragAmount ->
                                change.consume()
                                with(density) {
                                    accumX = (accumX + dragAmount.x.toDp().value).coerceIn(-100f, 100f)
                                    accumY = (accumY + dragAmount.y.toDp().value).coerceIn(-100f, 100f)
                                    viewModel.updateCrosshairOffsets(
                                        accumX.roundToInt(),
                                        accumY.roundToInt(),
                                    )
                                }
                            },
                        )
                    }
                    .semantics { contentDescription = label },
            contentAlignment = Alignment.Center,
        ) {
            Canvas(Modifier.fillMaxSize()) {
                val step = 28.dp.toPx()
                val center = Offset(size.width / 2f, size.height / 2f)
                var x = center.x % step
                while (x < size.width) {
                    drawLine(gridColor, Offset(x, 0f), Offset(x, size.height), strokeWidth = 1.dp.toPx())
                    x += step
                }
                var y = center.y % step
                while (y < size.height) {
                    drawLine(gridColor, Offset(0f, y), Offset(size.width, y), strokeWidth = 1.dp.toPx())
                    y += step
                }
                // Center axis ticks
                drawLine(
                    accentRingColor,
                    Offset(center.x, 0f),
                    Offset(center.x, size.height),
                    strokeWidth = 1.2.dp.toPx(),
                )
                drawLine(
                    accentRingColor,
                    Offset(0f, center.y),
                    Offset(size.width, center.y),
                    strokeWidth = 1.2.dp.toPx(),
                )
                // Concentric radar rings
                listOf(42.dp, 76.dp, 112.dp).forEachIndexed { idx, radius ->
                    drawCircle(
                        color = if (idx == 1) accentRingColor else gridColor,
                        radius = radius.toPx(),
                        center = center,
                        style = Stroke(width = 1.25.dp.toPx()),
                    )
                }
            }

            Icon(
                painter =
                    painterResource(
                        crosshairStyles[(viewModel.crosshairStyle - 1).coerceIn(0, 7)]
                    ),
                contentDescription = null,
                modifier =
                    Modifier.absoluteOffset(x = animatedX, y = animatedY)
                        .size(viewModel.crosshairSize.coerceIn(24, 64).dp)
                        .alpha(
                            if (viewModel.crosshairEnabled) viewModel.crosshairOpacity.coerceIn(0.2f, 1f)
                            else 0.25f
                        ),
                tint = Color(viewModel.crosshairColor),
            )

            // Top-left live status pill
            Surface(
                modifier = Modifier.align(Alignment.TopStart).padding(14.dp),
                shape = CircleShape,
                color = colors.surface.copy(alpha = 0.85f),
                border = BorderStroke(1.dp, colors.outlineVariant.copy(alpha = 0.4f)),
            ) {
                Row(
                    modifier = Modifier.padding(horizontal = 12.dp, vertical = 6.dp),
                    horizontalArrangement = Arrangement.spacedBy(6.dp),
                    verticalAlignment = Alignment.CenterVertically,
                ) {
                    Box(
                        Modifier.size(8.dp)
                            .clip(ExpressiveShapes.Cookie9)
                            .background(
                                if (viewModel.crosshairEnabled) colors.positive
                                else colors.onSurfaceVariant
                            )
                    )
                    Text(
                        text =
                            stringResource(
                                if (viewModel.crosshairEnabled) R.string.crosshair_status_active
                                else R.string.crosshair_status_standby
                            ),
                        style = MaterialTheme.typography.labelMedium,
                        color = colors.onSurface,
                    )
                }
            }

            // Bottom-left coordinate HUD badge
            Surface(
                modifier = Modifier.align(Alignment.BottomStart).padding(14.dp),
                shape = CircleShape,
                color = colors.surface.copy(alpha = 0.85f),
                border = BorderStroke(1.dp, colors.outlineVariant.copy(alpha = 0.4f)),
            ) {
                Text(
                    text =
                        stringResource(
                            R.string.crosshair_coordinates,
                            viewModel.crosshairOffsetX,
                            viewModel.crosshairOffsetY,
                        ),
                    modifier = Modifier.padding(horizontal = 12.dp, vertical = 6.dp),
                    style = TelemetryCompactStyle,
                    color = colors.onSurfaceVariant,
                )
            }

            // Top-right quick re-center MorphButton
            MorphButton(
                onClick = {
                    haptics.confirm()
                    viewModel.updateCrosshairOffsets(0, 0)
                },
                contentDescription = stringResource(R.string.crosshair_reset_position_title),
                modifier = Modifier.align(Alignment.TopEnd).padding(14.dp),
                size = 40.dp,
                icon = Icons.Rounded.MyLocation,
                container = colors.primaryContainer,
                content = colors.onPrimaryContainer,
                lobes = 9,
            )
        }
    }
}
