package com.navicore.dto.operation

import com.navicore.entity.OperationStatus
import java.time.LocalDateTime
import java.util.UUID

data class OperationEventResponse (
    val id: UUID,
    val operationId: UUID,
    val previousStatus: OperationStatus?,
    val newStatus: OperationStatus,
    val notes: String?,
    val createdAt: LocalDateTime
)