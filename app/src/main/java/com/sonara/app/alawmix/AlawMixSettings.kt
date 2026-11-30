package com.sonara.app.alawmix

import android.content.Context
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.asStateFlow

data class AlawMixConfig(
    val enabled: Boolean = false,
    val mode: AlawMixMode = AlawMixMode.SMART,
    val durationMs: Long = 600L,
    val autoCalculate: Boolean = true,
)

data class AlawMixVisualTransition(
    val fromArtwork: String,
    val fromTitle: String,
    val fromArtist: String,
    val toArtwork: String,
    val toTitle: String,
    val toArtist: String,
    val progress: Float,
)

class AlawMixSettings(context: Context) {
    // Frozen at defaults (the audio settings page was removed): in-memory only.
    private val mutable = MutableStateFlow(AlawMixConfig())
    val state = mutable.asStateFlow()
    private val visualMutable = MutableStateFlow<AlawMixVisualTransition?>(null)
    val visual = visualMutable.asStateFlow()

    fun update(change: (AlawMixConfig) -> AlawMixConfig) {
        val changed = change(mutable.value)
        mutable.value = changed.copy(durationMs = changed.durationMs.coerceIn(120, 12_000))
    }

    fun publishVisual(value: AlawMixVisualTransition?) { visualMutable.value = value }
}
