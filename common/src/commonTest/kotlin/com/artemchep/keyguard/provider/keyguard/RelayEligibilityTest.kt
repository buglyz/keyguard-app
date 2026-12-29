package com.artemchep.keyguard.provider.keyguard

import kotlin.test.Test
import kotlin.test.assertNull

class RelayEligibilityTest {
    @Test
    fun `invalid relay URLs do not produce a host`() {
        val invalid = listOf(
            "relay.example.com",
            "ftp://relay.example.com",
            "wss://",
            "wss:///missing-host",
            "wss://:443",
            "wss://relay example.com",
            "wss://relay.example.com:not-a-port",
            "wss://relay.keyguard.dev%20",
            "wss://relay.keyguard.dev%00",
            "wss://relay.keyguard.dev%2f",
            "wss://relay.keyguard.dev%3A443",
            "wss://relay%252Ekeyguard.dev",
        )
        invalid.forEach { relay -> assertNull(relayHostOrNull(relay), relay) }
    }
}
