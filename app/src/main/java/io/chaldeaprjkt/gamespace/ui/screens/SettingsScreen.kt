/*
 * Copyright (C) 2024-2026 Lunaris AOSP
 * SPDX-License-Identifier: Apache-2.0
 */

@file:OptIn(
    androidx.compose.material3.ExperimentalMaterial3Api::class,
    androidx.compose.material3.ExperimentalMaterial3ExpressiveApi::class,
)

package io.chaldeaprjkt.gamespace.ui.screens

import androidx.activity.compose.BackHandler
import androidx.compose.animation.AnimatedContent
import androidx.compose.animation.AnimatedVisibility
import androidx.compose.animation.SizeTransform
import androidx.compose.animation.animateColorAsState
import androidx.compose.animation.core.Animatable
import androidx.compose.animation.core.CubicBezierEasing
import androidx.compose.animation.core.LinearEasing
import androidx.compose.animation.core.animateDpAsState
import androidx.compose.animation.core.tween
import androidx.compose.animation.fadeIn
import androidx.compose.animation.fadeOut
import androidx.compose.animation.scaleIn
import androidx.compose.animation.scaleOut
import androidx.compose.animation.slideInHorizontally
import androidx.compose.animation.slideOutHorizontally
import androidx.compose.animation.togetherWith
import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.Canvas
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.interaction.MutableInteractionSource
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.WindowInsets
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.offset
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.statusBarsPadding
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.LazyListState
import androidx.compose.foundation.lazy.LazyRow
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.lazy.rememberLazyListState
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.text.BasicTextField
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.rounded.ArrowBack
import androidx.compose.material.icons.rounded.Add
import androidx.compose.material.icons.rounded.AutoAwesome
import androidx.compose.material.icons.rounded.BatteryChargingFull
import androidx.compose.material.icons.rounded.Bolt
import androidx.compose.material.icons.rounded.BrightnessAuto
import androidx.compose.material.icons.rounded.Call
import androidx.compose.material.icons.rounded.CenterFocusStrong
import androidx.compose.material.icons.rounded.CleaningServices
import androidx.compose.material.icons.rounded.Close
import androidx.compose.material.icons.rounded.Dashboard
import androidx.compose.material.icons.rounded.DoNotDisturbOn
import androidx.compose.material.icons.rounded.Gamepad
import androidx.compose.material.icons.rounded.Layers
import androidx.compose.material.icons.rounded.Insights
import androidx.compose.material.icons.rounded.Memory
import androidx.compose.material.icons.rounded.MusicNote
import androidx.compose.material.icons.rounded.Notifications
import androidx.compose.material.icons.rounded.NotificationsActive
import androidx.compose.material.icons.rounded.Opacity
import androidx.compose.material.icons.rounded.Palette
import androidx.compose.material.icons.rounded.PhoneInTalk
import androidx.compose.material.icons.rounded.PlayArrow
import androidx.compose.material.icons.rounded.RocketLaunch
import androidx.compose.material.icons.rounded.ScreenLockPortrait
import androidx.compose.material.icons.rounded.Screenshot
import androidx.compose.material.icons.rounded.Search
import androidx.compose.material.icons.rounded.Speed
import androidx.compose.material.icons.rounded.Timer
import androidx.compose.material.icons.rounded.SportsEsports
import androidx.compose.material.icons.rounded.TouchApp
import androidx.compose.material.icons.rounded.Vibration
import androidx.compose.material.icons.rounded.Visibility
import androidx.compose.material3.Icon
import androidx.compose.material3.LoadingIndicator
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Scaffold
import androidx.compose.material3.SnackbarHost
import androidx.compose.material3.SnackbarHostState
import androidx.compose.material3.Surface
import androidx.compose.material3.Switch
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableIntStateOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.alpha
import androidx.compose.ui.draw.clip
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.geometry.Size
import androidx.compose.ui.graphics.BlendMode
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.CompositingStrategy
import androidx.compose.ui.graphics.Path
import androidx.compose.ui.graphics.PathMeasure
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.StrokeCap
import androidx.compose.ui.graphics.StrokeJoin
import androidx.compose.ui.graphics.drawscope.Stroke
import androidx.compose.ui.graphics.drawscope.clipPath
import androidx.compose.ui.graphics.drawscope.rotate
import androidx.compose.ui.graphics.drawscope.withTransform
import androidx.compose.ui.graphics.graphicsLayer
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.res.pluralStringResource
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.Dp
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import io.chaldeaprjkt.gamespace.R
import io.chaldeaprjkt.gamespace.ui.components.CookieActionRow
import io.chaldeaprjkt.gamespace.ui.components.CookieSliderRow
import io.chaldeaprjkt.gamespace.ui.components.CookieToggleRow
import io.chaldeaprjkt.gamespace.ui.components.ExpressiveActionCard
import io.chaldeaprjkt.gamespace.ui.components.GameAppIcon
import io.chaldeaprjkt.gamespace.ui.components.GroupedColumn
import io.chaldeaprjkt.gamespace.ui.components.MorphButton
import io.chaldeaprjkt.gamespace.ui.components.SettingsChoiceDialog
import io.chaldeaprjkt.gamespace.ui.components.SettingsHeading
import io.chaldeaprjkt.gamespace.ui.components.SettingsNavigation
import io.chaldeaprjkt.gamespace.ui.components.SettingsSection
import io.chaldeaprjkt.gamespace.ui.components.ShapedIcon
import io.chaldeaprjkt.gamespace.ui.components.TonalIconButton
import io.chaldeaprjkt.gamespace.ui.components.pressScale
import io.chaldeaprjkt.gamespace.ui.theme.ExpressiveShapes
import io.chaldeaprjkt.gamespace.ui.theme.EyebrowTextStyle
import io.chaldeaprjkt.gamespace.ui.theme.GameSpaceMotion
import io.chaldeaprjkt.gamespace.ui.theme.GameSpaceTheme
import io.chaldeaprjkt.gamespace.ui.theme.GameSpaceThemeMode
import io.chaldeaprjkt.gamespace.ui.theme.WordmarkTextStyle
import io.chaldeaprjkt.gamespace.ui.theme.rememberGameSpaceHaptics
import io.chaldeaprjkt.gamespace.ui.theme.sectionLabel
import io.chaldeaprjkt.gamespace.ui.viewmodel.RegisteredGame
import io.chaldeaprjkt.gamespace.ui.viewmodel.SettingsViewModel
import kotlin.math.PI
import kotlin.math.cos
import kotlin.math.roundToInt
import kotlin.math.sin

