package io.npee.dht22mqtt.infra

import io.npee.dht22mqtt.domain.TelemetryReading
import org.springframework.data.jpa.repository.JpaRepository

interface TelemetryReadingRepository : JpaRepository<TelemetryReading, Long> {
}