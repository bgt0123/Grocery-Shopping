package com.master.groceryshopping.domain.exception;

/**
 * Base exception for all domain-related errors.
 */
public class DomainException extends RuntimeException {
    public DomainException(String message) {
        super(message);
    }
}
