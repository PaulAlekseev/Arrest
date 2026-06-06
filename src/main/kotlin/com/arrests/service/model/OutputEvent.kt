package com.arrests.service.model

data class OutputEvent(
    val transactionUid: String,
    val payload: Payload
) {
    data class Payload(
        val account: String,
        val arrestIsActive: Boolean
    )
}