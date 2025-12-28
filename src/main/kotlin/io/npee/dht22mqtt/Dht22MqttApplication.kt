package io.npee.dht22mqtt

import org.springframework.boot.autoconfigure.SpringBootApplication
import org.springframework.boot.runApplication

@SpringBootApplication
class Dht22MqttApplication

fun main(args: Array<String>) {
    runApplication<Dht22MqttApplication>(*args)
}
