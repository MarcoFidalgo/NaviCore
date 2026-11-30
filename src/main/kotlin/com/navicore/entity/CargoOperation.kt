package com.navicore.entity

import jakarta.persistence.Column
import jakarta.persistence.Entity
import jakarta.persistence.EnumType
import jakarta.persistence.Enumerated
import jakarta.persistence.FetchType
import jakarta.persistence.Id
import jakarta.persistence.JoinColumn
import jakarta.persistence.ManyToOne
import jakarta.persistence.Table
import java.math.BigDecimal
import java.time.LocalDateTime
import java.util.UUID


enum class OperationStatus {
    PENDING,
    IN_PROGRESS,
    COMPLETED,
    CANCELLED
}

enum class OperationType {
    LOADING,
    UNLOADING
}

@Entity
@Table(name = "cargo_operations")
class CargoOperation(

    @Id
    var id: UUID = UUID.randomUUID(),

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "port_call_id", nullable = false)
    var portCall: PortCall,

    @Enumerated(EnumType.STRING)
    @Column(name = "operation_type", nullable = false)
    var operationType: OperationType,

    @Column(nullable = false)
    var description: String,

    @Column(nullable = false, precision = 12, scale = 2)
    var quantity: BigDecimal,

    @Column(nullable = false)
    var unit: String,

    @Enumerated(EnumType.STRING)
    @Column(nullable = false)
    var status: OperationStatus = OperationStatus.PENDING,

    @Column(name = "created_at", nullable = false)
    var createdAt: LocalDateTime = LocalDateTime.now()
)