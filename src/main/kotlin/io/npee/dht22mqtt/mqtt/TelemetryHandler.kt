package io.npee.dht22mqtt.mqtt

import com.fasterxml.jackson.databind.ObjectMapper
import io.npee.dht22mqtt.domain.TelemetryReading
import io.npee.dht22mqtt.infra.TelemetryReadingRepository
import mu.KLogger
import mu.KotlinLogging
import org.springframework.integration.annotation.ServiceActivator
import org.springframework.messaging.Message
import org.springframework.stereotype.Component
import java.time.OffsetDateTime

@Component
class TelemetryHandler(
    private val objectMapper: ObjectMapper,
    private val repository: TelemetryReadingRepository
) {

    private val log: KLogger = KotlinLogging.logger {}

    @ServiceActivator(inputChannel = "mqttInputChannel")
    fun handle(message: Message<*>) {
        val json = message.payload as String
        val dto = objectMapper.readValue(json, TelemetryDto::class.java)

        val entity = TelemetryReading(
            deviceId = dto.deviceId,
            ts = OffsetDateTime.parse(dto.ts),
            tempC = dto.tempC,
            humidity = dto.humidity
        )

        repository.save(entity)
        log.info("Saved telemetry: deviceId={}, ts={}, tempC={}, humidity={}",
            entity.deviceId, entity.ts, entity.tempC, entity.humidity
        )
    }
}