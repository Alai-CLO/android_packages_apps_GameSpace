/*
 * Copyright (C) 2025-2026 AxionOS
 *
 * Licensed under the Apache License, Version 2.0 (the "License");
 * you may not use this file except in compliance with the License.
 * You may obtain a copy of the License at
 *
 *      http://www.apache.org/licenses/LICENSE-2.0
 *
 * Unless required by applicable law or agreed to in writing, software
 * distributed under the License is distributed on an "AS IS" BASIS,
 * WITHOUT WARRANTIES OR CONDITIONS OF ANY KIND, either express or implied.
 * See the License for the specific language governing permissions and
 * limitations under the License.
 */

@file:OptIn(ExperimentalMaterial3ExpressiveApi::class)

package io.chaldeaprjkt.gamespace.gamebar

import androidx.compose.animation.AnimatedContent
import androidx.compose.animation.core.animateFloatAsState
import androidx.compose.animation.core.tween
import androidx.compose.animation.fadeIn
import androidx.compose.animation.fadeOut
import androidx.compose.animation.scaleIn
import androidx.compose.animation.scaleOut
import androidx.compose.animation.togetherWith
import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.gestures.detectDragGestures
import androidx.compose.foundation.gestures.detectTapGestures
import androidx.compose.foundation.interaction.MutableInteractionSource
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.WindowInsets
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.safeDrawing
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.ExperimentalMaterial3ExpressiveApi
import androidx.compose.material3.Icon
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableFloatStateOf
import androidx.compose.runtime.mutableIntStateOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.alpha
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.Shape
import androidx.compose.ui.input.pointer.pointerInput
import androidx.compose.ui.layout.Layout
import androidx.compose.ui.platform.LocalLayoutDirection
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.unit.Constraints
import androidx.compose.ui.unit.LayoutDirection
import androidx.compose.ui.unit.dp
import io.chaldeaprjkt.gamespace.R
import io.chaldeaprjkt.gamespace.ui.components.pressScale
import io.chaldeaprjkt.gamespace.ui.theme.ExpressiveShapes
import io.chaldeaprjkt.gamespace.ui.theme.GameSpaceTheme
import io.chaldeaprjkt.gamespace.ui.theme.GlassTier
import io.chaldeaprjkt.gamespace.ui.theme.TelemetryCompactStyle
import io.chaldeaprjkt.gamespace.ui.theme.caution
import io.chaldeaprjkt.gamespace.ui.theme.danger
import io.chaldeaprjkt.gamespace.ui.theme.gameSpaceGlass
import io.chaldeaprjkt.gamespace.ui.theme.positive
import io.chaldeaprjkt.gamespace.ui.theme.rememberGameSpaceHaptics
import kotlin.math.abs

private const val PILL_WIDTH_DP = 48
private const val PILL_BUTTON_SIZE_DP = 36
private const val NOTCH_WIDTH_DP = 10
private const val NOTCH_HEIGHT_DP = 38
private const val NOTCH_CHEVRON_SIZE_DP = 8
private const val NOTCH_TOUCH_WIDTH_DP = 24
private const val DRAG_THRESHOLD_DP = 12

