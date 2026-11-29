package com.navicore.service

import com.navicore.dto.ship.CreateShipRequest
import com.navicore.dto.ship.ShipResponse
import com.navicore.mapper.ShipMapper
import com.navicore.repository.PortCallRepository
import com.navicore.repository.ShipRepository
import org.springframework.stereotype.Service
import org.springframework.transaction.annotation.Transactional
import java.util.*

@Service
class ShipService(
    private val shipRepository: ShipRepository,
    private val portCallRepository: PortCallRepository
) {
    fun getAll(): List<ShipResponse> {
        return shipRepository.findAll().map {
            ShipMapper.toResponse(it)
        }
    }

    fun getById(id: UUID): ShipResponse {
        val ship = shipRepository.findById(id)
            .orElseThrow {
                NoSuchElementException("Ship not found: $id")
            }
        return ShipMapper.toResponse(ship)
    }

    @Transactional
    fun create(request: CreateShipRequest): ShipResponse {
        if (shipRepository.existsByImo(request.imo)) {
            throw NoSuchElementException("Imo already exists")
        }

        val ship = ShipMapper.toEntity(request)
        return ShipMapper.toResponse(shipRepository.save(ship))
    }

    @Transactional
    fun delete(id: UUID) {
        if (!shipRepository.existsById(id)) {
            throw NoSuchElementException("Ship with id $id does not exist")
        } else if (portCallRepository.existsByShip_Id((id))) {
            throw IllegalStateException("Cannot delete ship with existing por calls")
        }


        shipRepository.deleteById(id)
    }
}