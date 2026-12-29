package com.artemchep.keyguard.common.usecase.impl

import com.artemchep.keyguard.common.io.IO
import com.artemchep.keyguard.common.service.settings.SettingsReadWriteRepository
import com.artemchep.keyguard.common.usecase.PutAutofillSaveUri

class PutAutofillSaveUriImpl(
    private val settingsReadWriteRepository: SettingsReadWriteRepository,
) : PutAutofillSaveUri {
    override fun invoke(saveUri: Boolean): IO<Unit> = settingsReadWriteRepository
        .setAutofillSaveUri(saveUri)
}
