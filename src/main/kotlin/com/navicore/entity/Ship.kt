package com.navicore.entity

import jakarta.persistence.Column
import jakarta.persistence.Entity
import jakarta.persistence.Id
import jakarta.persistence.Table
import java.time.LocalDateTime
import java.util.UUID

@Entity
@Table(name = "ships")
class Ship (
    @Id
    var id: UUID = UUID.randomUUID(),

    @Column(nullable = false, unique = true, length = 7)
    var imo: String,

    @Column(nullable = false, length = 120)
    var name: String,

    @Column(nullable = false, length = 60)
    var flag: String,

    @Column(name = "vessel_type", nullable = false, length = 50)
    var vesselType: String,

    @Column(name = "created_at", nullable = false)
    var createdAt: LocalDateTime = LocalDateTime.now()
)