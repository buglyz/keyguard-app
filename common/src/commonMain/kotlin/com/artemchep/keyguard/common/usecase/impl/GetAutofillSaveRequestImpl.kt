package com.artemchep.keyguard.common.usecase.impl

import com.artemchep.keyguard.common.service.settings.SettingsReadRepository
import com.artemchep.keyguard.common.usecase.GetAutofillSaveRequest
import kotlinx.coroutines.flow.distinctUntilChanged

class GetAutofillSaveRequestImpl(
    settingsReadRepository: SettingsReadRepository,
) : GetAutofillSaveRequest {
    private val sharedFlow = settingsReadRepository.getAutofillSaveRequest()
        .distinctUntilChanged()

    override fun invoke() = sharedFlow
}
