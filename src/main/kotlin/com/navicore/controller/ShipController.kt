package com.navicore.controller

import com.navicore.dto.ship.CreateShipRequest
import com.navicore.dto.ship.ShipResponse
import com.navicore.service.ShipService
import jakarta.validation.Valid
import org.springframework.http.HttpStatus
import org.springframework.web.bind.annotation.*
import java.util.*

@RestController
@RequestMapping("/api/v1/ships")
class ShipController(
    val shipService: ShipService,
) {

    @GetMapping
    fun getAll(): List<ShipResponse> {
        return shipService.getAll()
    }

    @GetMapping("/{id}")
    fun getById(@PathVariable id: UUID): ShipResponse {
        return shipService.getById(id)
    }

    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    fun create(
        @Valid @RequestBody request: CreateShipRequest
    ) {
        shipService.create(request)
    }

    @DeleteMapping("/{id}")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    fun delete(@PathVariable id: UUID) {
        shipService.delete(id)
    }
}