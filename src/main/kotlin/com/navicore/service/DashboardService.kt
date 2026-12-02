package com.navicore.service

import com.navicore.dto.dashboard.DashboardSummaryResponse
import com.navicore.entity.OperationStatus
import com.navicore.repository.CargoOperationRepository
import com.navicore.repository.PortCallRepository
import com.navicore.repository.ShipRepository
import org.springframework.stereotype.Service

@Service
class DashboardService(
    private val shipRepository: ShipRepository,
    private val portCallRepository: PortCallRepository,
    private val operationRepository: CargoOperationRepository,
) {

    fun getDashboardSummary(): DashboardSummaryResponse {
        return DashboardSummaryResponse(
            totalShips = shipRepository.count(),
            totalPortCalls = portCallRepository.count(),
            totalOperations = operationRepository.count(),
            pendingOperations = operationRepository.countByStatus((OperationStatus.PENDING)),
            inProgressOperations = operationRepository.countByStatus((OperationStatus.IN_PROGRESS)),
            completedOperations = operationRepository.countByStatus((OperationStatus.COMPLETED)),
            cancelledOperations = operationRepository.countByStatus((OperationStatus.CANCELLED))
        )
    }

}