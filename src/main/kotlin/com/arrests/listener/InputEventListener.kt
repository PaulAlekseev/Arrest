package com.arrests.listener

import com.arrests.service.InputEventHandler
import com.arrests.service.model.InputEventWrapper
import com.fasterxml.jackson.databind.ObjectMapper
import com.fasterxml.jackson.module.kotlin.readValue
import org.apache.kafka.clients.producer.ProducerRecord
import org.springframework.beans.factory.annotation.Value
import org.springframework.kafka.annotation.KafkaListener
import org.springframework.kafka.core.KafkaTemplate
import org.springframework.stereotype.Component

@Component
class InputEventListener(
    private val objectMapper: ObjectMapper,
    private val inputEventHandler: InputEventHandler,
    private val kafkaTemplate: KafkaTemplate<String, String>,
    @Value("\${kafka.output.topic}")
    private val responseTopic: String
) {

    @KafkaListener(
        topics = ["\${kafka.input.topic}"],
        groupId = "\${kafka.input.group-id}",
        containerFactory = "kafkaListenerContainerFactory"
    )
    fun consumeMessage(message: String) {
        val inputEvent = objectMapper.readValue<InputEventWrapper>(message)
        val result = inputEventHandler.handle(inputEvent)
        val eventAsString = objectMapper.writeValueAsString(result)
        val record = ProducerRecord<String, String>(responseTopic, eventAsString)
        kafkaTemplate.send(record)
    }
}