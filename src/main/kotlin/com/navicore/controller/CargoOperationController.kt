package com.navicore.controller

import com.navicore.dto.operation.CreateOperationRequest
import com.navicore.dto.operation.OperationEventResponse
import com.navicore.dto.operation.OperationResponse
import com.navicore.dto.operation.UpdateOperationStatusRequest
import com.navicore.service.CargoOperationService
import jakarta.validation.Valid
import org.springframework.http.HttpStatus
import org.springframework.web.bind.annotation.*
import java.util.*

@RestController
@RequestMapping("/api/v1/operations")
class CargoOperationController(
    private val operationService: CargoOperationService
) {

    @GetMapping
    fun getAll(): List<OperationResponse> = operationService.getAll()

    @GetMapping("/{id}")
    fun getById(@PathVariable id: UUID): OperationResponse = operationService.getById(id)

    @GetMapping("/port-call/{portCallId}")
    fun getByPortCallId(@PathVariable portCallId: UUID): List<OperationResponse> =
        operationService.getByPortCallId(portCallId)

    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    fun create(@Valid @RequestBody request: CreateOperationRequest): OperationResponse =
        operationService.create(request)

    @PatchMapping("/{id}/status")
    fun updateStatus(
        @PathVariable id: UUID,
        @Valid @RequestBody request: UpdateOperationStatusRequest
    ) {
        operationService.updateStatus(id, request)
    }

    @GetMapping("/{id}/events")
    fun getEvents(@PathVariable id: UUID): List<OperationEventResponse> =
        operationService.getEvents(id)
}