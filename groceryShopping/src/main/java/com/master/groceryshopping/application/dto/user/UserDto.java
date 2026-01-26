package com.master.groceryshopping.application.dto.user;

import java.util.UUID;

public record UserDto(
        UUID id,
        String name
) {}

