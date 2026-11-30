package com.navicore.mapper

import com.navicore.dto.operation.OperationEventResponse
import com.navicore.entity.OperationEvent

object OperationEventMapper {
    fun toResponse(operationEvent: OperationEvent) = OperationEventResponse(
        id = operationEvent.id,
        operationId = operationEvent.operation.id,
        previousStatus = operationEvent.previousStatus,
        newStatus = operationEvent.newStatus,
        notes = operationEvent.notes,
        createdAt = operationEvent.createdAt
    )
}