package com.artemchep.keyguard.common.usecase

import com.artemchep.keyguard.common.io.IO
import com.artemchep.keyguard.common.io.map

fun <T> IO<T>.unit(): IO<Unit> = map { Unit }
