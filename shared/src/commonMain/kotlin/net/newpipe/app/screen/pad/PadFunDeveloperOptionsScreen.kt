/*
 * SPDX-FileCopyrightText: 2026 PAD Pipe contributors
 * SPDX-License-Identifier: GPL-3.0-or-later
 */

package net.newpipe.app.screen.pad

import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.WindowInsets
import androidx.compose.foundation.layout.asPaddingValues
import androidx.compose.foundation.layout.fillMaxHeight
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.navigationBars
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Scaffold
import androidx.compose.material3.SnackbarHost
import androidx.compose.material3.SnackbarHostState
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.remember
import androidx.compose.runtime.rememberCoroutineScope
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import kotlinx.coroutines.launch
import net.newpipe.app.composable.SwitchPreference
import net.newpipe.app.composable.TopAppBar
import net.newpipe.app.navigation.LocalNavigator
import net.newpipe.app.navigation.Navigator
import net.newpipe.app.preferences.PadFunPreferences.DEFAULT_CHRISTMAS
import net.newpipe.app.preferences.PadFunPreferences.DEFAULT_DEEP_PERFORMANCE
import net.newpipe.app.preferences.PadFunPreferences.DEFAULT_FAST_VIDEO
import net.newpipe.app.viewmodel.pad.PadFunViewModel
import newpipe.shared.generated.resources.Res
import newpipe.shared.generated.resources.pad_christmas_summary
import newpipe.shared.generated.resources.pad_christmas_title
import newpipe.shared.generated.resources.pad_deep_performance_summary
import newpipe.shared.generated.resources.pad_deep_performance_title
import newpipe.shared.generated.resources.pad_fast_video_summary
import newpipe.shared.generated.resources.pad_fast_video_title
import newpipe.shared.generated.resources.pad_fun_dev_options_title
import newpipe.shared.generated.resources.pad_fun_snackbar
import newpipe.shared.generated.resources.pad_fun_warning
import org.jetbrains.compose.resources.stringResource
import org.koin.compose.viewmodel.koinViewModel

@Composable
fun PadFunDeveloperOptionsScreen(
    navigator: Navigator = LocalNavigator.current,
    viewModel: PadFunViewModel = koinViewModel()
) {
    val deepPerformance by viewModel.deepPerformance.collectAsStateWithLifecycle()
    val fastVideo by viewModel.fastVideo.collectAsStateWithLifecycle()
    val christmas by viewModel.christmas.collectAsStateWithLifecycle()

    PadFunDeveloperOptionsContent(
        deepPerformance = deepPerformance,
        fastVideo = fastVideo,
        christmas = christmas,
        onDeepPerformanceChange = viewModel::setDeepPerformance,
        onFastVideoChange = viewModel::setFastVideo,
        onChristmasChange = viewModel::setChristmas,
        onNavigateUp = { navigator.navigateUp() }
    )
}

@Composable
fun PadFunDeveloperOptionsContent(
    deepPerformance: Boolean = DEFAULT_DEEP_PERFORMANCE,
    fastVideo: Boolean = DEFAULT_FAST_VIDEO,
    christmas: Boolean = DEFAULT_CHRISTMAS,
    onDeepPerformanceChange: (Boolean) -> Unit = {},
    onFastVideoChange: (Boolean) -> Unit = {},
    onChristmasChange: (Boolean) -> Unit = {},
    onNavigateUp: () -> Unit = {}
) {
    val scope = rememberCoroutineScope()
    val snackbarHostState = remember { SnackbarHostState() }
    val funSnackbar = stringResource(Res.string.pad_fun_snackbar)

    // Every toggle shows the same joke message when turned on. Nothing else happens.
    fun onFunToggle(enabled: Boolean, change: (Boolean) -> Unit) {
        change(enabled)
        if (enabled) {
            scope.launch { snackbarHostState.showSnackbar(funSnackbar) }
        }
    }

    Scaffold(
        topBar = {
            TopAppBar(
                title = stringResource(Res.string.pad_fun_dev_options_title),
                onNavigateUp = onNavigateUp
            )
        },
        snackbarHost = { SnackbarHost(snackbarHostState) }
    ) { paddingValues ->
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(top = paddingValues.calculateTopPadding())
                .verticalScroll(rememberScrollState())
                .padding(WindowInsets.navigationBars.asPaddingValues())
                .fillMaxHeight()
        ) {
            Text(
                text = stringResource(Res.string.pad_fun_warning),
                style = MaterialTheme.typography.bodyMedium,
                modifier = Modifier.padding(horizontal = 16.dp, vertical = 12.dp)
            )
            SwitchPreference(
                title = stringResource(Res.string.pad_deep_performance_title),
                summary = stringResource(Res.string.pad_deep_performance_summary),
                checked = deepPerformance,
                onCheckedChange = { onFunToggle(it, onDeepPerformanceChange) }
            )
            SwitchPreference(
                title = stringResource(Res.string.pad_fast_video_title),
                summary = stringResource(Res.string.pad_fast_video_summary),
                checked = fastVideo,
                onCheckedChange = { onFunToggle(it, onFastVideoChange) }
            )
            SwitchPreference(
                title = stringResource(Res.string.pad_christmas_title),
                summary = stringResource(Res.string.pad_christmas_summary),
                checked = christmas,
                onCheckedChange = { onFunToggle(it, onChristmasChange) }
            )
        }
    }
}
