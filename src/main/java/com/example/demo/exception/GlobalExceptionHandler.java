package com.example.demo.exception;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;

@RestControllerAdvice
public class GlobalExceptionHandler {
    @ExceptionHandler(RuntimeException.class)
    public ResponseEntity<String> handleRuntimeException(RuntimeException ex) {
        String message = ex.getMessage();
        if (message == null) {
            return ResponseEntity.status(HttpStatus.BAD_REQUEST).body("Error");
        }
        String lower = message.toLowerCase();
        if (lower.contains("no encontrado") || lower.contains("no existe")) {
            return ResponseEntity.status(HttpStatus.NOT_FOUND).body(message);
        }
        if (lower.contains("ya esta matriculado")) {
            return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(message);
        }
        return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(message);
    }
}