@Composable
fun GameBarView(
    apps: List<AppInfo>,
    showFps: Boolean,
    fpsText: String,
    isLocked: Boolean,
    isRecording: Boolean,
    isRecordingStarting: Boolean,
    isIdle: Boolean,
    idleAlpha: Float,
    dockedOnLeft: Boolean,
    mapperEnabled: Boolean,
    onShowPanel: () -> Unit,
    onToggleLock: () -> Unit,
    onMapControls: () -> Unit,
    pillExpanded: Boolean,
    barTopPx: Int,
    onToggleFps: () -> Unit,
    onToggleRecording: () -> Unit,
    onExpanded: () -> Unit,
    onCollapsed: () -> Unit,
    collapseRequestKey: Int,
    onDragStart: () -> Pair<Int, Int>,
    onDragUpdate: (Int, Int) -> Unit,
    onDragEnd: (Int, Int) -> Unit,
) {
    var expandedScene by remember { mutableStateOf(false) }

    val animatedPillAlpha by animateFloatAsState(
        targetValue = if (isIdle) idleAlpha else 1f,
        label = "pillAlpha",
    )

    LaunchedEffect(collapseRequestKey) {
        if (collapseRequestKey > 0) {
            expandedScene = false
        }
    }

    LaunchedEffect(pillExpanded, expandedScene) {
        if (pillExpanded && !expandedScene) {
            onCollapsed()
        }
    }

    var startWindowX by remember { mutableIntStateOf(0) }
    var startWindowY by remember { mutableIntStateOf(0) }
    var accDragX by remember { mutableFloatStateOf(0f) }
    var accDragY by remember { mutableFloatStateOf(0f) }
    var repositioning by remember { mutableStateOf(false) }

    val pointerModifier = Modifier
        .pointerInput(dockedOnLeft) {
            val dragThresholdPx = DRAG_THRESHOLD_DP.dp.toPx()
            detectDragGestures(
                onDragStart = { _ ->
                    val pos = onDragStart()
                    startWindowX = pos.first
                    startWindowY = pos.second
                    accDragX = 0f
                    accDragY = 0f
                    repositioning = false
                },
                onDrag = { change, dragAmount ->
                    change.consume()
                    accDragX += dragAmount.x
                    accDragY += dragAmount.y
                    if (!repositioning &&
                        (abs(accDragY) > dragThresholdPx || abs(accDragX) > dragThresholdPx)
                    ) {
                        repositioning = true
                    }
                    if (repositioning) {
                        onDragUpdate(
                            startWindowX + accDragX.toInt(),
                            startWindowY + accDragY.toInt(),
                        )
                    }
                },
                onDragEnd = {
                    if (repositioning) {
                        onDragEnd(
                            startWindowX + accDragX.toInt(),
                            startWindowY + accDragY.toInt(),
                        )
                    } else {
                        onDragEnd(startWindowX, startWindowY)
                    }
                },
                onDragCancel = {
                    onDragEnd(startWindowX, startWindowY)
                },
            )
        }

    val sceneContent = @Composable {
        AnimatedContent(
            targetState = expandedScene,
            transitionSpec = {
                (fadeIn(tween(180)) + scaleIn(tween(180), initialScale = 0.88f)) togetherWith
                    (fadeOut(tween(140)) + scaleOut(tween(140), targetScale = 0.9f))
            },
            label = "gameBarScene",
        ) { isExpanded ->
            if (!isExpanded) {
                PillTab(
                    dockedOnLeft = dockedOnLeft,
                    showFps = showFps,
                    fpsText = fpsText,
                    idleAlpha = animatedPillAlpha,
                    pointerModifier = if (pillExpanded) Modifier else pointerModifier,
                    onTap = {
                        if (!pillExpanded) {
                            expandedScene = true
                            onExpanded()
                        }
                    },
                )
            } else {
                VerticalPill(
                    apps = apps,
                    onAppLaunched = { expandedScene = false },
                    isLocked = isLocked,
                    isRecording = isRecording,
                    isRecordingStarting = isRecordingStarting,
                    mapperEnabled = mapperEnabled,
                    dockedOnLeft = dockedOnLeft,
                    showFps = showFps,
                    onToggleFps = onToggleFps,
                    onToggleRecording = onToggleRecording,
                    onShowPanel = onShowPanel,
                    onToggleLock = onToggleLock,
                    onMapControls = onMapControls,
                )
            }
        }
    }

    val safeInsets = WindowInsets.safeDrawing
    Layout(
        modifier = if (pillExpanded) Modifier.fillMaxSize() else Modifier,
        content = {
            sceneContent()
            if (pillExpanded) {
                Box(
                    modifier = Modifier
                        .fillMaxSize()
                        .clickable(
                            interactionSource = remember { MutableInteractionSource() },
                            indication = null,
                        ) {
                            expandedScene = false
                        },
                )
            }
        },
    ) { measurables, constraints ->
        if (!pillExpanded) {
            val pill = measurables[0].measure(constraints)
            layout(pill.width, pill.height) { pill.place(0, 0) }
        } else {
            val leftInset = safeInsets.getLeft(this, layoutDirection)
            val rightInset = safeInsets.getRight(this, layoutDirection)
            val topInset = safeInsets.getTop(this)
            val bottomInset = safeInsets.getBottom(this)
            val width = (constraints.maxWidth - leftInset - rightInset).coerceAtLeast(0)
            val height = (constraints.maxHeight - topInset - bottomInset).coerceAtLeast(0)
            val pill = measurables[0].measure(Constraints(maxWidth = width, maxHeight = height))
            val dismiss = measurables[1].measure(constraints)
            val pillTop = barTopPx.coerceIn(topInset, topInset + (height - pill.height).coerceAtLeast(0))
            val pillLeft = if (dockedOnLeft) leftInset else constraints.maxWidth - rightInset - pill.width
            layout(constraints.maxWidth, constraints.maxHeight) {
                dismiss.place(0, 0)
                pill.place(pillLeft, pillTop, zIndex = 1f)
            }
        }
    }
}

