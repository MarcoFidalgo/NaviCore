package com.navicore.repository

import com.navicore.entity.Ship
import org.springframework.data.jpa.repository.JpaRepository
import java.util.*

interface ShipRepository : JpaRepository<Ship, UUID> {

    fun findByImo(imo: String): Ship?
    fun existsByImo(imo: String): Boolean
}