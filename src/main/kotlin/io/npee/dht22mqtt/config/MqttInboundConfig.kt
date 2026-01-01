package io.npee.dht22mqtt.config

import org.eclipse.paho.client.mqttv3.MqttConnectOptions
import org.springframework.beans.factory.annotation.Value
import org.springframework.context.annotation.Bean
import org.springframework.context.annotation.Configuration
import org.springframework.integration.channel.DirectChannel
import org.springframework.integration.core.MessageProducer
import org.springframework.integration.mqtt.core.DefaultMqttPahoClientFactory
import org.springframework.integration.mqtt.inbound.MqttPahoMessageDrivenChannelAdapter
import org.springframework.messaging.MessageChannel

@Configuration
class MqttInboundConfig(
    @param:Value("\${mqtt.broker}") private val broker: String,
    @param:Value("\${mqtt.clientId}") private val clientId: String,
    @param:Value("\${mqtt.topic}") private val topic: String,
) {

    @Bean
    fun mqttInputChannel(): MessageChannel = DirectChannel()

    @Bean
    fun mqttClientFactory(): DefaultMqttPahoClientFactory {
        val options = MqttConnectOptions().apply {
            isAutomaticReconnect = true
            isCleanSession = true
            connectionTimeout = 10
            keepAliveInterval = 30
        }

        return DefaultMqttPahoClientFactory().apply {
            connectionOptions = options
        }
    }

    @Bean
    fun mqttInbound(): MessageProducer {
        val adapter =
            MqttPahoMessageDrivenChannelAdapter(
                broker,
                clientId,
                mqttClientFactory(),
                topic
            )
        adapter.setQos(1)
        adapter.outputChannel = mqttInputChannel()
        return adapter
    }
}