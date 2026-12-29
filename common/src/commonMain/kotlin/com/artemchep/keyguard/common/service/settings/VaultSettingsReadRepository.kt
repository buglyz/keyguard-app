package com.artemchep.keyguard.common.service.settings

import com.artemchep.keyguard.common.model.NetworkProxyConfig
import kotlinx.coroutines.flow.Flow

interface VaultSettingsReadRepository {
    fun getHibpApiToken(): Flow<String?>

    fun getNetworkProxy(): Flow<NetworkProxyConfig>
}
