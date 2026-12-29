package com.artemchep.keyguard.apple.settings

import kotlinx.coroutines.ExperimentalCoroutinesApi
import kotlinx.coroutines.test.runCurrent
import kotlinx.coroutines.test.runTest
import kotlin.test.Test
import kotlin.test.assertEquals

@OptIn(ExperimentalCoroutinesApi::class)
class DebugSettingsControllerTest {
    @Test
    fun emitsLoadedSnapshot() = runTest {
        val controller = DebugSettingsController(
            scope = backgroundScope,
        )
        val snapshots = mutableListOf<DebugSettingsSnapshot>()
        val observation = controller.observe { snapshots += it }
        runCurrent()
        observation.cancel()

        assertEquals(listOf(DebugSettingsSnapshot(loaded = true)), snapshots)
    }
}