private const val FPS_BADGE_SIZE_DP = 32

@Composable
private fun PillTab(
    dockedOnLeft: Boolean,
    showFps: Boolean,
    fpsText: String,
    idleAlpha: Float,
    pointerModifier: Modifier,
    onTap: () -> Unit,
    modifier: Modifier = Modifier,
) {
    val colors = GameSpaceTheme.colors
    if (showFps) {
        val fpsNumber = fpsText.toIntOrNull()
        val accentHint =
            when {
                fpsNumber == null -> colors.primary
                fpsNumber >= 55 -> colors.positive
                fpsNumber >= 30 -> colors.caution
                else -> colors.danger
            }
        Surface(
            modifier = modifier
                .size(FPS_BADGE_SIZE_DP.dp)
                .alpha(idleAlpha)
                .then(pointerModifier)
                .pointerInput(onTap) { detectTapGestures(onTap = { onTap() }) },
            shape = ExpressiveShapes.Cookie9,
            color = colors.surfaceContainerHigh,
            border = BorderStroke(1.dp, accentHint.copy(alpha = 0.5f)),
            contentColor = accentHint,
        ) {
            Box(contentAlignment = Alignment.Center) {
                Text(
                    text = fpsText,
                    color = accentHint,
                    style = TelemetryCompactStyle,
                )
            }
        }
    } else {
        val dockedAtStart = dockedOnLeft == (LocalLayoutDirection.current == LayoutDirection.Ltr)
        val notchShape = if (dockedAtStart) {
            RoundedCornerShape(topEnd = 12.dp, bottomEnd = 12.dp)
        } else {
            RoundedCornerShape(topStart = 12.dp, bottomStart = 12.dp)
        }
        Box(
            modifier = modifier
                .width(NOTCH_TOUCH_WIDTH_DP.dp)
                .height(NOTCH_HEIGHT_DP.dp)
                .then(pointerModifier)
                .pointerInput(onTap) { detectTapGestures(onTap = { onTap() }) },
            contentAlignment = if (dockedAtStart) Alignment.CenterStart else Alignment.CenterEnd,
        ) {
            Surface(
                modifier = Modifier
                    .width(NOTCH_WIDTH_DP.dp)
                    .height(NOTCH_HEIGHT_DP.dp)
                    .alpha(idleAlpha),
                shape = notchShape,
                color = colors.surfaceContainerHigh,
                border = BorderStroke(1.dp, colors.outlineVariant.copy(alpha = 0.6f)),
            ) {
                Box(contentAlignment = Alignment.Center) {
                    Box(
                        modifier = Modifier
                            .width(3.dp)
                            .height(16.dp)
                            .clip(RoundedCornerShape(50))
                            .background(colors.primary),
                    )
                }
            }
        }
    }
}

