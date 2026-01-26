package com.master.groceryshopping.application.dto.error;

import java.time.OffsetDateTime;

public record ErrorResponse(
        int status,
        String error,
        String message,
        OffsetDateTime timestamp,
        String path
) {}
