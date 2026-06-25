package com.infnet.hospital.service;

/**
 * Thrown when an entity cannot be found by its identifier. Mapped to HTTP 404
 * by {@link com.infnet.hospital.controller.GlobalExceptionHandler}.
 */
public class ResourceNotFoundException extends RuntimeException {

    public ResourceNotFoundException(String message) {
        super(message);
    }
}
