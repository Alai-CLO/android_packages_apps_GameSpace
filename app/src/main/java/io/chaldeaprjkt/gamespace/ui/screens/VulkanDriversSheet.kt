/*
 * Copyright (C) 2024-2026 Lunaris AOSP
 * SPDX-License-Identifier: Apache-2.0
 */

@file:OptIn(
    androidx.compose.material3.ExperimentalMaterial3Api::class,
    androidx.compose.material3.ExperimentalMaterial3ExpressiveApi::class,
)

package io.chaldeaprjkt.gamespace.ui.screens

import androidx.activity.compose.rememberLauncherForActivityResult
import androidx.activity.result.contract.ActivityResultContracts
import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.rounded.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.unit.dp
import io.chaldeaprjkt.gamespace.R
import io.chaldeaprjkt.gamespace.data.VulkanDriver
import io.chaldeaprjkt.gamespace.ui.components.*
import io.chaldeaprjkt.gamespace.ui.theme.GameSpaceTheme
import io.chaldeaprjkt.gamespace.ui.viewmodel.SettingsViewModel

@Composable
fun VulkanDriversSheet(viewModel: SettingsViewModel, onDismiss: () -> Unit) {
    val colors = GameSpaceTheme.colors
    var removing by remember { mutableStateOf<VulkanDriver?>(null) }
    val importer =
        rememberLauncherForActivityResult(ActivityResultContracts.OpenDocument()) { uri ->
            uri?.let(viewModel::importVulkanDriver)
        }
    SettingsModalBottomSheet(
        onDismissRequest = onDismiss,
        sheetState = rememberModalBottomSheetState(skipPartiallyExpanded = true),
    ) {
        Column(
            Modifier.fillMaxWidth()
                .verticalScroll(rememberScrollState())
                .padding(start = 20.dp, end = 20.dp, bottom = 24.dp),
            verticalArrangement = Arrangement.spacedBy(18.dp),
        ) {
            SettingsHeading(
                stringResource(R.string.vulkan_drivers_title),
                stringResource(R.string.vulkan_drivers_warning),
            )
            Button(
                onClick = { importer.launch(arrayOf("*/*")) },
                enabled = !viewModel.vulkanDriverImporting,
                shape = RoundedCornerShape(12.dp),
                colors = ButtonDefaults.buttonColors(
                    containerColor = colors.primary,
                    contentColor = colors.onPrimary,
                ),
                modifier = Modifier.fillMaxWidth().heightIn(min = 50.dp),
            ) {
                Icon(Icons.Rounded.Add, null, modifier = Modifier.size(18.dp))
                Spacer(Modifier.width(8.dp))
                Text(
                    stringResource(
                        if (viewModel.vulkanDriverImporting) R.string.vulkan_driver_importing
                        else R.string.vulkan_driver_import
                    ),
                    style = MaterialTheme.typography.titleSmall,
                )
            }
            if (viewModel.vulkanDrivers.isNotEmpty()) {
                SettingsSection(
                    stringResource(R.string.vulkan_drivers_imported),
                    Icons.Rounded.Memory,
                ) {
                    GroupedColumn(count = viewModel.vulkanDrivers.size) { index, _ ->
                        val driver = viewModel.vulkanDrivers[index]
                        Row(
                            Modifier.fillMaxWidth()
                                .heightIn(min = 58.dp)
                                .padding(start = 16.dp, end = 8.dp),
                            horizontalArrangement = Arrangement.spacedBy(12.dp),
                            verticalAlignment = Alignment.CenterVertically,
                        ) {
                            Text(
                                driver.name,
                                Modifier.weight(1f),
                                style = MaterialTheme.typography.titleSmall,
                                color = colors.onSurface,
                            )
                            IconButton(onClick = { removing = driver }) {
                                Icon(
                                    Icons.Rounded.DeleteOutline,
                                    stringResource(R.string.vulkan_driver_remove_title),
                                    tint = colors.error,
                                )
                            }
                        }
                    }
                }
            }
        }
    }
    removing?.let { driver ->
        AlertDialog(
            onDismissRequest = { removing = null },
            containerColor = colors.surfaceContainerLow,
            shape = RoundedCornerShape(18.dp),
            icon = { Icon(Icons.Rounded.DeleteOutline, null, tint = colors.error) },
            title = { Text(stringResource(R.string.vulkan_driver_remove_title), color = colors.onSurface) },
            text = { Text(stringResource(R.string.vulkan_driver_remove_message, driver.name), color = colors.onSurfaceVariant) },
            confirmButton = {
                TextButton(
                    onClick = {
                        viewModel.removeVulkanDriver(driver.id)
                        removing = null
                    },
                    colors = ButtonDefaults.textButtonColors(contentColor = colors.error),
                ) {
                    Text(stringResource(R.string.game_remove_action))
                }
            },
            dismissButton = {
                TextButton(onClick = { removing = null }) {
                    Text(stringResource(android.R.string.cancel), color = colors.onSurface)
                }
            },
        )
    }
}
