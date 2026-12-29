package com.artemchep.keyguard.apple.settings

import com.artemchep.keyguard.apple.core.KeyguardCancellable
import kotlinx.coroutines.CoroutineScope
import kotlinx.coroutines.launch

/** Exposes Development settings state for the native Apple screens. */
internal class DebugSettingsController(
    private val scope: CoroutineScope,
) {
    fun observe(
        onChange: (DebugSettingsSnapshot) -> Unit,
    ): KeyguardCancellable {
        val job = scope.launch {
            onChange(DebugSettingsSnapshot(loaded = true))
        }
        return KeyguardCancellable(job)
    }
}
