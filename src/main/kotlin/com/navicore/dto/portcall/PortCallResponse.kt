package com.navicore.dto.portcall

import com.navicore.entity.PortCallStatus
import java.time.LocalDateTime
import java.util.*

data class PortCallResponse(
    val id: UUID,
    val shipId: UUID,
    val shipName: String,
    val portName: String,
    val eta: LocalDateTime,
    val ata: LocalDateTime?,
    val etd: LocalDateTime?,
    val status: PortCallStatus,
    val createdAt: LocalDateTime
)