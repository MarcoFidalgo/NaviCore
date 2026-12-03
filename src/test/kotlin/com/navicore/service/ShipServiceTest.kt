package com.navicore.service

import com.navicore.dto.ship.CreateShipRequest
import com.navicore.entity.Ship
import com.navicore.exception.ResourceConflictException
import com.navicore.mapper.ShipMapper
import com.navicore.repository.PortCallRepository
import com.navicore.repository.ShipRepository
import io.mockk.every
import io.mockk.mockk
import io.mockk.verify
import kotlin.test.Test
import kotlin.test.assertEquals
import kotlin.test.assertFailsWith

class ShipServiceTest {

    private val shipRepository: ShipRepository = mockk<ShipRepository>()
    private val portCallRepository: PortCallRepository = mockk<PortCallRepository>()

    private val shipService = ShipService(shipRepository, portCallRepository)

    @Test
    fun `should throw conflict exception when IMO already exists`() {
        // Arrange
        val request = CreateShipRequest(
            imo = "1234567", name = "CargoFly", flag = "Portugal", vesselType = "Cargo Ship"
        )

        every {
            shipRepository.existsByImo(request.imo)
        } returns true

        // Act & Assert
        assertFailsWith<ResourceConflictException> {
            shipService.create(request)
        }

        // Verify
        verify(exactly = 0) {
            shipRepository.save(any<Ship>())
        }
    }

    @Test
    fun `should create ship when IMO does not exist`() {
        // Arrange

        val request = CreateShipRequest(
            imo = "1234567", name = "CargoFly", flag = "Portugal", vesselType = "Cargo Ship"
        )

        val ship = ShipMapper.toEntity(request)

        every {
            shipRepository.existsByImo(request.imo)
        } returns false

        every {
            shipRepository.save(any<Ship>())
        } returns ship

        // Act
        val result = shipService.create(request)

        // Assert
        assertEquals(request.imo, result.imo)
        assertEquals(request.name, result.name)
        assertEquals(request.flag, result.flag)
        assertEquals(request.vesselType, result.vesselType)

        // Verify
        verify(exactly = 1) {
            shipRepository.save(any<Ship>())
        }
    }
}