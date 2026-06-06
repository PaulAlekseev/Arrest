package com.arrests.controller

import com.arrests.service.InputEventHandler
import com.arrests.service.model.InputEventWrapper
import org.springframework.web.bind.annotation.PostMapping
import org.springframework.web.bind.annotation.RequestBody
import org.springframework.web.bind.annotation.RequestMapping
import org.springframework.web.bind.annotation.RestController

@RestController
@RequestMapping("/api/v1")
class ArrestController(
    private val inputEventHandler: InputEventHandler,
) {

    @PostMapping("/arrest-check")
    fun checkArrest(@RequestBody body: InputEventWrapper) = inputEventHandler.handle(body)
}