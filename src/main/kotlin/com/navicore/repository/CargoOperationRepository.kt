package com.navicore.repository

import com.navicore.entity.CargoOperation
import com.navicore.entity.OperationStatus
import jakarta.persistence.LockModeType
import org.springframework.data.jpa.repository.JpaRepository
import org.springframework.data.jpa.repository.Lock
import org.springframework.data.jpa.repository.Query
import org.springframework.data.repository.query.Param
import java.util.*

interface CargoOperationRepository : JpaRepository<CargoOperation, UUID> {
    fun findAllByPortCall_Id(portCallId: UUID): List<CargoOperation>


    @Lock(LockModeType.PESSIMISTIC_WRITE)
    @Query("SELECT o FROM CargoOperation o WHERE o.id = :id")
    fun findByIdForUpdate(
        @Param("id") id: UUID
    ): CargoOperation?

    fun countByStatus(status: OperationStatus): Long
}