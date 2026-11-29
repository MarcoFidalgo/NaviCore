package com.navicore.repository

import com.navicore.entity.PortCall
import org.springframework.data.jpa.repository.JpaRepository
import java.util.*

interface PortCallRepository : JpaRepository<PortCall, UUID> {
    fun findAllByShip_Id(shipId: UUID): List<PortCall>
    fun existsByShip_Id(shipId: UUID): Boolean
}