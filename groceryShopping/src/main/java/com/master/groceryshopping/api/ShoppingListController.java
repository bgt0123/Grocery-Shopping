package com.master.groceryshopping.api;

import com.master.groceryshopping.application.dto.shoppinglist.CreateShoppingListRequest;
import com.master.groceryshopping.application.dto.shoppinglist.ShoppingListDto;
import com.master.groceryshopping.application.mapper.ShoppingListMapper;
import com.master.groceryshopping.application.service.ShoppingListApplicationService;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.UUID;

@RestController
@RequestMapping("/users/{userId}/shopping-lists")
public class ShoppingListController {

    private final ShoppingListApplicationService service;

    public ShoppingListController(ShoppingListApplicationService service) {
        this.service = service;
    }

    @PostMapping
    public ResponseEntity<ShoppingListDto> create(
            @PathVariable UUID userId,
            @RequestBody CreateShoppingListRequest request
    ) {
        var list = service.create(userId, request.name());

        return ResponseEntity.status(HttpStatus.CREATED)
                .body(ShoppingListMapper.toDto(list));
    }

    @GetMapping
    public List<ShoppingListDto> getAll(@PathVariable UUID userId) {
        return service.getAllForUser(userId)
                .stream()
                .map(ShoppingListMapper::toDto)
                .toList();
    }
}
