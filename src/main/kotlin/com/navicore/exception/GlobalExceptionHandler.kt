package com.navicore.exception

import com.navicore.dto.error.ErrorResponse
import jakarta.servlet.http.HttpServletRequest
import org.springframework.http.HttpStatus
import org.springframework.http.ResponseEntity
import org.springframework.web.bind.MethodArgumentNotValidException
import org.springframework.web.bind.annotation.ExceptionHandler
import org.springframework.web.bind.annotation.RestControllerAdvice
import java.time.LocalDateTime

@RestControllerAdvice
class GlobalExceptionHandler {

    @ExceptionHandler(ResourceNotFoundException::class)
    fun handleNotFound(
        e: ResourceNotFoundException,
        request: HttpServletRequest
    ): ResponseEntity<ErrorResponse> {

        val status = HttpStatus.NOT_FOUND

        val error = ErrorResponse(
            status = status.value(),
            message = e.message ?: "Resource not found",
            timestamp = LocalDateTime.now(),
            error = "Not Found",
            path = request.requestURI
        )

        return ResponseEntity.status(status).body(error)
    }

    @ExceptionHandler(ResourceConflictException::class)
    fun handleConflict(
        e: ResourceConflictException,
        request: HttpServletRequest
    ): ResponseEntity<ErrorResponse> {

        val status = HttpStatus.CONFLICT

        val error = ErrorResponse(
            status = status.value(),
            message = e.message ?: "Resource conflict",
            timestamp = LocalDateTime.now(),
            error = "Conflict",
            path = request.requestURI
        )

        return ResponseEntity.status(status).body(error)
    }

    @ExceptionHandler(MethodArgumentNotValidException::class)
    fun handleValidation(
        e: MethodArgumentNotValidException,
        request: HttpServletRequest
    ): ResponseEntity<ErrorResponse> {

        val status = HttpStatus.BAD_REQUEST


        val error = ErrorResponse(
            status = status.value(),
            message = e.bindingResult.fieldErrors.joinToString(", ") {
                "${it.field}: ${it.defaultMessage}"
            }, // will output something like >> "imo: must be 7 characters, name: must not be blank"
            timestamp = LocalDateTime.now(),
            error = "Validation Error",
            path = request.requestURI
        )

        return ResponseEntity.badRequest().body(error)
    }

    @ExceptionHandler(Exception::class)
    fun handleGeneric(
        request: HttpServletRequest
    ): ResponseEntity<ErrorResponse> {

        val status = HttpStatus.INTERNAL_SERVER_ERROR

        val error = ErrorResponse(
            status = status.value(),
            message = "An unexpected error occurred",
            timestamp = LocalDateTime.now(),
            error = "Unexpected error",
            path = request.requestURI
        )

        return ResponseEntity.status(status).body(error)
    }
}