package io.npee.dht22mqtt.mqtt

import java.math.BigDecimal

data class TelemetryDto(
    val deviceId: String,
    val ts: String,
    val tempC: BigDecimal?,
    val humidity: BigDecimal?
)