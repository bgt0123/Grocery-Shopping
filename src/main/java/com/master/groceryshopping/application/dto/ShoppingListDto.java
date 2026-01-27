package com.master.groceryshopping.application.dto;

import java.util.List;
import java.util.UUID;

public class ShoppingListDto {

    public record CreateShoppingListRequest(
        String name
    ) {}

    public record UpdateShoppingListRequest(
        String name
    ) {}

    public record ShoppingListResponse(
        UUID id,
        UUID ownerId,
        String name,
        List<ItemDto> items
    ) {}
}
