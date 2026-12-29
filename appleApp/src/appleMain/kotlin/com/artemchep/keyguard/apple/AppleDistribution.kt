package com.artemchep.keyguard.apple

import platform.Foundation.NSBundle

/**
 * Explicit build metadata also exists in the extension's own bundle.
 * Missing metadata defaults to store distribution.
 */
internal fun appleIsFreeDistribution(): Boolean =
    NSBundle.mainBundle.objectForInfoDictionaryKey("KeyguardDistribution") == "direct"
