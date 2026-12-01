package com.navicore.repository

import com.navicore.entity.OperationEvent
import org.springframework.data.jpa.repository.JpaRepository
import java.util.*

interface OperationEventRepository : JpaRepository<OperationEvent, UUID> {
    fun findAllByOperation_IdOrderByCreatedAtAsc(operationId: UUID): List<OperationEvent>
}