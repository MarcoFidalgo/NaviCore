package com.navicore.service

import com.navicore.dto.operation.CreateOperationRequest
import com.navicore.dto.operation.OperationEventResponse
import com.navicore.dto.operation.OperationResponse
import com.navicore.dto.operation.UpdateOperationStatusRequest
import com.navicore.entity.OperationEvent
import com.navicore.entity.OperationStatus
import com.navicore.mapper.OperationEventMapper
import com.navicore.mapper.OperationMapper
import com.navicore.repository.CargoOperationRepository
import com.navicore.repository.OperationEventRepository
import com.navicore.repository.PortCallRepository
import org.springframework.stereotype.Service
import org.springframework.transaction.annotation.Transactional
import java.util.*

@Service
class CargoOperationService(
    private val operationRepository: CargoOperationRepository,
    private val eventRepository: OperationEventRepository,
    private val portCallRepository: PortCallRepository
) {

    @Transactional(readOnly = true)
    fun getAll(): List<OperationResponse> {

        return operationRepository.findAll().map {
            OperationMapper.toResponse(it)
        }
    }

    @Transactional(readOnly = true)
    fun getById(id: UUID): OperationResponse {

        val operation = operationRepository.findById(id)
            .orElseThrow { NoSuchElementException("Could not find operation with id $id") }
        return OperationMapper.toResponse(operation)
    }

    @Transactional(readOnly = true)
    fun getByPortCallId(portCallId: UUID): List<OperationResponse> {
        if (!portCallRepository.existsById(portCallId)) {
            throw NoSuchElementException("Could not find Port Call with id $portCallId")
        }

        return operationRepository.findAllByPortCall_Id(portCallId).map {
            OperationMapper.toResponse(it)
        }
    }

    @Transactional
    fun create(request: CreateOperationRequest): OperationResponse {

        val portCall = portCallRepository.findById(request.portCallId)
            .orElseThrow { NoSuchElementException("Could not find Port Call with id ${request.portCallId}") }

        val operation = operationRepository.save(
            OperationMapper.toEntity(
                request = request,
                portCall = portCall
            )
        )

        eventRepository.save(
            OperationEvent(
                operation = operation,
                previousStatus = null,
                newStatus = OperationStatus.PENDING,
                notes = "Operation Created"
            )
        )

        return OperationMapper.toResponse(operation)
    }

    @Transactional
    fun updateStatus(
        id: UUID,
        request: UpdateOperationStatusRequest
    ): OperationResponse {

//        Version Without LOCK
//        val operation = operationRepository.findById(id)
//            .orElseThrow { NoSuchElementException("Could not find operation with id $id") }

//        Version With Lock
        val operation = operationRepository.findByIdForUpdate(id)
            ?: throw NoSuchElementException("Could not find operation with id $id")


        val previousStatus = operation.status
        val newStatus = request.status

        val isAllowed = when (previousStatus) {
            OperationStatus.PENDING -> {
                newStatus == OperationStatus.IN_PROGRESS || newStatus == OperationStatus.CANCELLED
            }

            OperationStatus.IN_PROGRESS -> {
                newStatus == OperationStatus.COMPLETED || newStatus == OperationStatus.CANCELLED
            }

            else -> false
        }

        if (!isAllowed) {
            throw IllegalStateException("New status update is not allowed")
        }
        operation.status = newStatus

        eventRepository.save(
            OperationEvent(
                operation = operation,
                previousStatus = previousStatus,
                newStatus = newStatus,
                notes = request.notes
            )
        )

        return OperationMapper.toResponse(operation)
    }

    @Transactional(readOnly = true)
    fun getEvents(operationId: UUID): List<OperationEventResponse> {

        if (!operationRepository.existsById(operationId)) {
            throw NoSuchElementException("Could not find operation with id $operationId")
        }

        return eventRepository.findAllByOperation_IdOrderByCreatedAtAsc(operationId).map {
            OperationEventMapper.toResponse(it)
        }
    }
}