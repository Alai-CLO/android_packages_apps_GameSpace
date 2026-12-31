/*
 * Copyright (C) 2026 LightningOS
 * SPDX-License-Identifier: Apache-2.0
 */
package io.chaldeaprjkt.gamespace.ui.theme

import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Shapes
import androidx.compose.runtime.Immutable
import androidx.compose.ui.geometry.CornerRadius
import androidx.compose.ui.geometry.RoundRect
import androidx.compose.ui.geometry.Size
import androidx.compose.ui.graphics.Outline
import androidx.compose.ui.graphics.Shape
import androidx.compose.ui.unit.Density
import androidx.compose.ui.unit.LayoutDirection
import androidx.compose.ui.unit.dp
import kotlin.math.min

/** Clean Command rounded-rect shape kept under LobedShape name for call-site stability. */
@Immutable
class LobedShape(
    private val lobes: Int,
    private val amplitude: Float,
    private val rotationDeg: Float = 0f,
) : Shape {
    override fun createOutline(
        size: Size,
        layoutDirection: LayoutDirection,
        density: Density,
    ): Outline {
        val radius = min(size.width, size.height) * 0.28f
        return Outline.Rounded(RoundRect(0f, 0f, size.width, size.height, CornerRadius(radius, radius)))
    }

    override fun equals(other: Any?) = other is LobedShape &&
        lobes == other.lobes && amplitude == other.amplitude && rotationDeg == other.rotationDeg

    override fun hashCode() = (lobes * 31 + amplitude.hashCode()) * 31 + rotationDeg.hashCode()
}

object ExpressiveShapes {
    val Cookie9 = RoundedCornerShape(12.dp)
    val Cookie8 = RoundedCornerShape(10.dp)
    val Clover4 = RoundedCornerShape(10.dp)
    val Flower6 = RoundedCornerShape(11.dp)
    val Scallop12 = RoundedCornerShape(10.dp)
    val Burst8 = RoundedCornerShape(10.dp)
    val Penta5 = RoundedCornerShape(10.dp)

    private val tileShape = RoundedCornerShape(10.dp)

    fun cycle(index: Int): Shape = tileShape

    fun diagonal(index: Int, big: Int = 16, small: Int = 16): Shape = RoundedCornerShape(16.dp)

    /** Continuous Command grouped deck: 16.dp outer corners, flush 0.dp inner edges. */
    fun grouped(index: Int, count: Int): Shape {
        val outer = 16.dp
        val inner = 0.dp
        return when {
            count <= 1 -> RoundedCornerShape(outer)
            index == 0 -> RoundedCornerShape(outer, outer, inner, inner)
            index == count - 1 -> RoundedCornerShape(inner, inner, outer, outer)
            else -> RoundedCornerShape(inner)
        }
    }
}

val GameSpaceShapes = Shapes(
    extraSmall = RoundedCornerShape(8.dp),
    small = RoundedCornerShape(11.dp),
    medium = RoundedCornerShape(14.dp),
    large = RoundedCornerShape(16.dp),
    extraLarge = RoundedCornerShape(22.dp),
)
