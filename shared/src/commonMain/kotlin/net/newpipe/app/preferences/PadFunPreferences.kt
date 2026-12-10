/*
 * SPDX-FileCopyrightText: 2026 PAD Pipe contributors
 * SPDX-License-Identifier: GPL-3.0-or-later
 */

package net.newpipe.app.preferences

/**
 * Preference keys and defaults for the PAD Pipe fun / fake developer options.
 * None of these keys affect real playback, downloads or networking.
 */
object PadFunPreferences {
    const val KEY_DEEP_PERFORMANCE = "pad_fun_deep_performance_key"
    const val KEY_FAST_VIDEO = "pad_fun_fast_video_key"
    const val KEY_CHRISTMAS = "pad_fun_christmas_key"

    const val DEFAULT_DEEP_PERFORMANCE = false
    const val DEFAULT_FAST_VIDEO = false
    const val DEFAULT_CHRISTMAS = false
}
