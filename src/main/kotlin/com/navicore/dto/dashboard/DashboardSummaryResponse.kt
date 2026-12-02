package com.navicore.dto.dashboard

data class DashboardSummaryResponse(
    val totalShips: Long,
    val totalPortCalls: Long,
    val totalOperations: Long,
    val pendingOperations: Long,
    val inProgressOperations: Long,
    val completedOperations: Long,
    val cancelledOperations: Long
)