package com.navicore.service

import com.navicore.dto.portcall.CreatePortCallRequest
import com.navicore.dto.portcall.PortCallResponse
import com.navicore.dto.portcall.UpdatePortCallRequest
import com.navicore.entity.PortCall
import com.navicore.entity.PortCallStatus
import com.navicore.mapper.PortCallMapper
import com.navicore.repository.PortCallRepository
import com.navicore.repository.ShipRepository
import org.springframework.stereotype.Service
import org.springframework.transaction.annotation.Transactional
import java.util.*

@Service
class PotCallService(
    private val portCallRepository: PortCallRepository, private val shipRepository: ShipRepository
) {

    @Transactional(readOnly = true)
    fun getAll(): List<PortCallResponse> {
        return portCallRepository.findAll().map {
            PortCallMapper.toResponse(it)
        }
    }

    @Transactional(readOnly = true)
    fun getById(id: UUID): PortCallResponse {
        val portCall = portCallRepository.findById(id)
            .orElseThrow { NoSuchElementException("Could not find portCall with id: $id") }
        return PortCallMapper.toResponse(portCall)
    }

    @Transactional(readOnly = true)
    fun getByShipId(shipId: UUID): List<PortCallResponse> {
        if (!shipRepository.existsById(shipId)) {
            throw NoSuchElementException("Could not find ship with id: $shipId")
        }
        return portCallRepository.findAllByShip_Id(shipId).map {
            PortCallMapper.toResponse(it)
        }
    }

    @Transactional
    fun create(request: CreatePortCallRequest): PortCallResponse {
        if (request.etd != null && request.etd.isBefore(request.eta)) {
            throw IllegalArgumentException("ETD cannot be before ETA")
        }

        val ship = shipRepository.findById(request.shipId)
            .orElseThrow { NoSuchElementException("Could not find ship with id: ${request.shipId}") }

        return PortCallMapper.toResponse(
            portCallRepository.save(
                PortCall(
                    ship = ship,
                    portName = request.portName,
                    eta = request.eta,
                    etd = request.etd,
                    status = PortCallStatus.SCHEDULED,
                )
            )
        )
    }

    @Transactional
    fun delete(id: UUID) {
        if (!portCallRepository.existsById(id)) {
            throw NoSuchElementException("Could not find portCall with id: $id")
        }

        portCallRepository.deleteById(id)
    }

    @Transactional
    fun update(id: UUID, request: UpdatePortCallRequest): PortCallResponse {

        val portCall = portCallRepository.findById(id)
            .orElseThrow { NoSuchElementException("Could not find portCall with id: $id") }

        if (request.etd != null && request.etd.isBefore(request.eta)) {
            throw IllegalArgumentException("ETD cannot be before ETA")
        }

        val ship = shipRepository.findById(request.shipId)
            .orElseThrow { NoSuchElementException("Could not find ship with id: ${request.shipId}") }

        portCall.ship = ship
        portCall.portName = request.portName
        portCall.eta = request.eta
        portCall.ata = request.ata
        portCall.etd = request.etd

        return PortCallMapper.toResponse(portCall)
    }
}