package com.arrests.converter

import com.arrests.grpc.InputEventWrapper
import com.arrests.grpc.OutputEvent.Payload
import com.arrests.service.model.OutputEvent

fun InputEventWrapper.toGeneral() = com.arrests.service.model.InputEventWrapper(
    transactionUid = this.transactionUid,
    payload = com.arrests.service.model.InputEventWrapper.Payload(
        account = this.payload.account
    )
)

fun OutputEvent.toProto() = com.arrests.grpc.OutputEvent.newBuilder()
    .setTransactionUid(this.transactionUid)
    .setPayload(
        Payload.newBuilder()
            .setAccount(this.payload.account)
            .setArrestIsActive(this.payload.arrestIsActive)
    )
    .build()
