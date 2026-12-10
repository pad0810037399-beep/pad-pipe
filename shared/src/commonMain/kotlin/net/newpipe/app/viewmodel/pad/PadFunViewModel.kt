/*
 * SPDX-FileCopyrightText: 2026 PAD Pipe contributors
 * SPDX-License-Identifier: GPL-3.0-or-later
 */

package net.newpipe.app.viewmodel.pad

import androidx.lifecycle.ViewModel
import com.russhwolf.settings.Settings
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import net.newpipe.app.preferences.PadFunPreferences.DEFAULT_CHRISTMAS
import net.newpipe.app.preferences.PadFunPreferences.DEFAULT_DEEP_PERFORMANCE
import net.newpipe.app.preferences.PadFunPreferences.DEFAULT_FAST_VIDEO
import net.newpipe.app.preferences.PadFunPreferences.KEY_CHRISTMAS
import net.newpipe.app.preferences.PadFunPreferences.KEY_DEEP_PERFORMANCE
import net.newpipe.app.preferences.PadFunPreferences.KEY_FAST_VIDEO
import org.koin.core.annotation.KoinViewModel

@KoinViewModel
class PadFunViewModel(private val settings: Settings) : ViewModel() {

    val deepPerformance: StateFlow<Boolean>
        field = booleanFlow(KEY_DEEP_PERFORMANCE, DEFAULT_DEEP_PERFORMANCE)

    val fastVideo: StateFlow<Boolean>
        field = booleanFlow(KEY_FAST_VIDEO, DEFAULT_FAST_VIDEO)

    val christmas: StateFlow<Boolean>
        field = booleanFlow(KEY_CHRISTMAS, DEFAULT_CHRISTMAS)

    fun setDeepPerformance(value: Boolean) = deepPerformance.persist(KEY_DEEP_PERFORMANCE, value)

    fun setFastVideo(value: Boolean) = fastVideo.persist(KEY_FAST_VIDEO, value)

    fun setChristmas(value: Boolean) = christmas.persist(KEY_CHRISTMAS, value)

    private fun booleanFlow(key: String, defaultValue: Boolean) =
        MutableStateFlow(settings.getBoolean(key, defaultValue))

    private fun MutableStateFlow<Boolean>.persist(key: String, newValue: Boolean) {
        settings.putBoolean(key, newValue)
        value = newValue
    }
}
