package com.arrests.entity

import org.springframework.data.annotation.Id
import org.springframework.data.relational.core.mapping.Table

@Table(schema = "arrest", value = "arrest")
data class ArrestEntity(
    @Id
    val account: String,
    val isActive: Boolean
)