@Composable
private fun VerticalPill(
    apps: List<AppInfo>,
    onAppLaunched: () -> Unit,
    isLocked: Boolean,
    isRecording: Boolean,
    isRecordingStarting: Boolean,
    mapperEnabled: Boolean,
    dockedOnLeft: Boolean,
    showFps: Boolean,
    onToggleFps: () -> Unit,
    onToggleRecording: () -> Unit,
    onShowPanel: () -> Unit,
    onToggleLock: () -> Unit,
    onMapControls: () -> Unit,
    modifier: Modifier = Modifier,
) {
    val colors = GameSpaceTheme.colors
    val haptics = rememberGameSpaceHaptics()
    val dockedAtStart = dockedOnLeft == (LocalLayoutDirection.current == LayoutDirection.Ltr)
    val dockShape = RoundedCornerShape(20.dp)

    Surface(
        modifier = modifier
            .padding(
                start = if (dockedAtStart) 8.dp else 0.dp,
                end = if (dockedAtStart) 0.dp else 8.dp,
            )
            .width(PILL_WIDTH_DP.dp)
            .gameSpaceGlass(
                shape = dockShape,
                tier = GlassTier.OVERLAY,
                fallbackColor = colors.surfaceContainer,
            ),
        shape = dockShape,
        color = Color.Transparent,
        shadowElevation = 0.dp,
    ) {
        Column(
            modifier = Modifier
                .verticalScroll(rememberScrollState())
                .padding(vertical = 6.dp),
            horizontalAlignment = Alignment.CenterHorizontally,
            verticalArrangement = Arrangement.spacedBy(5.dp),
        ) {
        DockCookieButton(
            iconRes = R.drawable.materialsymbols_ic_dashboard_rounded_filled,
            contentDescription = stringResource(R.string.settings_title),
            shape = ExpressiveShapes.Cookie9,
            container = colors.primary,
            tint = colors.onPrimary,
            onClick = {
                haptics.click()
                onShowPanel()
            },
        )
        DockCookieButton(
            iconRes = R.drawable.ic_fps,
            contentDescription = stringResource(R.string.tile_fps_info),
            shape = ExpressiveShapes.Burst8,
            container = if (showFps) colors.primaryContainer else colors.surfaceContainerHigh,
            tint = if (showFps) colors.onPrimaryContainer else colors.onSurfaceVariant,
            onClick = {
                haptics.tick()
                onToggleFps()
            },
        )
        val recordActive = isRecording || isRecordingStarting
        DockCookieButton(
            iconRes =
                if (recordActive) R.drawable.ic_action_stop_recording
                else R.drawable.ic_action_record,
            contentDescription = stringResource(
                when {
                    isRecordingStarting -> R.string.cd_cancel_recording
                    isRecording -> R.string.cd_stop_recording
                    else -> R.string.cd_start_recording
                }
            ),
            shape = ExpressiveShapes.Clover4,
            container = if (recordActive) colors.errorContainer else colors.surfaceContainerHigh,
            tint = if (recordActive) colors.error else colors.onSurfaceVariant,
            onClick = {
                haptics.click()
                onToggleRecording()
            },
        )
        DockCookieButton(
            iconRes =
                if (isLocked) R.drawable.materialsymbols_ic_lock_rounded_filled
                else R.drawable.materialsymbols_ic_lock_open_rounded_filled,
            contentDescription = stringResource(R.string.lock_gesture_title),
            shape = ExpressiveShapes.Penta5,
            container = if (isLocked) colors.tertiaryContainer else colors.surfaceContainerHigh,
            tint = if (isLocked) colors.onTertiaryContainer else colors.onSurfaceVariant,
            onClick = {
                haptics.tick()
                onToggleLock()
            },
        )
        if (mapperEnabled) {
            DockCookieButton(
                iconRes = R.drawable.materialsymbols_ic_sports_esports_rounded_filled,
                contentDescription = stringResource(R.string.mapper_map_controls),
                shape = ExpressiveShapes.Flower6,
                container = colors.secondaryContainer,
                tint = colors.onSecondaryContainer,
                onClick = {
                    haptics.click()
                    onMapControls()
                },
            )
        }
        apps.forEach { app -> QuickStartAppIcon(app, onAppLaunched) }
        }
    }
}

@Composable
private fun DockCookieButton(
    iconRes: Int,
    contentDescription: String,
    shape: Shape,
    container: Color,
    tint: Color,
    onClick: () -> Unit,
) {
    val colors = GameSpaceTheme.colors
    val interaction = remember { MutableInteractionSource() }
    Surface(
        onClick = onClick,
        interactionSource = interaction,
        modifier = Modifier.size(PILL_BUTTON_SIZE_DP.dp).pressScale(interaction),
        shape = shape,
        color = container,
        contentColor = tint,
    ) {
        Box(contentAlignment = Alignment.Center) {
            Icon(
                painter = painterResource(iconRes),
                contentDescription = contentDescription,
                modifier = Modifier.size(18.dp),
            )
        }
    }
}
