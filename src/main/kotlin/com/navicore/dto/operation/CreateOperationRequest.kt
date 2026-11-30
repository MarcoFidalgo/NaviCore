package com.navicore.dto.operation

import com.navicore.entity.OperationType
import jakarta.validation.constraints.DecimalMin
import jakarta.validation.constraints.NotBlank
import org.jetbrains.annotations.NotNull
import java.math.BigDecimal
import java.util.UUID

data class CreateOperationRequest (
    @field:NotNull
    var portCallId: UUID,

    @field:NotNull
    val operationType: OperationType,

    @field:NotBlank
    val description: String,

    @field:NotNull
    @field:DecimalMin("0.01")
    val quantity: BigDecimal,

    @field:NotBlank
    val unit: String
)