package com.master.groceryshopping.application.dto.item;

import java.util.UUID;

public record ItemDto(
        UUID id,
        String name,
        int quantity
) {}

