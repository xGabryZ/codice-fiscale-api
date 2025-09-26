package com.example.codice_fiscale_api.exception;

public class InvalidCodiceFiscaleException extends RuntimeException {
    public InvalidCodiceFiscaleException(String message) {
        super(message);
    }
}
