package com.gtcCorporation.JaiderDev.pruebaTecnica_Backend.exception;

public class ResourceNotFoundException extends RuntimeException {
    public ResourceNotFoundException(String message) {
        super(message);
    }
}