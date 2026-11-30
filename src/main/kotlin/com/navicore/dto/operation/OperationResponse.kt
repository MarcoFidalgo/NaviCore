package com.navicore.dto.operation

import com.navicore.entity.OperationStatus
import com.navicore.entity.OperationType
import java.math.BigDecimal
import java.time.LocalDateTime
import java.util.*

data class OperationResponse(
    val id: UUID,
    val portCallId: UUID,
    val operationType: OperationType,
    val description: String,
    val quantity: BigDecimal,
    val unit: String,
    val status: OperationStatus,
    val createdAt: LocalDateTime,
)