package com.arrests.repository

import com.arrests.entity.ArrestEntity
import org.springframework.data.repository.CrudRepository

interface ArrestRepository : CrudRepository<ArrestEntity, String>