@Composable
fun SettingsScreen(viewModel: SettingsViewModel, onBack: () -> Unit) {
    var tab by rememberSaveable { mutableIntStateOf(0) }
    var picker by rememberSaveable { mutableStateOf<String?>(null) }
    var selectedGame by rememberSaveable { mutableStateOf<String?>(null) }
    var driversSheet by rememberSaveable { mutableStateOf(false) }
    val gamesScroll = rememberLazyListState()
    val settingsScroll = rememberLazyListState()
    val crosshairScroll = rememberLazyListState()
    val snackbar = remember { SnackbarHostState() }
    val haptics = rememberGameSpaceHaptics()
    val colors = GameSpaceTheme.colors
    var showLaunchAnimation by rememberSaveable { mutableStateOf(true) }

    val openPicker: (String) -> Unit = {
        viewModel.loadAvailableApps()
        picker = it
    }

    BackHandler(enabled = tab != 0 && picker == null && selectedGame == null) { tab = 0 }

    LaunchedEffect(viewModel.message) {
        viewModel.message?.let {
            snackbar.showSnackbar(it)
            viewModel.clearMessage()
        }
    }

    Scaffold(
        containerColor = colors.surface,
        contentWindowInsets = WindowInsets(0),
        topBar = {
            BrandHeaderBar(
                tab = tab,
                onBack = { if (tab != 0) tab = 0 else onBack() },
                onAddGame = {
                    haptics.click()
                    openPicker("games")
                },
            )
        },
        snackbarHost = {
            SnackbarHost(snackbar, Modifier.padding(bottom = 96.dp, start = 16.dp, end = 16.dp))
        },
    ) { padding ->
        Box(Modifier.fillMaxSize().padding(top = padding.calculateTopPadding())) {
            val dockSpace = 104.dp
            AnimatedContent(
                targetState = tab,
                transitionSpec = {
                    val direction = if (targetState > initialState) 1 else -1
                    val easing = CubicBezierEasing(0.2f, 0f, 0f, 1f)
                    (fadeIn(tween(240, delayMillis = 50, easing = easing)) +
                            slideInHorizontally(tween(320, easing = easing)) {
                                direction * (it / 10)
                            })
                        .togetherWith(
                            fadeOut(tween(140, easing = easing)) +
                                slideOutHorizontally(tween(260, easing = easing)) {
                                    -direction * (it / 12)
                                }
                        )
                        .using(SizeTransform(clip = false))
                },
                label = "gamespace_tab_content",
            ) { currentTab ->
                when (currentTab) {
                    0 ->
                        GamesPage(
                            viewModel = viewModel,
                            listState = gamesScroll,
                            onAdd = { openPicker("games") },
                            onGame = { selectedGame = it },
                            bottomPadding = dockSpace,
                        )
                    1 ->
                        OptionsPage(
                            viewModel = viewModel,
                            listState = settingsScroll,
                            onQuickStart = { openPicker("quick_start") },
                            onVulkanDrivers = { driversSheet = true },
                            bottomPadding = dockSpace,
                        )
                    else -> CrosshairScreen(viewModel, crosshairScroll, dockSpace)
                }
            }
            Box(Modifier.align(Alignment.BottomCenter)) {
                SettingsNavigation(selected = tab, onSelect = { tab = it })
            }
        }
    }

    when (picker) {
        "games" -> AppPickerSheet(viewModel, quickStart = false) { picker = null }
        "quick_start" -> AppPickerSheet(viewModel, quickStart = true) { picker = null }
    }

    selectedGame?.let { pkg ->
        val game = viewModel.registeredGames.firstOrNull { it.packageName == pkg }
        if (game != null) {
            GameOptionsSheet(
                game,
                viewModel,
                onManageDrivers = {
                    selectedGame = null
                    driversSheet = true
                },
                onDismiss = { selectedGame = null },
            )
        } else {
            selectedGame = null
        }
    }

    if (driversSheet) {
        VulkanDriversSheet(viewModel, onDismiss = { driversSheet = false })
    }

    if (showLaunchAnimation) {
        LunarisLaunchOverlay(onFinished = { showLaunchAnimation = false })
    }
}

@Composable
private fun BrandHeaderBar(
    tab: Int,
    onBack: () -> Unit,
    onAddGame: () -> Unit,
) {
    val colors = GameSpaceTheme.colors
    Row(
        modifier =
            Modifier.fillMaxWidth()
                .statusBarsPadding()
                .padding(horizontal = 16.dp, vertical = 12.dp),
        horizontalArrangement = Arrangement.spacedBy(12.dp),
        verticalAlignment = Alignment.CenterVertically,
    ) {
        TonalIconButton(
            icon = Icons.AutoMirrored.Rounded.ArrowBack,
            contentDescription = stringResource(R.string.action_back),
            onClick = onBack,
            size = 40.dp,
            iconSize = 20.dp,
            tint = colors.onSurface,
            containerColor = colors.surfaceContainerLow,
        )
        Text(
            text =
                stringResource(
                    when (tab) {
                        0 -> R.string.settings_title
                        1 -> R.string.settings_tab_settings
                        else -> R.string.tile_crosshair
                    }
                ),
            modifier = Modifier.weight(1f),
            style = MaterialTheme.typography.headlineSmall,
            color = colors.onSurface,
            maxLines = 1,
            softWrap = false,
            overflow = TextOverflow.Ellipsis,
        )
        AnimatedVisibility(
            visible = tab == 0,
            enter = fadeIn(tween(150)) + scaleIn(tween(150), initialScale = 0.9f),
            exit = fadeOut(tween(120)) + scaleOut(tween(120), targetScale = 0.9f),
        ) {
            MorphButton(
                onClick = onAddGame,
                contentDescription = stringResource(R.string.add_game),
                size = 40.dp,
                icon = Icons.Rounded.Add,
                container = colors.primary,
                content = colors.onPrimary,
            )
        }
    }
}

