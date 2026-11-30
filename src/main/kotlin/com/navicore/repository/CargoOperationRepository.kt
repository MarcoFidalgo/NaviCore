package com.navicore.repository

import com.navicore.entity.CargoOperation
import org.springframework.data.jpa.repository.JpaRepository
import java.util.*

interface CargoOperationRepository : JpaRepository<CargoOperation, UUID> {
    fun findAllByPortCall_Id(portCallId: UUID): List<CargoOperation>
}