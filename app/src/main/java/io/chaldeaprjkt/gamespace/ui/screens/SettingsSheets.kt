/*
 * Copyright (C) 2024-2026 Lunaris AOSP
 * SPDX-License-Identifier: Apache-2.0
 */

@file:OptIn(
    androidx.compose.material3.ExperimentalMaterial3Api::class,
    androidx.compose.material3.ExperimentalMaterial3ExpressiveApi::class,
)

package io.chaldeaprjkt.gamespace.ui.screens

import androidx.compose.animation.animateColorAsState
import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.clickable
import androidx.compose.foundation.interaction.MutableInteractionSource
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxHeight
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.heightIn
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.itemsIndexed
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.selection.toggleable
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.rounded.Add
import androidx.compose.material.icons.rounded.Apps
import androidx.compose.material.icons.rounded.AspectRatio
import androidx.compose.material.icons.rounded.Check
import androidx.compose.material.icons.rounded.DeleteOutline
import androidx.compose.material.icons.rounded.Memory
import androidx.compose.material.icons.rounded.PlayArrow
import androidx.compose.material.icons.rounded.Tune
import androidx.compose.material3.AlertDialog
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Checkbox
import androidx.compose.material3.Icon
import androidx.compose.material3.LoadingIndicator
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.material3.rememberModalBottomSheetState
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.pluralStringResource
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.semantics.Role
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import io.chaldeaprjkt.gamespace.R
import io.chaldeaprjkt.gamespace.ui.components.CookieActionRow
import io.chaldeaprjkt.gamespace.ui.components.CookieToggleRow
import io.chaldeaprjkt.gamespace.ui.components.GameAppIcon
import io.chaldeaprjkt.gamespace.ui.components.GroupedColumn
import io.chaldeaprjkt.gamespace.ui.components.MorphButton
import io.chaldeaprjkt.gamespace.ui.components.SettingsChoiceDialog
import io.chaldeaprjkt.gamespace.ui.components.SettingsModalBottomSheet
import io.chaldeaprjkt.gamespace.ui.components.SettingsSection
import io.chaldeaprjkt.gamespace.ui.components.ShapedIcon
import io.chaldeaprjkt.gamespace.ui.components.pressScale
import io.chaldeaprjkt.gamespace.ui.theme.ExpressiveShapes
import io.chaldeaprjkt.gamespace.ui.theme.GameSpaceMotion
import io.chaldeaprjkt.gamespace.ui.theme.GameSpaceTheme
import io.chaldeaprjkt.gamespace.ui.theme.rememberGameSpaceHaptics
import io.chaldeaprjkt.gamespace.ui.viewmodel.RegisteredGame
import io.chaldeaprjkt.gamespace.ui.viewmodel.SettingsViewModel
import io.chaldeaprjkt.gamespace.utils.GameModeUtils

