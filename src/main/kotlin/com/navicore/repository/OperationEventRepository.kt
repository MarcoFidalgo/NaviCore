package com.navicore.repository

import com.navicore.entity.OperationEvent
import org.springframework.data.jpa.repository.JpaRepository
import java.util.*

interface OperationEventRepository : JpaRepository<OperationEvent, UUID> {
    fun findAllByCargoOperation_IdOrderByCreatedAtAsc(cargoOperationId: UUID): List<OperationEvent>
}