/*
 * SPDX-FileCopyrightText: 2026 PAD Pipe contributors
 * SPDX-License-Identifier: GPL-3.0-or-later
 */

package net.newpipe.app.screen.pad

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.WindowInsets
import androidx.compose.foundation.layout.asPaddingValues
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.navigationBars
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Button
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import net.newpipe.app.composable.TopAppBar
import net.newpipe.app.navigation.Destination
import net.newpipe.app.navigation.LocalNavigator
import net.newpipe.app.navigation.Navigator
import net.newpipe.app.viewmodel.pad.PadFunViewModel
import newpipe.shared.generated.resources.Res
import newpipe.shared.generated.resources.pad_christmas_greeting
import newpipe.shared.generated.resources.pad_easter_egg_message
import newpipe.shared.generated.resources.pad_easter_egg_title
import newpipe.shared.generated.resources.pad_open_fun_dev_options
import org.jetbrains.compose.resources.stringResource
import org.koin.compose.viewmodel.koinViewModel

/** Hidden screen. Reached by tapping the logo 7 times on the About page. */
@Composable
fun PadEasterEggScreen(
    navigator: Navigator = LocalNavigator.current,
    viewModel: PadFunViewModel = koinViewModel()
) {
    val christmas by viewModel.christmas.collectAsStateWithLifecycle()

    PadEasterEggScreenContent(
        christmas = christmas,
        onOpenFunOptions = { navigator.navigateTo(Destination.PadFunDeveloperOptions) },
        onNavigateUp = { navigator.navigateUp() }
    )
}

@Composable
fun PadEasterEggScreenContent(
    christmas: Boolean = false,
    onOpenFunOptions: () -> Unit = {},
    onNavigateUp: () -> Unit = {}
) {
    val christmasBrush = Brush.verticalGradient(
        listOf(Color(0xFFB71C1C), Color(0xFF1B5E20))
    )

    Scaffold(
        topBar = {
            TopAppBar(
                title = stringResource(Res.string.pad_easter_egg_title),
                onNavigateUp = onNavigateUp
            )
        }
    ) { paddingValues ->
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(top = paddingValues.calculateTopPadding())
                .then(if (christmas) Modifier.background(christmasBrush) else Modifier)
                .padding(WindowInsets.navigationBars.asPaddingValues())
                .padding(24.dp),
            horizontalAlignment = Alignment.CenterHorizontally,
            verticalArrangement = Arrangement.Center
        ) {
            Text(
                text = stringResource(Res.string.pad_easter_egg_message),
                style = MaterialTheme.typography.titleMedium,
                textAlign = TextAlign.Center
            )
            if (christmas) {
                Spacer(modifier = Modifier.height(12.dp))
                Text(
                    text = stringResource(Res.string.pad_christmas_greeting),
                    style = MaterialTheme.typography.titleLarge,
                    textAlign = TextAlign.Center,
                    color = Color.White
                )
            }
            Spacer(modifier = Modifier.height(24.dp))
            Button(onClick = onOpenFunOptions) {
                Text(text = stringResource(Res.string.pad_open_fun_dev_options))
            }
        }
    }
}
