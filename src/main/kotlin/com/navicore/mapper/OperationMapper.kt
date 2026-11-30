package com.navicore.mapper

import com.navicore.dto.operation.CreateOperationRequest
import com.navicore.dto.operation.OperationResponse
import com.navicore.entity.CargoOperation
import com.navicore.entity.PortCall

object OperationMapper {

    fun toEntity(request: CreateOperationRequest, portCall: PortCall) = CargoOperation(
        portCall = portCall,
        operationType = request.operationType,
        description = request.description,
        quantity = request.quantity,
        unit = request.unit
    )

    fun toResponse(operation: CargoOperation) = OperationResponse(
        id = operation.id,
        portCallId = operation.portCall.id,
        operationType = operation.operationType,
        description = operation.description,
        quantity = operation.quantity,
        unit = operation.unit,
        status = operation.status,
        createdAt = operation.createdAt
    )
}