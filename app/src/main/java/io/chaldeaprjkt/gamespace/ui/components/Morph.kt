/*
 * Copyright (C) 2026 LightningOS
 * SPDX-License-Identifier: Apache-2.0
 */
package io.chaldeaprjkt.gamespace.ui.components

import android.graphics.drawable.Drawable
import androidx.compose.animation.animateColorAsState
import androidx.compose.animation.core.animateFloatAsState
import androidx.compose.foundation.ExperimentalFoundationApi
import androidx.compose.foundation.Image
import androidx.compose.foundation.LocalIndication
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.combinedClickable
import androidx.compose.foundation.interaction.InteractionSource
import androidx.compose.foundation.interaction.MutableInteractionSource
import androidx.compose.foundation.interaction.collectIsPressedAsState
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.rounded.Add
import androidx.compose.material.icons.rounded.SportsEsports
import androidx.compose.material3.Icon
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.remember
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.Shape
import androidx.compose.ui.graphics.asImageBitmap
import androidx.compose.ui.graphics.graphicsLayer
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.semantics.Role
import androidx.compose.ui.unit.Dp
import androidx.compose.ui.unit.dp
import androidx.core.graphics.drawable.toBitmap
import io.chaldeaprjkt.gamespace.ui.theme.ExpressiveShapes
import io.chaldeaprjkt.gamespace.ui.theme.GameSpaceMotion
import io.chaldeaprjkt.gamespace.ui.theme.GameSpaceTheme
import io.chaldeaprjkt.gamespace.ui.theme.LobedShape
import io.chaldeaprjkt.gamespace.ui.theme.rememberGameSpaceHaptics

@Composable
fun Modifier.pressScale(source: InteractionSource, pressed: Float = 0.94f): Modifier {
    val isPressed by source.collectIsPressedAsState()
    val s by animateFloatAsState(
        targetValue = if (isPressed) pressed else 1f,
        animationSpec = GameSpaceMotion.fastSpatial(),
        label = "pressScale",
    )
    return this.graphicsLayer {
        scaleX = s
        scaleY = s
    }
}

@Composable
fun ShapedIcon(
    icon: ImageVector,
    shape: Shape,
    container: Color,
    content: Color,
    modifier: Modifier = Modifier,
    size: Dp = 44.dp,
    iconSize: Dp = 22.dp,
    contentDescription: String? = null,
) {
    Box(
        modifier = modifier
            .size(size)
            .clip(shape)
            .background(container),
        contentAlignment = Alignment.Center,
    ) {
        Icon(icon, contentDescription, tint = content, modifier = Modifier.size(iconSize))
    }
}

@Composable
fun GameAppIcon(
    icon: Drawable?,
    modifier: Modifier = Modifier,
    shape: Shape = RoundedCornerShape(16.dp),
) {
    val colors = GameSpaceTheme.colors
    val bitmap = remember(icon) { icon?.toBitmap(144, 144)?.asImageBitmap() }
    if (bitmap != null) {
        Image(bitmap, null, modifier.clip(shape))
    } else {
        ShapedIcon(
            icon = Icons.Rounded.SportsEsports,
            shape = ExpressiveShapes.Cookie9,
            container = colors.primaryContainer,
            content = colors.onPrimaryContainer,
            modifier = modifier,
        )
    }
}

/** Shape-morphing action button: cookie at rest, circle + 40deg twist while pressed. */
@OptIn(ExperimentalFoundationApi::class)
@Composable
fun MorphButton(
    onClick: () -> Unit,
    contentDescription: String,
    modifier: Modifier = Modifier,
    size: Dp = 52.dp,
    icon: ImageVector = Icons.Rounded.Add,
    container: Color = GameSpaceTheme.colors.primary,
    content: Color = GameSpaceTheme.colors.onPrimary,
    lobes: Int = 9,
    onLongClick: (() -> Unit)? = null,
) {
    val haptics = rememberGameSpaceHaptics()
    val source = remember { MutableInteractionSource() }
    val pressed by source.collectIsPressedAsState()
    val amp by animateFloatAsState(
        targetValue = if (pressed) 0f else 0.06f,
        animationSpec = GameSpaceMotion.fastSpatial(),
        label = "morphAmp",
    )
    val rot by animateFloatAsState(
        targetValue = if (pressed) 40f else 0f,
        animationSpec = GameSpaceMotion.defaultSpatial(),
        label = "morphRot",
    )
    Box(
        modifier = modifier
            .size(size)
            .pressScale(source)
            .clip(LobedShape(lobes, amp.coerceAtLeast(0f), rot))
            .background(container)
            .combinedClickable(
                interactionSource = source,
                indication = LocalIndication.current,
                role = Role.Button,
                onClick = {
                    haptics.click()
                    onClick()
                },
                onLongClick = onLongClick?.let { callback ->
                    {
                        haptics.longPress()
                        callback()
                    }
                },
            ),
        contentAlignment = Alignment.Center,
    ) {
        Icon(icon, contentDescription, tint = content, modifier = Modifier.size(size * 0.44f))
    }
}

@Composable
fun TonalIconButton(
    icon: ImageVector,
    contentDescription: String,
    onClick: () -> Unit,
    modifier: Modifier = Modifier,
    enabled: Boolean = true,
    size: Dp = 44.dp,
    iconSize: Dp = 22.dp,
    tint: Color = GameSpaceTheme.colors.onSurface,
    containerColor: Color = Color.Transparent,
) {
    val colors = GameSpaceTheme.colors
    val haptics = rememberGameSpaceHaptics()
    val source = remember { MutableInteractionSource() }
    val pressed by source.collectIsPressedAsState()
    val wash by animateColorAsState(
        targetValue = if (pressed) colors.secondaryContainer else containerColor,
        animationSpec = GameSpaceMotion.defaultEffects(),
        label = "tonalWash",
    )
    Box(
        modifier = modifier
            .size(size)
            .pressScale(source)
            .clip(CircleShape)
            .background(wash)
            .clickable(
                enabled = enabled,
                interactionSource = source,
                indication = LocalIndication.current,
                role = Role.Button,
                onClick = {
                    haptics.tick()
                    onClick()
                },
            ),
        contentAlignment = Alignment.Center,
    ) {
        Icon(
            imageVector = icon,
            contentDescription = contentDescription,
            tint = if (enabled) tint else tint.copy(alpha = 0.38f),
            modifier = Modifier.size(iconSize),
        )
    }
}
