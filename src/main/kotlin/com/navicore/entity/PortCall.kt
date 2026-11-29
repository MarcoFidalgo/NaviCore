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
import java.time.LocalDateTime
import java.util.UUID

enum class PortCallStatus {
    SCHEDULED,
    ARRIVED,
    IN_PROGRESS,
    DEPARTED,
    CANCELLED
}

@Entity
@Table(name = "port_calls")
class PortCall(
    @Id
    var id: UUID = UUID.randomUUID(),

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "ship_id", nullable = false)
    var ship: Ship,

    @Column(name = "port_name", nullable = false)
    var portName: String,

    @Column(nullable = false)
    var eta: LocalDateTime,

    @Column
    var ata: LocalDateTime? = null,

    @Column
    var etd: LocalDateTime? = null,

    @Enumerated(EnumType.STRING)
    @Column(nullable = false)
    var status: PortCallStatus = PortCallStatus.SCHEDULED,

    @Column(name = "created_at", nullable = false)
    var createdAt: LocalDateTime = LocalDateTime.now(),
)