@Composable
private fun GamesPage(
    viewModel: SettingsViewModel,
    listState: LazyListState,
    onAdd: () -> Unit,
    onGame: (String) -> Unit,
    bottomPadding: Dp,
) {
    val colors = GameSpaceTheme.colors
    val haptics = rememberGameSpaceHaptics()

    LazyColumn(
        state = listState,
        contentPadding =
            PaddingValues(start = 16.dp, end = 16.dp, top = 4.dp, bottom = bottomPadding + 16.dp),
        verticalArrangement = Arrangement.spacedBy(14.dp),
    ) {
        item(key = "hero_summary") {
            LibraryHeroCard(
                totalGames = viewModel.registeredGames.size,
                onAdd = onAdd,
            )
        }

        item(key = "auto_detect") {
            Column(verticalArrangement = Arrangement.spacedBy(8.dp)) {
                Text(
                    text = "DETECTION",
                    style = EyebrowTextStyle,
                    color = colors.sectionLabel,
                    modifier = Modifier.padding(horizontal = 4.dp),
                )
                GroupedColumn(count = 1) { _, shape ->
                    CookieToggleRow(
                        icon = Icons.Rounded.AutoAwesome,
                        title = stringResource(R.string.auto_game_detect_title),
                        summary = stringResource(R.string.auto_game_detect_summary),
                        checked = viewModel.autoGameDetect,
                        onCheckedChange = viewModel::updateAutoGameDetect,
                        shape = shape,
                        index = 0,
                    )
                }
            }
        }

        when {
            viewModel.gamesLoading -> {
                item(key = "loading") {
                    Box(
                        Modifier.fillMaxWidth().padding(vertical = 36.dp),
                        contentAlignment = Alignment.Center,
                    ) {
                        LoadingIndicator()
                    }
                }
            }
            viewModel.registeredGames.isEmpty() -> {
                item(key = "empty") {
                    Surface(
                        shape = RoundedCornerShape(16.dp),
                        color = colors.surfaceContainerLow,
                        border = BorderStroke(1.dp, colors.outlineVariant),
                    ) {
                        Column(
                            modifier = Modifier.fillMaxWidth().padding(horizontal = 24.dp, vertical = 32.dp),
                            horizontalAlignment = Alignment.CenterHorizontally,
                            verticalArrangement = Arrangement.spacedBy(10.dp),
                        ) {
                            ShapedIcon(
                                icon = Icons.Rounded.Gamepad,
                                shape = RoundedCornerShape(14.dp),
                                container = colors.surfaceBright,
                                content = colors.onSurface,
                                size = 56.dp,
                                iconSize = 28.dp,
                            )
                            Text(
                                text = stringResource(R.string.library_empty_title),
                                style = MaterialTheme.typography.titleLarge,
                                color = colors.onSurface,
                            )
                            Text(
                                text = stringResource(R.string.library_empty_summary),
                                textAlign = TextAlign.Center,
                                style = MaterialTheme.typography.bodyMedium,
                                color = colors.onSurfaceVariant,
                            )
                        }
                    }
                }
            }
            else -> {
                item(key = "library_deck") {
                    Column(verticalArrangement = Arrangement.spacedBy(8.dp)) {
                        Text(
                            text = "LIBRARY  ·  ${viewModel.registeredGames.size}",
                            style = EyebrowTextStyle,
                            color = colors.sectionLabel,
                            modifier = Modifier.padding(horizontal = 4.dp),
                        )
                        GroupedColumn(count = viewModel.registeredGames.size) { index, shape ->
                            val game = viewModel.registeredGames[index]
                            GameDeckRow(
                                game = game,
                                shape = shape,
                                onClick = {
                                    haptics.click()
                                    onGame(game.packageName)
                                },
                                onLaunch = {
                                    haptics.confirm()
                                    viewModel.launchGame(game.packageName)
                                },
                            )
                        }
                    }
                }
            }
        }
    }
}

@Composable
private fun LibraryHeroCard(
    totalGames: Int,
    onAdd: () -> Unit,
) {
    val colors = GameSpaceTheme.colors
    Surface(
        onClick = onAdd,
        shape = RoundedCornerShape(16.dp),
        color = colors.surfaceContainerLow,
        contentColor = colors.onSurface,
        border = BorderStroke(1.dp, colors.outlineVariant),
    ) {
        Column(
            modifier = Modifier.fillMaxWidth().padding(18.dp),
            verticalArrangement = Arrangement.spacedBy(12.dp),
        ) {
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically,
            ) {
                Text(
                    text = "GAME LIBRARY",
                    style = EyebrowTextStyle,
                    color = colors.sectionLabel,
                )
                Surface(
                    shape = RoundedCornerShape(8.dp),
                    color = colors.surfaceBright,
                    border = BorderStroke(1.dp, colors.outlineVariant),
                ) {
                    Text(
                        text = pluralStringResource(R.plurals.library_game_count, totalGames, totalGames).uppercase(),
                        modifier = Modifier.padding(horizontal = 10.dp, vertical = 4.dp),
                        style = EyebrowTextStyle.copy(fontSize = 9.5.sp),
                        color = colors.onSurface,
                        maxLines = 1,
                        softWrap = false,
                    )
                }
            }
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.spacedBy(14.dp),
                verticalAlignment = Alignment.CenterVertically,
            ) {
                Column(
                    modifier = Modifier.weight(1f),
                    verticalArrangement = Arrangement.spacedBy(4.dp),
                ) {
                    Text(
                        text = stringResource(R.string.library_hero_title),
                        style = MaterialTheme.typography.titleLarge,
                        color = colors.onSurface,
                    )
                    Text(
                        text = stringResource(R.string.library_hero_summary),
                        style = MaterialTheme.typography.bodyMedium,
                        color = colors.onSurfaceVariant,
                    )
                }
                ShapedIcon(
                    icon = Icons.Rounded.SportsEsports,
                    shape = RoundedCornerShape(12.dp),
                    container = colors.surfaceBright,
                    content = colors.onSurface,
                    size = 46.dp,
                    iconSize = 23.dp,
                )
            }
        }
    }
}

@Composable
private fun GameDeckRow(
    game: RegisteredGame,
    shape: androidx.compose.ui.graphics.Shape,
    onClick: () -> Unit,
    onLaunch: () -> Unit,
) {
    val colors = GameSpaceTheme.colors
    Surface(
        onClick = onClick,
        shape = shape,
        color = colors.surfaceContainerLow,
        modifier = Modifier.fillMaxWidth(),
    ) {
        Row(
            modifier = Modifier.fillMaxWidth().padding(horizontal = 14.dp, vertical = 12.dp),
            horizontalArrangement = Arrangement.spacedBy(12.dp),
            verticalAlignment = Alignment.CenterVertically,
        ) {
            GameAppIcon(
                icon = game.icon,
                modifier = Modifier.size(44.dp),
                shape = RoundedCornerShape(11.dp),
            )
            Column(
                modifier = Modifier.weight(1f),
                verticalArrangement = Arrangement.spacedBy(2.dp),
            ) {
                Text(
                    text = game.label,
                    style = MaterialTheme.typography.titleMedium,
                    color = colors.onSurface,
                    maxLines = 1,
                    overflow = TextOverflow.Ellipsis,
                )
                Text(
                    text = gameModeLabel(game.mode),
                    style = MaterialTheme.typography.bodySmall,
                    color = colors.onSurfaceVariant,
                    maxLines = 1,
                )
            }
            TonalIconButton(
                icon = Icons.Rounded.PlayArrow,
                contentDescription = stringResource(R.string.launch_game),
                onClick = onLaunch,
                size = 38.dp,
                iconSize = 20.dp,
                tint = colors.onSurface,
                containerColor = colors.surfaceBright,
            )
        }
    }
}

