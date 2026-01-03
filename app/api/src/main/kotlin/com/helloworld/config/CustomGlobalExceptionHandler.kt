package com.helloworld.config

import jakarta.servlet.http.HttpServletResponse
import org.springframework.http.HttpStatus
import org.springframework.web.bind.MethodArgumentNotValidException
import org.springframework.web.bind.annotation.ControllerAdvice
import org.springframework.web.bind.annotation.ExceptionHandler

@ControllerAdvice
class CustomGlobalExceptionHandler {
    @ExceptionHandler(
        NoSuchElementException::class,
    )
    fun handleNotFoundRequests(response: HttpServletResponse) {
        response.sendError(HttpStatus.NOT_FOUND.value())
    }

    @ExceptionHandler(
        IllegalArgumentException::class
    )
    fun handleBadRequests(response: HttpServletResponse) {
        response.sendError(HttpStatus.BAD_REQUEST.value())
    }

    @ExceptionHandler(
        MethodArgumentNotValidException::class
    )
    fun handleMethodArgumentNotValid(response: HttpServletResponse) {
        response.sendError(HttpStatus.BAD_REQUEST.value())
    }

    @ExceptionHandler(
        Exception::class
    )
    fun handleInternalServerError(response: HttpServletResponse) {
        response.sendError(HttpStatus.INTERNAL_SERVER_ERROR.value())
    }
}
