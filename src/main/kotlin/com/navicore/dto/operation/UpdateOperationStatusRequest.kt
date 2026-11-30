package com.navicore.dto.operation

import com.navicore.entity.OperationStatus
import org.jetbrains.annotations.NotNull

data class UpdateOperationStatusRequest (

    @field:NotNull
    val status: OperationStatus,

    val notes: String? = null
)