package com.master.groceryshopping.application.dto.item;

import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;

public record CreateItemRequest(

        @NotBlank
        @Size(min = 1, max = 100)
        String name,

        @Min(1)
        int quantity

) {}

