package com.master.groceryshopping.domain.exception;

import java.util.UUID;

/**
 * Exception thrown when a user is not found.
 */
public class UserNotFoundException extends DomainException {
    
    public UserNotFoundException(UUID userId) {
        super("User with ID " + userId + " not found");
    }
}
