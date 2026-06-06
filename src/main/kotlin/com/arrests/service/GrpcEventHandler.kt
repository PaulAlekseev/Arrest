package com.arrests.service

import com.arrests.converter.toGeneral
import com.arrests.converter.toProto
import com.arrests.grpc.ArrestsDetectionServiceGrpcKt
import com.arrests.grpc.InputEventWrapper
import com.arrests.grpc.OutputEvent
import net.devh.boot.grpc.server.service.GrpcService

@GrpcService
class ArrestsDetectionServiceImpl(
    private val inputEventHandler: InputEventHandler
) : ArrestsDetectionServiceGrpcKt.ArrestsDetectionServiceCoroutineImplBase() {

    override suspend fun handle(request: InputEventWrapper): OutputEvent {
        val generalEvent = request.toGeneral()
        return inputEventHandler.handle(generalEvent).toProto()
    }
}