@Composable
private fun OptionsPage(
    viewModel: SettingsViewModel,
    listState: LazyListState,
    onQuickStart: () -> Unit,
    onVulkanDrivers: () -> Unit,
    bottomPadding: Dp,
) {
    val colors = GameSpaceTheme.colors
    val haptics = rememberGameSpaceHaptics()
    var choice by rememberSaveable { mutableStateOf<String?>(null) }
    var searchQuery by rememberSaveable { mutableStateOf("") }
    val normalizedQuery = searchQuery.trim()

    val calls =
        listOf(
            0 to stringResource(R.string.in_game_calls_no_action),
            1 to stringResource(R.string.in_game_calls_auto_answer),
            2 to stringResource(R.string.in_game_calls_auto_reject),
        )
    val ringers =
        listOf(
            0 to stringResource(R.string.ringer_mode_silent),
            1 to stringResource(R.string.ringer_mode_vibrate),
            2 to stringResource(R.string.ringer_mode_normal),
            3 to stringResource(R.string.ringer_mode_no_change),
        )
    val refreshRates =
        listOf(0 to stringResource(R.string.refresh_rate_lock_none)) +
            viewModel.refreshRates.map { it to stringResource(R.string.refresh_rate_lock_entry, it) }
    val quickStartCount = viewModel.quickStartApps.split(',').count { it.isNotBlank() }

    fun matches(vararg texts: String): Boolean {
        if (normalizedQuery.isEmpty()) return true
        return texts.any { it.contains(normalizedQuery, ignoreCase = true) }
    }

    val notificationRows = buildList<@Composable (Int, androidx.compose.ui.graphics.Shape) -> Unit> {
        val t1 = stringResource(R.string.auto_dnd_title)
        val s1 = stringResource(R.string.auto_dnd_summary)
        if (matches(t1, s1)) {
            add { idx, shape ->
                CookieToggleRow(
                    Icons.Rounded.DoNotDisturbOn,
                    t1,
                    s1,
                    viewModel.autoDnd,
                    viewModel::updateAutoDnd,
                    shape,
                    idx,
                )
            }
        }
        val t2 = stringResource(R.string.call_overlay_enabled_title)
        val s2 = stringResource(R.string.call_overlay_enabled_summary)
        if (matches(t2, s2)) {
            add { idx, shape ->
                CookieToggleRow(
                    Icons.Rounded.PhoneInTalk,
                    t2,
                    s2,
                    viewModel.callOverlayEnabled,
                    viewModel::updateCallOverlay,
                    shape,
                    idx,
                )
            }
        }
        val t3 = stringResource(R.string.in_game_calls_title)
        val s3 = calls.firstOrNull { it.first == viewModel.callsMode }?.second
        if (matches(t3, s3.orEmpty())) {
            add { idx, shape ->
                CookieActionRow(Icons.Rounded.Call, t3, s3, shape = shape, index = idx) {
                    choice = "calls"
                }
            }
        }
        if (viewModel.callsMode != 0) {
            val td = stringResource(R.string.in_game_calls_delay_title)
            val sd =
                if (viewModel.callsDelay == 0)
                    stringResource(R.string.in_game_calls_delay_immediately)
                else stringResource(R.string.in_game_calls_delay_entry, viewModel.callsDelay)
            if (matches(td, sd)) {
                add { idx, shape ->
                    CookieSliderRow(
                        Icons.Rounded.Timer,
                        td,
                        viewModel.callsDelay.toFloat(),
                        sd,
                        0f..10f,
                        { viewModel.updateCallsDelay(it.roundToInt()) },
                        shape,
                        idx,
                    )
                }
            }
        }
        val t4 = stringResource(R.string.ringer_mode_title)
        val s4 = ringers.firstOrNull { it.first == viewModel.ringerMode }?.second
        if (matches(t4, s4.orEmpty())) {
            add { idx, shape ->
                CookieActionRow(
                    Icons.Rounded.NotificationsActive,
                    t4,
                    s4,
                    shape = shape,
                    index = idx,
                ) {
                    choice = "ringer"
                }
            }
        }
        val t5 = stringResource(R.string.danmaku_notification_mode_title)
        val s5 = stringResource(R.string.danmaku_notification_mode_summary)
        if (matches(t5, s5)) {
            add { idx, shape ->
                CookieToggleRow(
                    Icons.Rounded.Notifications,
                    t5,
                    s5,
                    viewModel.danmakuNotification,
                    viewModel::updateDanmakuNotification,
                    shape,
                    idx,
                )
            }
        }
    }

    val displayRows = buildList<@Composable (Int, androidx.compose.ui.graphics.Shape) -> Unit> {
        val t1 = stringResource(R.string.auto_brightness_disabled_title)
        val s1 = stringResource(R.string.auto_brightness_disabled_summary)
        if (matches(t1, s1)) {
            add { idx, shape ->
                CookieToggleRow(
                    Icons.Rounded.BrightnessAuto,
                    t1,
                    s1,
                    viewModel.noAutoBrightness,
                    viewModel::updateNoAutoBrightness,
                    shape,
                    idx,
                )
            }
        }
        if (viewModel.outdoorModeSupported) {
            val tom = stringResource(R.string.auto_outdoor_mode_disabled_title)
            val som = stringResource(R.string.auto_outdoor_mode_disabled_summary)
            if (matches(tom, som)) {
                add { idx, shape ->
                    CookieToggleRow(
                        Icons.Rounded.BrightnessAuto,
                        tom,
                        som,
                        viewModel.noAutoOutdoorMode,
                        viewModel::updateNoAutoOutdoorMode,
                        shape,
                        idx,
                    )
                }
            }
        }
        if (viewModel.refreshRates.size > 1) {
            val trr = stringResource(R.string.refresh_rate_lock_title)
            val srr =
                (refreshRates.firstOrNull { it.first == viewModel.refreshRateLock }
                        ?: refreshRates.first())
                    .second
            if (matches(trr, srr)) {
                add { idx, shape ->
                    CookieActionRow(Icons.Rounded.Speed, trr, srr, shape = shape, index = idx) {
                        choice = "refresh_rate"
                    }
                }
            }
        }
        val t2 = stringResource(R.string.stay_awake_title)
        val s2 = stringResource(R.string.stay_awake_summary)
        if (matches(t2, s2)) {
            add { idx, shape ->
                CookieToggleRow(
                    Icons.Rounded.Visibility,
                    t2,
                    s2,
                    viewModel.stayAwake,
                    viewModel::updateStayAwake,
                    shape,
                    idx,
                )
            }
        }
        val t3 = stringResource(R.string.lock_gesture_title)
        val s3 = stringResource(R.string.lock_gesture_summary)
        if (matches(t3, s3)) {
            add { idx, shape ->
                CookieToggleRow(
                    Icons.Rounded.TouchApp,
                    t3,
                    s3,
                    viewModel.lockGesture,
                    viewModel::updateLockGesture,
                    shape,
                    idx,
                )
            }
        }
        val t4 = stringResource(R.string.three_screenshot_disabled_title)
        val s4 = stringResource(R.string.three_screenshot_disabled_summary)
        if (matches(t4, s4)) {
            add { idx, shape ->
                CookieToggleRow(
                    Icons.Rounded.Screenshot,
                    t4,
                    s4,
                    viewModel.noThreeScreenshot,
                    viewModel::updateNoThreeScreenshot,
                    shape,
                    idx,
                )
            }
        }
        val t5 = stringResource(R.string.double_tap_to_sleep_title)
        val s5 = stringResource(R.string.double_tap_to_sleep_summary)
        if (matches(t5, s5)) {
            add { idx, shape ->
                CookieToggleRow(
                    Icons.Rounded.ScreenLockPortrait,
                    t5,
                    s5,
                    viewModel.noDoubleTapToSleep,
                    viewModel::updateNoDoubleTapToSleep,
                    shape,
                    idx,
                )
            }
        }
        if (viewModel.highTouchPollingSupported) {
            val tht = stringResource(R.string.high_touch_polling_rate_title)
            val sht = stringResource(R.string.high_touch_polling_rate_summary)
            if (matches(tht, sht)) {
                add { idx, shape ->
                    CookieToggleRow(
                        Icons.Rounded.TouchApp,
                        tht,
                        sht,
                        viewModel.highTouchPollingRate,
                        viewModel::updateHighTouchPollingRate,
                        shape,
                        idx,
                    )
                }
            }
        }
        if (viewModel.hasVibrator) {
            val t6 = stringResource(R.string.pulse_bass_haptics_disabled_title)
            val s6 = stringResource(R.string.pulse_bass_haptics_disabled_summary)
            if (matches(t6, s6)) {
                add { idx, shape ->
                    CookieToggleRow(
                        Icons.Rounded.Vibration,
                        t6,
                        s6,
                        viewModel.noPulseBassHaptics,
                        viewModel::updateNoPulseBassHaptics,
                        shape,
                        idx,
                    )
                }
            }
        }
    }

    val sidebarRows = buildList<@Composable (Int, androidx.compose.ui.graphics.Shape) -> Unit> {
        val t1 = stringResource(R.string.music_player_enabled_title)
        val s1 = stringResource(R.string.music_player_enabled_summary)
        if (matches(t1, s1)) {
            add { idx, shape ->
                CookieToggleRow(
                    Icons.Rounded.MusicNote,
                    t1,
                    s1,
                    viewModel.musicPlayerEnabled,
                    viewModel::updateMusicPlayerEnabled,
                    shape,
                    idx,
                )
            }
        }
        val t2 = stringResource(R.string.quick_start_apps_title)
        val s2 =
            pluralStringResource(R.plurals.quick_start_app_count, quickStartCount, quickStartCount)
        if (matches(t2, s2)) {
            add { idx, shape ->
                CookieActionRow(Icons.Rounded.RocketLaunch, t2, s2, shape = shape, index = idx) {
                    onQuickStart()
                }
            }
        }
        val t3 = stringResource(R.string.icon_idle_opacity_title)
        if (matches(t3)) {
            add { idx, shape ->
                CookieSliderRow(
                    Icons.Rounded.Opacity,
                    t3,
                    viewModel.iconIdleAlpha,
                    stringResource(
                        R.string.settings_value_percent,
                        viewModel.iconIdleAlpha.roundToInt(),
                    ),
                    5f..100f,
                    viewModel::updateIconIdleAlpha,
                    shape,
                    idx,
                )
            }
        }
    }

    val optimizationRows = buildList<@Composable (Int, androidx.compose.ui.graphics.Shape) -> Unit> {
        val ts = stringResource(R.string.session_summary_setting_title)
        val ss = stringResource(R.string.session_summary_setting_summary)
        if (matches(ts, ss)) {
            add { idx, shape ->
                CookieToggleRow(
                    Icons.Rounded.Insights,
                    ts,
                    ss,
                    viewModel.sessionSummary,
                    viewModel::updateSessionSummary,
                    shape,
                    idx,
                )
            }
        }
        val tsr = stringResource(R.string.stop_recording_on_exit_title)
        val ssr = stringResource(R.string.stop_recording_on_exit_summary)
        if (matches(tsr, ssr)) {
            add { idx, shape ->
                CookieToggleRow(
                    Icons.Rounded.Timer,
                    tsr,
                    ssr,
                    viewModel.stopRecordingOnExit,
                    viewModel::updateStopRecordingOnExit,
                    shape,
                    idx,
                )
            }
        }
        val thw = stringResource(R.string.heat_warning_title)
        val shw = stringResource(R.string.heat_warning_summary)
        if (matches(thw, shw)) {
            add { idx, shape ->
                CookieToggleRow(
                    Icons.Rounded.NotificationsActive,
                    thw,
                    shw,
                    viewModel.heatWarning,
                    viewModel::updateHeatWarning,
                    shape,
                    idx,
                )
            }
            if (viewModel.heatWarning) {
                add { idx, shape ->
                    CookieSliderRow(
                        Icons.Rounded.Speed,
                        stringResource(R.string.heat_warning_temp_title),
                        viewModel.heatWarningTemp.toFloat(),
                        stringResource(R.string.heat_warning_temp_entry, viewModel.heatWarningTemp),
                        40f..55f,
                        { viewModel.updateHeatWarningTemp(it.roundToInt()) },
                        shape,
                        idx,
                    )
                }
                add { idx, shape ->
                    CookieToggleRow(
                        Icons.Rounded.BatteryChargingFull,
                        stringResource(R.string.heat_battery_mode_title),
                        stringResource(R.string.heat_battery_mode_summary),
                        viewModel.heatBatteryMode,
                        viewModel::updateHeatBatteryMode,
                        shape,
                        idx,
                    )
                }
            }
        }
        val t1 = stringResource(R.string.game_memory_management_title)
        val s1 = stringResource(R.string.game_memory_management_summary)
        if (matches(t1, s1)) {
            add { idx, shape ->
                CookieToggleRow(
                    Icons.Rounded.Memory,
                    t1,
                    s1,
                    viewModel.memoryManagement,
                    viewModel::updateMemoryManagement,
                    shape,
                    idx,
                )
            }
        }
        val t2 = stringResource(R.string.game_cache_management_title)
        val s2 = stringResource(R.string.game_cache_management_summary_low_storage)
        if (matches(t2, s2)) {
            add { idx, shape ->
                CookieToggleRow(
                    Icons.Rounded.CleaningServices,
                    t2,
                    s2,
                    viewModel.cacheManagement,
                    viewModel::updateCacheManagement,
                    shape,
                    idx,
                )
            }
        }
        if (viewModel.vulkanDriversSupported) {
            val tvk = stringResource(R.string.vulkan_drivers_title)
            val svk = stringResource(R.string.vulkan_drivers_summary)
            if (matches(tvk, svk)) {
                add { idx, shape ->
                    CookieActionRow(Icons.Rounded.Memory, tvk, svk, shape = shape, index = idx) {
                        onVulkanDrivers()
                    }
                }
            }
        }
        if (viewModel.isBypassSupported) {
            val t3 = stringResource(R.string.bypass_charge_enabled_title)
            val s3 = stringResource(R.string.bypass_charge_enabled_summary)
            if (matches(t3, s3)) {
                add { idx, shape ->
                    CookieToggleRow(
                        Icons.Rounded.BatteryChargingFull,
                        t3,
                        s3,
                        viewModel.bypassChargeEnabled,
                        viewModel::updateBypassChargeEnabled,
                        shape,
                        idx,
                    )
                }
            }
        }
    }

    LazyColumn(
        state = listState,
        contentPadding =
            PaddingValues(start = 16.dp, end = 16.dp, top = 4.dp, bottom = bottomPadding + 16.dp),
        verticalArrangement = Arrangement.spacedBy(18.dp),
    ) {
        item(key = "heading") {
            SettingsHeading(
                title = stringResource(R.string.in_game_preferences_title),
                subtitle = stringResource(R.string.settings_options_subtitle),
            )
        }
        item(key = "search") {
            SearchPillField(
                query = searchQuery,
                hint = stringResource(R.string.settings_search_hint),
                onQueryChange = { searchQuery = it },
            )
        }
        if (notificationRows.isNotEmpty()) {
            item(key = "notifications") {
                SettingsSection(
                    title = stringResource(R.string.settings_notifications),
                    icon = Icons.Rounded.Notifications,
                    toneIndex = 1,
                ) {
                    GroupedColumn(count = notificationRows.size) { index, shape ->
                        notificationRows[index](index, shape)
                    }
                }
            }
        }
        if (displayRows.isNotEmpty()) {
            item(key = "display") {
                SettingsSection(
                    title = stringResource(R.string.settings_display),
                    icon = Icons.Rounded.TouchApp,
                    toneIndex = 2,
                ) {
                    GroupedColumn(count = displayRows.size) { index, shape ->
                        displayRows[index](index, shape)
                    }
                }
            }
        }
        if (sidebarRows.isNotEmpty()) {
            item(key = "sidebar") {
                SettingsSection(
                    title = stringResource(R.string.settings_sidebar),
                    icon = Icons.Rounded.Dashboard,
                    toneIndex = 3,
                ) {
                    GroupedColumn(count = sidebarRows.size) { index, shape ->
                        sidebarRows[index](index, shape)
                    }
                }
            }
        }
        if (optimizationRows.isNotEmpty()) {
            item(key = "optimization") {
                SettingsSection(
                    title = stringResource(R.string.game_optimization_title),
                    icon = Icons.Rounded.Bolt,
                    toneIndex = 0,
                ) {
                    GroupedColumn(count = optimizationRows.size) { index, shape ->
                        optimizationRows[index](index, shape)
                    }
                }
            }
        }
        if (
            notificationRows.isEmpty() &&
                displayRows.isEmpty() &&
                sidebarRows.isEmpty() &&
                optimizationRows.isEmpty()
        ) {
            item(key = "empty_search") {
                Surface(
                    shape = RoundedCornerShape(14.dp),
                    color = colors.surfaceContainerLow,
                    border = BorderStroke(1.dp, colors.outlineVariant),
                    modifier = Modifier.fillMaxWidth(),
                ) {
                    Text(
                        text = stringResource(R.string.settings_search_empty),
                        modifier = Modifier.padding(24.dp),
                        textAlign = TextAlign.Center,
                        color = colors.onSurfaceVariant,
                    )
                }
            }
        }
    }

    when (choice) {
        "calls" ->
            SettingsChoiceDialog(
                stringResource(R.string.in_game_calls_title),
                calls,
                viewModel.callsMode,
                viewModel::updateCallsMode,
            ) {
                choice = null
            }
        "ringer" ->
            SettingsChoiceDialog(
                stringResource(R.string.ringer_mode_title),
                ringers,
                viewModel.ringerMode,
                viewModel::updateRingerMode,
            ) {
                choice = null
            }
        "refresh_rate" ->
            SettingsChoiceDialog(
                stringResource(R.string.refresh_rate_lock_title),
                refreshRates,
                viewModel.refreshRateLock,
                viewModel::updateRefreshRateLock,
            ) {
                choice = null
            }
    }
}

