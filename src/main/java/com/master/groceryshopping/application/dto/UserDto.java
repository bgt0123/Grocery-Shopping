package com.master.groceryshopping.application.dto;

import java.util.UUID;

/**
 * DTO for User representation.
 */
public record UserDto(
    UUID id,
    String name
) {}
