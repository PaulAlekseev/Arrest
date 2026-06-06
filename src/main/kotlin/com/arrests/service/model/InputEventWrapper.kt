package com.arrests.service.model

data class InputEventWrapper(
    val transactionUid: String,
    val payload: Payload
) {
    data class Payload(
        val account: String
    )
}
