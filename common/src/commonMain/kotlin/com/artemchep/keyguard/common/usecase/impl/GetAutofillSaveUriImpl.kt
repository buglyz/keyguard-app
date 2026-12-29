package com.artemchep.keyguard.common.usecase.impl

import com.artemchep.keyguard.common.service.settings.SettingsReadRepository
import com.artemchep.keyguard.common.usecase.GetAutofillSaveUri
import kotlinx.coroutines.flow.distinctUntilChanged

class GetAutofillSaveUriImpl(
    settingsReadRepository: SettingsReadRepository,
) : GetAutofillSaveUri {
    private val sharedFlow = settingsReadRepository.getAutofillSaveUri()
        .distinctUntilChanged()

    override fun invoke() = sharedFlow
}
