package com.master.groceryshopping.application.dto.shoppinglist;

import com.master.groceryshopping.application.dto.item.ItemDto;

import java.util.List;
import java.util.UUID;

public record ShoppingListDto(
        UUID id,
        UUID ownerId,
        String name,
        List<ItemDto> items
) {}
