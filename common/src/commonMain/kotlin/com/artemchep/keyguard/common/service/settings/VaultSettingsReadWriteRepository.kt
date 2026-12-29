package com.artemchep.keyguard.common.service.settings

import com.artemchep.keyguard.common.io.IO
import com.artemchep.keyguard.common.model.NetworkProxyConfig

interface VaultSettingsReadWriteRepository : VaultSettingsReadRepository {
    fun setHibpApiToken(
        token: String?,
    ): IO<Unit>

    fun setNetworkProxy(
        config: NetworkProxyConfig,
    ): IO<Unit>
}
