package com.master.groceryshopping.domain.exception;

import java.util.UUID;

/**
 * Exception thrown when an item is not found.
 */
public class ItemNotFoundException extends DomainException {
    
    public ItemNotFoundException(UUID itemId) {
        super("Item with ID " + itemId + " not found");
    }
}
