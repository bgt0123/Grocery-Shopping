package com.master.groceryshopping.domain.exception;


public class InvalidItemQuantityException extends DomainException {

    public InvalidItemQuantityException(int quantity) {
        super("Item quantity must be at least 1, but was " + quantity);
    }
}
