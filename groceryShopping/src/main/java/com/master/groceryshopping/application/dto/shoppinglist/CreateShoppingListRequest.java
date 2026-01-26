package com.master.groceryshopping.application.dto.shoppinglist;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;

public record CreateShoppingListRequest(

        @NotBlank
        @Size(min = 1, max = 100)
        String name

) {}
