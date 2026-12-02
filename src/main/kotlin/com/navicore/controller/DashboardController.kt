package com.navicore.controller

import com.navicore.dto.dashboard.DashboardSummaryResponse
import com.navicore.service.DashboardService
import org.springframework.web.bind.annotation.GetMapping
import org.springframework.web.bind.annotation.RequestMapping
import org.springframework.web.bind.annotation.RestController

@RestController
@RequestMapping("/api/v1/dashboard/summary")
class DashboardController(
    private val dashboardService: DashboardService
) {

    @GetMapping
    fun getDashboardSummary(): DashboardSummaryResponse {
        return dashboardService.getDashboardSummary()
    }
}