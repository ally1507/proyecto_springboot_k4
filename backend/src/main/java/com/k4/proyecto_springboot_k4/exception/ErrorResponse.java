package com.k4.proyecto_springboot_k4.exception;

import java.time.LocalDateTime;

public record ErrorResponse(
        LocalDateTime timestamp, int status, String message, String errorCode) {
}