@Composable
internal fun SearchPillField(
    query: String,
    hint: String,
    onQueryChange: (String) -> Unit,
    modifier: Modifier = Modifier,
) {
    val colors = GameSpaceTheme.colors
    Surface(
        modifier = modifier.fillMaxWidth(),
        shape = RoundedCornerShape(12.dp),
        color = colors.surfaceContainerLow,
        border = BorderStroke(1.dp, colors.outlineVariant),
    ) {
        Row(
            modifier = Modifier.fillMaxWidth().padding(horizontal = 14.dp, vertical = 12.dp),
            horizontalArrangement = Arrangement.spacedBy(10.dp),
            verticalAlignment = Alignment.CenterVertically,
        ) {
            Icon(
                imageVector = Icons.Rounded.Search,
                contentDescription = null,
                tint = colors.onSurfaceVariant,
                modifier = Modifier.size(19.dp),
            )
            Box(Modifier.weight(1f)) {
                if (query.isEmpty()) {
                    Text(
                        text = hint,
                        style = MaterialTheme.typography.bodyMedium,
                        color = colors.sectionLabel,
                        maxLines = 1,
                        overflow = TextOverflow.Ellipsis,
                    )
                }
                BasicTextField(
                    value = query,
                    onValueChange = onQueryChange,
                    singleLine = true,
                    textStyle =
                        MaterialTheme.typography.bodyMedium.copy(color = colors.onSurface),
                    cursorBrush = SolidColor(colors.onSurface),
                    modifier = Modifier.fillMaxWidth(),
                )
            }
            if (query.isNotEmpty()) {
                Icon(
                    imageVector = Icons.Rounded.Close,
                    contentDescription = stringResource(R.string.search_clear),
                    tint = colors.onSurfaceVariant,
                    modifier =
                        Modifier.size(20.dp)
                            .clip(CircleShape)
                            .clickable { onQueryChange("") },
                )
            }
        }
    }
}

