package com.navicore.dto.ship

import jakarta.validation.constraints.NotBlank
import jakarta.validation.constraints.Size

data class CreateShipRequest(

    @field:NotBlank
    @field:Size(min = 7, max = 7)
    val imo: String,

    @field:NotBlank
    val name: String,

    @field:NotBlank
    val flag: String,

    @field:NotBlank
    val vesselType: String
)