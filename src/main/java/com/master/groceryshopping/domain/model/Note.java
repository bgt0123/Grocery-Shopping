package com.master.groceryshopping.domain.model;

import com.master.groceryshopping.domain.exception.DomainException;

/**
 * Note value object representing a text note attached to a shopping list.
 * This is immutable and has no identity of its own.
 */
public record Note(String text) {
    
    public Note {
        if (text == null || text.trim().isEmpty()) {
            throw new DomainException("Note text cannot be empty");
        }
        if (text.length() > 500) {
            throw new DomainException("Note text cannot exceed 500 characters");
        }
        text = text.trim();
    }

    public static Note empty() {
        return new Note(" ");
    }
}