@Composable
internal fun gameModeLabel(mode: Int): String =
    stringResource(
        when (mode) {
            2 -> R.string.game_mode_performance
            3 -> R.string.game_mode_battery
            else -> R.string.game_mode_balanced
        }
    )

internal fun gameModeIcon(mode: Int): ImageVector =
    when (mode) {
        2 -> Icons.Rounded.Speed
        3 -> Icons.Rounded.BatteryChargingFull
        else -> Icons.Rounded.Bolt
    }

@Composable
private fun LunarisLaunchOverlay(onFinished: () -> Unit) {
    val haptics = rememberGameSpaceHaptics()
    val progress = remember { Animatable(0f) }

    val bgSurface = Color.Black
    val ribbonBase = Color(0xFFE9EDF3)
    val onSurface = Color(0xFFF3F6FB)
    val muted = Color(0xFF939FAD)
    val glint = Color.White

    LaunchedEffect(Unit) {
        haptics.confirm()
        progress.animateTo(
            targetValue = 1f,
            animationSpec = tween(durationMillis = 1500, easing = LinearEasing),
        )
        onFinished()
    }

    val easeOutCubic = remember { CubicBezierEasing(0.33f, 1f, 0.68f, 1f) }
    val easeOutExpo = remember { CubicBezierEasing(0.16f, 1f, 0.3f, 1f) }
    val easeInCubic = remember { CubicBezierEasing(0.32f, 0f, 0.67f, 0f) }

    val p = progress.value
    fun seg(start: Float, end: Float): Float = ((p - start) / (end - start)).coerceIn(0f, 1f)

    // Concept A — Pure Monochrome OLED Pulse with silky specular text transition.
    val exitT = easeInCubic.transform(seg(0.78f, 1.00f))
    val overlayAlpha = 1f - exitT

    val enterLogo = easeOutExpo.transform(seg(0.00f, 0.40f))
    val logoAlpha =
        (easeOutCubic.transform(seg(0.00f, 0.22f)) * (1f - easeInCubic.transform(seg(0.78f, 0.98f))))
            .coerceIn(0f, 1f)
    val logoScale = 0.88f + 0.12f * enterLogo + 0.05f * exitT
    val logoShiftY = 10f * (1f - enterLogo) - 6f * exitT
    val shadowAlpha = easeOutCubic.transform(seg(0.06f, 0.36f))

    val sheenT = seg(0.24f, 0.68f)
    val sheenAlpha =
        if (sheenT in 0.01f..0.99f) {
            kotlin.math.sin(sheenT * Math.PI).toFloat() * 0.95f
        } else {
            0f
        }
    val glowAlpha = (0.14f * easeOutCubic.transform(seg(0.04f, 0.36f)) + 0.045f * sheenAlpha) * (1f - exitT)

    // Polished text transition:
    // - 'Game Space' glides up, tightens tracking smoothly, and catches a soft left-to-right glint.
    // - 'ALAI CLO' follows with gentle overlap (both words TOGETHER as one lockup — zero pop-in).
    // - On exit, both drift softly upward, gently widen tracking, and fade to pure OLED black.
    val titleIn = easeOutExpo.transform(seg(0.16f, 0.48f))
    val titleOut = easeInCubic.transform(seg(0.72f, 0.92f))
    val titleAlpha = (titleIn * (1f - titleOut)).coerceIn(0f, 1f)
    val titleRise = 14f * (1f - titleIn) - 8f * titleOut
    val titleTracking = 0.4f + 2.2f * (1f - titleIn) + 1.4f * titleOut

    val subIn = easeOutExpo.transform(seg(0.22f, 0.54f))
    val subOut = easeInCubic.transform(seg(0.72f, 0.92f))
    val subAlpha = (subIn * (1f - subOut)).coerceIn(0f, 1f)
    val subRise = 10f * (1f - subIn) - 6f * subOut
    val subTracking = 3.6f + 2.4f * (1f - subIn) + 1.4f * subOut

    val textSheenT = seg(0.30f, 0.72f)
    val textSheenPos = -0.35f + 1.70f * textSheenT
    val textSheenStrength =
        if (textSheenT in 0.01f..0.99f) {
            kotlin.math.sin(textSheenT * Math.PI).toFloat()
        } else {
            0f
        }

    fun sheenBrush(baseColor: Color, peakColor: Color, alpha: Float, strength: Float): Brush {
        val base = baseColor.copy(alpha = alpha)
        val peak =
            androidx.compose.ui.graphics.lerp(
                baseColor,
                peakColor,
                (0.78f * strength).coerceIn(0f, 1f),
            ).copy(alpha = alpha)
        val c0 = (textSheenPos - 0.22f).coerceIn(0f, 1f)
        val c1 = textSheenPos.coerceIn(0f, 1f)
        val c2 = (textSheenPos + 0.22f).coerceIn(0f, 1f)
        return Brush.horizontalGradient(
            colorStops =
                if (strength > 0.02f && c2 > c0 + 0.01f) {
                    arrayOf(
                        0.0f to base,
                        c0 to base,
                        c1 to peak,
                        c2 to base,
                        1.0f to base,
                    )
                } else {
                    arrayOf(0.0f to base, 1.0f to base)
                }
        )
    }

    val frontFullPath = remember { Path() }
    val tailFullPath = remember { Path() }

    Box(
        modifier =
            Modifier.fillMaxSize()
                .graphicsLayer { alpha = overlayAlpha }
                .background(bgSurface)
                .clickable(
                    interactionSource = remember { MutableInteractionSource() },
                    indication = null,
                    onClick = onFinished,
                ),
        contentAlignment = Alignment.Center,
    ) {
        // Pure OLED soft silver-white ambient halo behind the crest.
        Canvas(modifier = Modifier.fillMaxSize()) {
            if (glowAlpha <= 0.002f) return@Canvas
            val cx = size.width / 2f
            val cy = size.height * 0.435f
            val r = 175.dp.toPx()
            drawCircle(
                brush =
                    Brush.radialGradient(
                        0.00f to Color(0xFFE0E8F5).copy(alpha = glowAlpha),
                        0.50f to Color(0xFFB3C2DA).copy(alpha = glowAlpha * 0.28f),
                        1.00f to Color.Transparent,
                        center = Offset(cx, cy),
                        radius = r,
                    ),
                radius = r,
                center = Offset(cx, cy),
            )
        }

        Column(
            modifier =
                Modifier.fillMaxWidth()
                    .offset(y = (-18).dp),
            horizontalAlignment = Alignment.CenterHorizontally,
        ) {
            // Isolated offscreen layer: genuine transparent crossing gap & clipped ceramic sheen.
            Box(
                modifier =
                    Modifier.size(164.dp)
                        .graphicsLayer {
                            alpha = logoAlpha
                            scaleX = logoScale
                            scaleY = logoScale
                            translationY = logoShiftY.dp.toPx()
                            compositingStrategy = CompositingStrategy.Offscreen
                        },
                contentAlignment = Alignment.Center,
            ) {
                Canvas(modifier = Modifier.fillMaxSize()) {
                    val h = size.minDimension * 0.72f
                    val cx = size.width / 2f
                    val cy = size.height / 2f
                    fun rRect(nx: Float, ny: Float, r: Float): androidx.compose.ui.geometry.Rect =
                        androidx.compose.ui.geometry.Rect(
                            left = nx - r,
                            top = ny - r,
                            right = nx + r,
                            bottom = ny + r,
                        )

                    frontFullPath.reset()
                    frontFullPath.arcTo(rRect(0.0000f, -0.3247f, 0.1176f), -90.00f, -67.12f, true)
                    frontFullPath.arcTo(rRect(-0.2809f, 0.3293f, 0.1131f), -157.12f, -140.67f, false)
                    frontFullPath.arcTo(rRect(-0.0612f, 0.0013f, 0.3008f), 62.21f, -85.09f, false)
                    frontFullPath.arcTo(rRect(0.0000f, -0.3247f, 0.1176f), -22.88f, -67.12f, false)
                    frontFullPath.close()

                    tailFullPath.reset()
                    tailFullPath.moveTo(0.2642f, -0.0010f)
                    tailFullPath.arcTo(rRect(0.2809f, 0.3293f, 0.1131f), -22.88f, 140.67f, false)
                    tailFullPath.lineTo(0.0440f, 0.3322f)

                    val strokeW = 0.1153f
                    val gapW = 0.0351f

                    withTransform({
                        translate(left = cx, top = cy)
                        scale(scaleX = h, scaleY = h, pivot = Offset.Zero)
                    }) {
                        drawPath(
                            path = tailFullPath,
                            color = ribbonBase,
                            style = Stroke(width = strokeW, cap = StrokeCap.Butt, join = StrokeJoin.Round),
                        )
                        if (shadowAlpha > 0.005f) {
                            val upperShadow =
                                Brush.linearGradient(
                                    0.00f to Color.Black.copy(alpha = 0.56f * shadowAlpha),
                                    0.36f to Color.Black.copy(alpha = 0.25f * shadowAlpha),
                                    0.74f to Color.Black.copy(alpha = 0.05f * shadowAlpha),
                                    1.00f to Color.Transparent,
                                    start = Offset(0.3087f, 0.0467f),
                                    end = Offset(0.4082f, 0.3226f),
                                )
                            val lowerShadow =
                                Brush.linearGradient(
                                    0.00f to Color.Black.copy(alpha = 0.54f * shadowAlpha),
                                    0.36f to Color.Black.copy(alpha = 0.23f * shadowAlpha),
                                    0.74f to Color.Black.copy(alpha = 0.05f * shadowAlpha),
                                    1.00f to Color.Transparent,
                                    start = Offset(0.0961f, 0.3407f),
                                    end = Offset(0.2770f, 0.4221f),
                                )
                            val sStyle = Stroke(width = strokeW, cap = StrokeCap.Butt, join = StrokeJoin.Round)
                            drawPath(tailFullPath, upperShadow, style = sStyle, blendMode = BlendMode.SrcAtop)
                            drawPath(tailFullPath, lowerShadow, style = sStyle, blendMode = BlendMode.SrcAtop)
                        }

                        drawPath(
                            path = frontFullPath,
                            color = Color.Black,
                            style = Stroke(width = strokeW + gapW * 2f, join = StrokeJoin.Round),
                            blendMode = BlendMode.Clear,
                        )

                        drawPath(
                            path = frontFullPath,
                            color = ribbonBase,
                            style = Stroke(width = strokeW, join = StrokeJoin.Round),
                        )
                    }

                    if (sheenAlpha > 0.01f) {
                        val halfW = h * 0.70f
                        val sx = cx + (sheenT - 0.5f) * h * 2.5f
                        val band = halfW * 0.40f
                        drawRect(
                            brush =
                                Brush.linearGradient(
                                    0.00f to Color.Transparent,
                                    0.40f to Color(0xFFF2F6FC).copy(alpha = sheenAlpha * 0.28f),
                                    0.50f to glint.copy(alpha = sheenAlpha * 0.78f),
                                    0.60f to Color(0xFFF2F6FC).copy(alpha = sheenAlpha * 0.28f),
                                    1.00f to Color.Transparent,
                                    start = Offset(sx - band, cy - halfW * 0.55f),
                                    end = Offset(sx + band, cy + halfW * 0.55f),
                                ),
                            blendMode = BlendMode.SrcAtop,
                        )
                    }
                }
            }

            Spacer(modifier = Modifier.height(22.dp))

            Column(
                horizontalAlignment = Alignment.CenterHorizontally,
                verticalArrangement = Arrangement.spacedBy(8.dp),
            ) {
                Text(
                    text = stringResource(R.string.settings_title),
                    modifier =
                        Modifier.graphicsLayer {
                            translationY = titleRise.dp.toPx()
                        },
                    style =
                        MaterialTheme.typography.headlineSmallEmphasized.copy(
                            fontWeight = FontWeight.SemiBold,
                            letterSpacing = titleTracking.sp,
                            brush = sheenBrush(onSurface, glint, titleAlpha, textSheenStrength),
                        ),
                )
                Row(
                    modifier =
                        Modifier.graphicsLayer {
                            translationY = subRise.dp.toPx()
                        },
                    horizontalArrangement = Arrangement.spacedBy(8.dp),
                    verticalAlignment = Alignment.CenterVertically,
                ) {
                    Text(
                        text = "ALAI",
                        style =
                            EyebrowTextStyle.copy(
                                fontWeight = FontWeight.SemiBold,
                                letterSpacing = subTracking.sp,
                                brush = sheenBrush(onSurface, glint, subAlpha * 0.94f, textSheenStrength),
                            ),
                    )
                    Text(
                        text = "CLO",
                        style =
                            EyebrowTextStyle.copy(
                                fontWeight = FontWeight.Light,
                                letterSpacing = subTracking.sp,
                                brush = sheenBrush(muted, onSurface, subAlpha * 0.90f, textSheenStrength),
                            ),
                    )
                }
            }
        }
    }
}
