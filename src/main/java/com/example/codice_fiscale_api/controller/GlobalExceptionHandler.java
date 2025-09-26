package com.example.codice_fiscale_api.controller;

import com.example.codice_fiscale_api.exception.InvalidCodiceFiscaleException;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;

import java.time.LocalDateTime;
import java.util.Map;

@RestControllerAdvice
public class GlobalExceptionHandler {

    @ExceptionHandler(InvalidCodiceFiscaleException.class)
    public ResponseEntity<Map<String, Object>> handleInvalidCF(InvalidCodiceFiscaleException ex) {
        return ResponseEntity
                .status(HttpStatus.BAD_REQUEST)
                .body(Map.of(
                        "errore", ex.getMessage()
                ));
    }
}
