package com.navicore.dto.portcall

import jakarta.validation.constraints.NotBlank
import jakarta.validation.constraints.NotNull
import java.time.LocalDateTime
import java.util.*

data class UpdatePortCallRequest(

    @field:NotNull
    var shipId: UUID,

    @field:NotBlank
    var portName: String,

    @field:NotNull
    var eta: LocalDateTime,

    var ata: LocalDateTime? = null,
    val etd: LocalDateTime? = null
)