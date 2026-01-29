package com.master.groceryshopping.application.mapper;

import com.master.groceryshopping.application.dto.ItemDto;
import com.master.groceryshopping.domain.model.Item;
import org.springframework.stereotype.Component;

import java.util.List;

/**
 * Mapper for transforming Item domain model to ItemDto.
 * Responsible for Domain → DTO transformation for API layer.
 */
@Component
public class ItemDtoMapper {

    public ItemDto toDto(Item item) {
        if (item == null) {
            return null;
        }
        return new ItemDto(
                item.getId(),
                item.getName(),
                item.getQuantity(),
                item.getNote()
        );
    }

    public List<ItemDto> toDtoList(List<Item> items) {
        if (items == null) {
            return List.of();
        }
        return items.stream()
                .map(this::toDto)
                .toList();
    }
}