@Composable
fun AppPickerSheet(viewModel: SettingsViewModel, quickStart: Boolean, onDismiss: () -> Unit) {
    val colors = GameSpaceTheme.colors
    val haptics = rememberGameSpaceHaptics()
    var query by rememberSaveable { mutableStateOf("") }
    var selected by rememberSaveable {
        mutableStateOf(viewModel.quickStartApps.split(',').filter { it.isNotBlank() }.distinct())
    }
    val registered = viewModel.registeredGames.map { it.packageName }.toSet()
    val apps =
        viewModel.availableApps.filter {
            (quickStart || it.packageName !in registered) &&
                (it.label.contains(query.trim(), ignoreCase = true) ||
                    it.packageName.contains(query.trim(), ignoreCase = true))
        }
    LaunchedEffect(Unit) { viewModel.loadAvailableApps() }

    SettingsModalBottomSheet(
        onDismissRequest = onDismiss,
        sheetState = rememberModalBottomSheetState(skipPartiallyExpanded = true),
    ) {
        Column(
            modifier = Modifier.fillMaxWidth().fillMaxHeight(0.88f),
            verticalArrangement = Arrangement.spacedBy(16.dp),
        ) {
            Row(
                modifier = Modifier.fillMaxWidth().padding(horizontal = 24.dp),
                horizontalArrangement = Arrangement.spacedBy(14.dp),
                verticalAlignment = Alignment.CenterVertically,
            ) {
                ShapedIcon(
                    icon = Icons.Rounded.Apps,
                    shape = RoundedCornerShape(11.dp),
                    container = colors.surfaceBright,
                    content = colors.onSurface,
                    size = 40.dp,
                    iconSize = 20.dp,
                )
                Column(Modifier.weight(1f)) {
                    Text(
                        text =
                            stringResource(
                                if (quickStart) R.string.quick_start_apps_title
                                else R.string.add_game
                            ),
                        style = MaterialTheme.typography.titleLarge,
                        color = colors.onSurface,
                    )
                    if (quickStart) {
                        Text(
                            text =
                                pluralStringResource(
                                    R.plurals.quick_start_app_count,
                                    selected.size,
                                    selected.size,
                                ),
                            style = MaterialTheme.typography.bodySmall,
                            color = colors.onSurfaceVariant,
                        )
                    }
                }
            }

            SearchPillField(
                query = query,
                hint = stringResource(R.string.app_picker_search),
                onQueryChange = { query = it },
                modifier = Modifier.padding(horizontal = 20.dp),
            )

            Box(Modifier.weight(1f).fillMaxWidth()) {
                when {
                    viewModel.appsLoading ->
                        Box(Modifier.fillMaxSize(), contentAlignment = Alignment.Center) {
                            LoadingIndicator()
                        }
                    viewModel.appsLoadFailed ->
                        Column(
                            Modifier.align(Alignment.Center),
                            horizontalAlignment = Alignment.CenterHorizontally,
                        ) {
                            Text(stringResource(R.string.app_picker_load_error))
                            TextButton(onClick = viewModel::loadAvailableApps) {
                                Text(stringResource(R.string.action_retry))
                            }
                        }
                    apps.isEmpty() ->
                        Box(
                            Modifier.fillMaxSize().padding(24.dp),
                            contentAlignment = Alignment.Center,
                        ) {
                            Text(
                                text =
                                    stringResource(
                                        if (query.isBlank()) R.string.app_picker_empty
                                        else R.string.app_picker_no_results
                                    ),
                                color = colors.onSurfaceVariant,
                            )
                        }
                    else ->
                        LazyColumn(
                            contentPadding = PaddingValues(horizontal = 16.dp, vertical = 4.dp),
                            verticalArrangement = Arrangement.spacedBy(2.dp),
                        ) {
                            itemsIndexed(apps, key = { _, app -> app.packageName }) { index, app ->
                                val checked = app.packageName in selected
                                val rowShape = ExpressiveShapes.grouped(index, apps.size)
                                val action =
                                    if (quickStart) {
                                        Modifier.toggleable(
                                            value = checked,
                                            role = Role.Checkbox,
                                            onValueChange = { enabled ->
                                                haptics.tick()
                                                selected =
                                                    if (enabled) selected + app.packageName
                                                    else selected - app.packageName
                                            },
                                        )
                                    } else {
                                        Modifier.clickable {
                                            haptics.confirm()
                                            viewModel.registerGame(app.packageName)
                                            onDismiss()
                                        }
                                    }
                                Surface(
                                    shape = rowShape,
                                    color =
                                        if (quickStart && checked) colors.surfaceBright
                                        else colors.surfaceContainerLow,
                                    border = BorderStroke(1.dp, colors.outlineVariant),
                                ) {
                                    Row(
                                        modifier = Modifier.fillMaxWidth().then(action).padding(12.dp),
                                        horizontalArrangement = Arrangement.spacedBy(12.dp),
                                        verticalAlignment = Alignment.CenterVertically,
                                    ) {
                                        GameAppIcon(
                                            icon = app.icon,
                                            modifier = Modifier.size(42.dp),
                                            shape = RoundedCornerShape(11.dp),
                                        )
                                        Column(Modifier.weight(1f)) {
                                            Text(
                                                text = app.label,
                                                style = MaterialTheme.typography.titleSmall.copy(fontWeight = FontWeight.SemiBold),
                                                color = colors.onSurface,
                                                maxLines = 1,
                                                overflow = TextOverflow.Ellipsis,
                                            )
                                            Text(
                                                text = app.packageName,
                                                style = MaterialTheme.typography.bodySmall,
                                                color = colors.onSurfaceVariant,
                                                maxLines = 1,
                                                overflow = TextOverflow.Ellipsis,
                                            )
                                        }
                                        if (quickStart) {
                                            Checkbox(checked = checked, onCheckedChange = null)
                                        } else {
                                            ShapedIcon(
                                                icon = Icons.Rounded.Add,
                                                shape = RoundedCornerShape(9.dp),
                                                container = colors.surfaceBright,
                                                content = colors.onSurface,
                                                size = 34.dp,
                                                iconSize = 18.dp,
                                            )
                                        }
                                    }
                                }
                            }
                        }
                }
            }

            Row(
                modifier = Modifier.fillMaxWidth().padding(horizontal = 24.dp, vertical = 12.dp),
                horizontalArrangement = Arrangement.spacedBy(12.dp),
                verticalAlignment = Alignment.CenterVertically,
            ) {
                TextButton(onClick = onDismiss) {
                    Text(stringResource(android.R.string.cancel), color = colors.onSurface)
                }
                if (quickStart) {
                    Button(
                        onClick = {
                            haptics.confirm()
                            viewModel.updateQuickStartApps(selected.joinToString(","))
                            onDismiss()
                        },
                        shape = RoundedCornerShape(12.dp),
                        colors = ButtonDefaults.buttonColors(
                            containerColor = colors.primary,
                            contentColor = colors.onPrimary,
                        ),
                        modifier = Modifier.weight(1f).heightIn(min = 48.dp),
                    ) {
                        Icon(Icons.Rounded.Check, contentDescription = null, modifier = Modifier.size(18.dp))
                        Spacer(Modifier.width(8.dp))
                        Text(
                            text = "${stringResource(R.string.save)} (${selected.size})",
                            style = MaterialTheme.typography.titleSmall.copy(fontWeight = FontWeight.SemiBold),
                        )
                    }
                }
            }
        }
    }
}

