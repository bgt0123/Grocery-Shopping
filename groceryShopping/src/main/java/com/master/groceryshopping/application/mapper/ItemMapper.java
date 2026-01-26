package com.master.groceryshopping.application.mapper;

import com.master.groceryshopping.application.dto.item.ItemDto;
import com.master.groceryshopping.domain.model.Item;

public class ItemMapper {

    private ItemMapper() {}

    public static ItemDto toDto(Item item) {
        return new ItemDto(
                item.getId(),
                item.getName(),
                item.getQuantity()
        );
    }

    public static Item toDomain(ItemDto dto) {
        return new Item(
                dto.id(),
                dto.name(),
                dto.quantity()
        );
    }
}
