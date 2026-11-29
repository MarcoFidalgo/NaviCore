package com.navicore.dto.ship

import java.time.LocalDateTime
import java.util.*

data class ShipResponse(
    val id: UUID,
    val imo: String,
    val name: String,
    val flag: String,
    val vesselType: String,
    val createdAt: LocalDateTime
)