package com.artemchep.keyguard.di

import com.artemchep.keyguard.common.service.license.LicenseService
import com.artemchep.keyguard.common.service.license.impl.LicenseServiceImpl
import org.koin.dsl.bind
import org.koin.dsl.module
import org.koin.plugin.module.dsl.single

internal class ApplicationLicensingModule {
    val module = module {
        single<LicenseServiceImpl>() bind LicenseService::class
    }
}
