package com.navicore.mapper

import com.navicore.dto.ship.CreateShipRequest
import com.navicore.dto.ship.ShipResponse
import com.navicore.entity.Ship

object ShipMapper {

    fun toEntity(request: CreateShipRequest) = Ship(
        imo = request.imo,
        name = request.name,
        flag = request.flag,
        vesselType = request.vesselType
    )

    fun toResponse(ship: Ship) = ShipResponse(
        id = ship.id,
        imo = ship.imo,
        name = ship.name,
        flag = ship.flag,
        vesselType = ship.vesselType,
        createdAt = ship.createdAt
    )
}