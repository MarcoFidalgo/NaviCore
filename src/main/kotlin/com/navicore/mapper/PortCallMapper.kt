package com.navicore.mapper

import com.navicore.dto.portcall.PortCallResponse
import com.navicore.entity.PortCall

object PortCallMapper {

    fun toResponse(portCall: PortCall) = PortCallResponse(
        id = portCall.id,
        shipId = portCall.ship.id,
        shipName = portCall.ship.name,
        portName = portCall.portName,
        eta = portCall.eta,
        ata = portCall.ata,
        etd = portCall.etd,
        status = portCall.status,
        createdAt = portCall.createdAt,
    )
}