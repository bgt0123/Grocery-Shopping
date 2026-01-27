package com.master.groceryshopping.application.dto;

import java.util.UUID;

/**
 * DTOs for Item operations.
 */
public record ItemDto(
    UUID id,
    String name,
    int quantity
) {

    public record CreateItemRequest(
        String name,
        int quantity
    ) {}

    public record UpdateItemRequest(
        String name,
        int quantity
    ) {}
}
