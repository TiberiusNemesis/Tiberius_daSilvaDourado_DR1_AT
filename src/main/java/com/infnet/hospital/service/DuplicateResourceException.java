package com.infnet.hospital.service;

/**
 * Thrown when an entity violates a uniqueness rule (e.g. duplicate CPF or CRM).
 * Mapped to HTTP 409 by {@link com.infnet.hospital.controller.GlobalExceptionHandler}.
 */
public class DuplicateResourceException extends RuntimeException {

    public DuplicateResourceException(String message) {
        super(message);
    }
}