@Composable
fun GameOptionsSheet(
    game: RegisteredGame,
    viewModel: SettingsViewModel,
    onManageDrivers: () -> Unit,
    onDismiss: () -> Unit,
) {
    val colors = GameSpaceTheme.colors
    val haptics = rememberGameSpaceHaptics()
    var vulkanDialog by rememberSaveable { mutableStateOf(false) }
    var vulkanDriver by
        remember(game.packageName) { mutableStateOf(viewModel.getVulkanDriver(game.packageName)) }
    val hasVulkanDrivers =
        remember(game.packageName) { viewModel.canUseVulkanDriver(game.packageName) }
    val vulkanDrivers =
        listOf<Pair<String?, String>>(null to stringResource(R.string.vulkan_driver_system)) +
            viewModel.vulkanDrivers.map { it.id to it.name }
    val currentVulkanDriver =
        vulkanDrivers.firstOrNull { it.first == vulkanDriver } ?: vulkanDrivers.first()
    var driverDialog by rememberSaveable { mutableStateOf(false) }
    var removeDialog by rememberSaveable { mutableStateOf(false) }
    var driver by
        remember(game.packageName) {
            mutableStateOf(viewModel.getAngleDriverChoice(game.packageName))
        }
    var lowResolution by
        remember(game.packageName) { mutableStateOf(viewModel.isLowResolution(game.packageName)) }
    val hasAngle = remember(game.packageName) { viewModel.angleFeatureAvailable }
    val modes = listOf(1, 2, 3)
    val drivers =
        listOf(
            GameModeUtils.DRIVER_CHOICE_DEFAULT to stringResource(R.string.game_driver_default),
            GameModeUtils.DRIVER_CHOICE_ANGLE to stringResource(R.string.game_driver_angle),
            GameModeUtils.DRIVER_CHOICE_NATIVE to stringResource(R.string.game_driver_native),
        )

    SettingsModalBottomSheet(
        onDismissRequest = onDismiss,
        sheetState = rememberModalBottomSheetState(skipPartiallyExpanded = true),
    ) {
        Column(
            modifier =
                Modifier.fillMaxWidth()
                    .verticalScroll(rememberScrollState())
                    .padding(start = 22.dp, end = 22.dp, bottom = 24.dp),
            verticalArrangement = Arrangement.spacedBy(20.dp),
        ) {
            Row(
                verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.spacedBy(16.dp),
            ) {
                GameAppIcon(
                    icon = game.icon,
                    modifier = Modifier.size(52.dp),
                    shape = RoundedCornerShape(13.dp),
                )
                Column(Modifier.weight(1f), verticalArrangement = Arrangement.spacedBy(2.dp)) {
                    Text(
                        text = game.label,
                        style = MaterialTheme.typography.titleLarge,
                        color = colors.onSurface,
                        maxLines = 1,
                        overflow = TextOverflow.Ellipsis,
                    )
                    Text(
                        text = game.packageName,
                        style = MaterialTheme.typography.bodySmall,
                        color = colors.onSurfaceVariant,
                        maxLines = 1,
                        overflow = TextOverflow.Ellipsis,
                    )
                }
                MorphButton(
                    onClick = {
                        haptics.confirm()
                        viewModel.launchGame(game.packageName)
                        onDismiss()
                    },
                    contentDescription = stringResource(R.string.launch_game),
                    size = 44.dp,
                    icon = Icons.Rounded.PlayArrow,
                    container = colors.primary,
                    content = colors.onPrimary,
                )
            }

            SettingsSection(
                title = stringResource(R.string.per_app_mode_title),
                icon = Icons.Rounded.Tune,
                toneIndex = 0,
            ) {
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.spacedBy(8.dp),
                ) {
                    modes.forEach { mode ->
                        val selected = game.mode == mode
                        val bg by
                            animateColorAsState(
                                targetValue =
                                    if (selected) colors.primary
                                    else colors.surfaceBright,
                                animationSpec = GameSpaceMotion.fastEffects(),
                                label = "sheet_mode_bg",
                            )
                        val fg by
                            animateColorAsState(
                                targetValue =
                                    if (selected) colors.onPrimary else colors.onSurface,
                                animationSpec = GameSpaceMotion.fastEffects(),
                                label = "sheet_mode_fg",
                            )
                        val interaction = remember { MutableInteractionSource() }
                        Surface(
                            onClick = {
                                haptics.tick()
                                viewModel.updateGameMode(game.packageName, mode)
                            },
                            modifier = Modifier.weight(1f).pressScale(interaction),
                            interactionSource = interaction,
                            shape = RoundedCornerShape(12.dp),
                            color = bg,
                            contentColor = fg,
                            border =
                                if (selected) null
                                else BorderStroke(1.dp, colors.outlineVariant),
                        ) {
                            Column(
                                modifier = Modifier.padding(vertical = 12.dp, horizontal = 8.dp),
                                horizontalAlignment = Alignment.CenterHorizontally,
                                verticalArrangement = Arrangement.spacedBy(6.dp),
                            ) {
                                Icon(
                                    imageVector = gameModeIcon(mode),
                                    contentDescription = null,
                                    tint = fg,
                                    modifier = Modifier.size(20.dp),
                                )
                                Text(
                                    text = gameModeLabel(mode),
                                    style = MaterialTheme.typography.labelLarge,
                                    fontWeight = if (selected) FontWeight.Bold else FontWeight.Medium,
                                    maxLines = 1,
                                )
                            }
                        }
                    }
                }
            }

            val sheetRows = buildList<@Composable (Int, androidx.compose.ui.graphics.Shape) -> Unit> {
                add { idx, shape ->
                    CookieToggleRow(
                        icon = Icons.Rounded.AspectRatio,
                        title = stringResource(R.string.low_resolution_title),
                        summary = stringResource(R.string.low_resolution_summary),
                        checked = lowResolution,
                        onCheckedChange = {
                            viewModel.updateLowResolution(game.packageName, it)
                            lowResolution = it
                        },
                        shape = shape,
                        index = idx,
                    )
                }
                if (hasAngle) {
                    add { idx, shape ->
                        CookieActionRow(
                            icon = Icons.Rounded.Memory,
                            title = stringResource(R.string.per_app_angle_title),
                            summary = drivers.firstOrNull { it.first == driver }?.second,
                            shape = shape,
                            index = idx,
                        ) {
                            driverDialog = true
                        }
                    }
                }
                if (hasVulkanDrivers) {
                    add { idx, shape ->
                        CookieActionRow(
                            icon = Icons.Rounded.Tune,
                            title = stringResource(R.string.vulkan_driver_title),
                            summary = currentVulkanDriver.second,
                            shape = shape,
                            index = idx,
                        ) {
                            if (viewModel.vulkanDrivers.isEmpty()) onManageDrivers()
                            else vulkanDialog = true
                        }
                    }
                }
            }
            GroupedColumn(count = sheetRows.size) { idx, shape ->
                sheetRows[idx](idx, shape)
            }

            Surface(
                onClick = {
                    haptics.reject()
                    removeDialog = true
                },
                shape = RoundedCornerShape(12.dp),
                color = colors.errorContainer,
                contentColor = colors.error,
                border = BorderStroke(1.dp, colors.error.copy(alpha = 0.35f)),
                modifier = Modifier.fillMaxWidth(),
            ) {
                Row(
                    modifier = Modifier.padding(vertical = 13.dp),
                    horizontalArrangement = Arrangement.spacedBy(8.dp, Alignment.CenterHorizontally),
                    verticalAlignment = Alignment.CenterVertically,
                ) {
                    Icon(Icons.Rounded.DeleteOutline, contentDescription = null, modifier = Modifier.size(18.dp))
                    Text(
                        text = stringResource(R.string.game_remove_title),
                        style = MaterialTheme.typography.titleSmall,
                        fontWeight = FontWeight.SemiBold,
                    )
                }
            }
        }
    }

    if (driverDialog) {
        SettingsChoiceDialog(
            stringResource(R.string.per_app_angle_title),
            drivers,
            driver,
            {
                viewModel.updateAngleDriverChoice(game.packageName, it)
                driver = it
            },
        ) {
            driverDialog = false
        }
    }
    if (vulkanDialog) {
        SettingsChoiceDialog(
            stringResource(R.string.vulkan_driver_title),
            vulkanDrivers,
            currentVulkanDriver.first,
            {
                viewModel.updateVulkanDriver(game.packageName, it)
                vulkanDriver = it
            },
        ) {
            vulkanDialog = false
        }
    }
    if (removeDialog) {
        AlertDialog(
            onDismissRequest = { removeDialog = false },
            icon = { Icon(Icons.Rounded.DeleteOutline, null) },
            title = { Text(stringResource(R.string.game_remove_title)) },
            text = { Text(stringResource(R.string.game_remove_message, game.label)) },
            confirmButton = {
                TextButton(
                    onClick = {
                        viewModel.unregisterGame(game.packageName)
                        onDismiss()
                    },
                    colors = ButtonDefaults.textButtonColors(contentColor = colors.error),
                ) {
                    Text(stringResource(R.string.game_remove_action))
                }
            },
            dismissButton = {
                TextButton(onClick = { removeDialog = false }) {
                    Text(stringResource(android.R.string.cancel))
                }
            },
        )
    }
}
