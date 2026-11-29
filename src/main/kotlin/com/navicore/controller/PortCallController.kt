package com.navicore.controller

import com.navicore.dto.portcall.CreatePortCallRequest
import com.navicore.dto.portcall.PortCallResponse
import com.navicore.dto.portcall.UpdatePortCallRequest
import com.navicore.service.PotCallService
import jakarta.validation.Valid
import org.springframework.http.HttpStatus
import org.springframework.web.bind.annotation.*
import java.util.*

@RestController
@RequestMapping("/api/v1/port-calls")
class PortCallController(
    val portCallService: PotCallService
) {

    @GetMapping
    fun getAll(): List<PortCallResponse> = portCallService.getAll()


    @GetMapping("/{id}")
    fun getById(@PathVariable id: UUID): PortCallResponse = portCallService.getById(id)

    @GetMapping("/ship/{shipId}")
    fun getByShipId(@PathVariable shipId: UUID): List<PortCallResponse> =
        portCallService.getByShipId(shipId)

    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    fun create(@Valid @RequestBody request: CreatePortCallRequest): PortCallResponse =
        portCallService.create(request)

    @DeleteMapping("/{id}")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    fun delete(@PathVariable id: UUID) {
        portCallService.delete(id)
    }

    @PutMapping("/{id}")
    fun update(
        @PathVariable id: UUID,
        @Valid @RequestBody request: UpdatePortCallRequest): PortCallResponse =
        portCallService.update(id, request)
}