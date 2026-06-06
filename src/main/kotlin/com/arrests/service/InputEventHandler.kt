package com.arrests.service

import com.arrests.repository.ArrestRepository
import com.arrests.service.model.InputEventWrapper
import com.arrests.service.model.OutputEvent
import com.fasterxml.jackson.databind.ObjectMapper
import com.fasterxml.jackson.module.kotlin.readValue
import org.apache.kafka.clients.producer.ProducerRecord
import org.springframework.beans.factory.annotation.Value
import org.springframework.data.repository.findByIdOrNull
import org.springframework.kafka.core.KafkaTemplate
import org.springframework.stereotype.Component

@Component
class InputEventHandler(
    private val arrestRepository: ArrestRepository
) {

    fun handle(inputEvent: InputEventWrapper): OutputEvent {
        val arrest = arrestRepository.findByIdOrNull(inputEvent.payload.account)

        return OutputEvent(
            transactionUid = inputEvent.transactionUid,
            payload = OutputEvent.Payload(
                account = inputEvent.payload.account,
                arrestIsActive = arrest?.isActive ?: false
            )
        )
    }
}