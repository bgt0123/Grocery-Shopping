package com.master.groceryshopping.api.controller;

import com.master.groceryshopping.application.dto.ItemDto;
import com.master.groceryshopping.application.dto.ShoppingListDto;
import com.master.groceryshopping.application.usecase.ShoppingListService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.servlet.support.ServletUriComponentsBuilder;
import org.springframework.web.util.UriComponentsBuilder;

import java.net.URI;
import java.util.List;
import java.util.UUID;

/**
 * REST controller for shopping list operations.
 */
@RestController
@RequiredArgsConstructor
public class ShoppingListController {

    private final ShoppingListService shoppingListService;

    @PostMapping("/users/{userId}/shopping-lists")
    public ResponseEntity<ShoppingListDto.ShoppingListResponse> createShoppingList(
            @PathVariable UUID userId,
            @RequestBody ShoppingListDto.CreateShoppingListRequest request) {
        var shoppingList = shoppingListService.createShoppingList(userId, request);
        
        URI location = UriComponentsBuilder
                .fromPath("/shopping-lists/{id}")
                .buildAndExpand(shoppingList.id())
                .toUri();
        
        return ResponseEntity.created(location).body(shoppingList);
    }

    @GetMapping("/users/{userId}/shopping-lists")
    public ResponseEntity<List<ShoppingListDto.ShoppingListResponse>> getShoppingListsForUser(
            @PathVariable UUID userId) {
        var shoppingLists = shoppingListService.getShoppingListsForUser(userId);
        return ResponseEntity.ok(shoppingLists);
    }

    @GetMapping("/shopping-lists/{shoppingListId}")
    public ResponseEntity<ShoppingListDto.ShoppingListResponse> getShoppingListById(
            @PathVariable UUID shoppingListId) {
        var shoppingList = shoppingListService.getShoppingListById(shoppingListId);
        return ResponseEntity.ok(shoppingList);
    }

    @PutMapping("/shopping-lists/{shoppingListId}")
    public ResponseEntity<ShoppingListDto.ShoppingListResponse> updateShoppingList(
            @PathVariable UUID shoppingListId,
            @RequestBody ShoppingListDto.UpdateShoppingListRequest request) {
        var shoppingList = shoppingListService.updateShoppingList(shoppingListId, request);
        return ResponseEntity.ok(shoppingList);
    }

    @DeleteMapping("/shopping-lists/{shoppingListId}")
    public ResponseEntity<Void> deleteShoppingList(@PathVariable UUID shoppingListId) {
        shoppingListService.deleteShoppingList(shoppingListId);
        return ResponseEntity.noContent().build();
    }

    @PostMapping("/shopping-lists/{shoppingListId}/items")
    public ResponseEntity<ItemDto> addItem(
            @PathVariable UUID shoppingListId,
            @RequestBody ItemDto.CreateItemRequest request) {
        ItemDto item = shoppingListService.addItem(shoppingListId, request);
        
        URI location = ServletUriComponentsBuilder
                .fromCurrentRequest()
                .path("/{id}")
                .buildAndExpand(item.id())
                .toUri();
        
        return ResponseEntity.created(location).body(item);
    }

    @GetMapping("/shopping-lists/{shoppingListId}/items")
    public ResponseEntity<List<ItemDto>> getItems(@PathVariable UUID shoppingListId) {
        List<ItemDto> items = shoppingListService.getItems(shoppingListId);
        return ResponseEntity.ok(items);
    }

    @PutMapping("/shopping-lists/{shoppingListId}/items/{itemId}")
    public ResponseEntity<ItemDto> updateItem(
            @PathVariable UUID shoppingListId,
            @PathVariable UUID itemId,
            @RequestBody ItemDto.UpdateItemRequest request) {
        ItemDto item = shoppingListService.updateItem(shoppingListId, itemId, request);
        return ResponseEntity.ok(item);
    }

    @DeleteMapping("/shopping-lists/{shoppingListId}/items/{itemId}")
    public ResponseEntity<Void> deleteItem(
            @PathVariable UUID shoppingListId,
            @PathVariable UUID itemId) {
        shoppingListService.deleteItem(shoppingListId, itemId);
        return ResponseEntity.noContent().build();
    }
}
