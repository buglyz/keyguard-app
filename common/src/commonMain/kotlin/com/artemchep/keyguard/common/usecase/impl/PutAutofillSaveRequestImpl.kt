package com.artemchep.keyguard.common.usecase.impl

import com.artemchep.keyguard.common.io.IO
import com.artemchep.keyguard.common.service.settings.SettingsReadWriteRepository
import com.artemchep.keyguard.common.usecase.PutAutofillSaveRequest

class PutAutofillSaveRequestImpl(
    private val settingsReadWriteRepository: SettingsReadWriteRepository,
) : PutAutofillSaveRequest {
    override fun invoke(saveRequest: Boolean): IO<Unit> = settingsReadWriteRepository
        .setAutofillSaveRequest(saveRequest)
}
