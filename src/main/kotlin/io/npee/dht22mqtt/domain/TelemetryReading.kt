package io.npee.dht22mqtt.domain

import jakarta.persistence.Column
import jakarta.persistence.Entity
import jakarta.persistence.GeneratedValue
import jakarta.persistence.GenerationType
import jakarta.persistence.Id
import jakarta.persistence.Table
import java.math.BigDecimal
import java.time.OffsetDateTime

@Entity
@Table(name = "telemetry_reading")
class TelemetryReading(
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    var id: Long? = null,

    @Column(name = "device_id", nullable = false)
    var deviceId: String,

    @Column(name = "ts", nullable = false)
    var ts: OffsetDateTime,

    @Column(name = "temp_c")
    var tempC: BigDecimal? = null,

    @Column(name = "humidity")
    var humidity: BigDecimal? = null,
)