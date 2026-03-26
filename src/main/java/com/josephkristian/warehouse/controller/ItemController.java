package com.josephkristian.warehouse.controller;

import com.josephkristian.warehouse.dto.ApiResponse;
import com.josephkristian.warehouse.model.Item;
import com.josephkristian.warehouse.model.Variant;
import com.josephkristian.warehouse.service.ItemService;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.time.Instant;
import java.util.List;

@RestController
@RequestMapping("/api/items")
public class ItemController {

    private final ItemService itemService;

    public ItemController(ItemService itemService) {
        this.itemService = itemService;
    }

    @GetMapping
    public ResponseEntity<ApiResponse<List<Item>>> getItems() {
        List<Item> items = itemService.getAllItems();
        return ResponseEntity.ok(
                new ApiResponse<>(200, "Items retrieved successfully", items, Instant.now())
        );
    }

    @PostMapping
    public ResponseEntity<ApiResponse<Item>> addItem(@RequestBody Item item) {
        Item saved = itemService.createItem(item);
        return ResponseEntity.status(HttpStatus.CREATED)
                .body(new ApiResponse<>(201, "Item created successfully", saved, Instant.now()));
    }

    @GetMapping("/{id}")
    public ResponseEntity<ApiResponse<Item>> getItem(@PathVariable Long id) {
        Item item = itemService.getItemById(id);
        return ResponseEntity.ok(
                new ApiResponse<>(200, "Item retrieved successfully", item, Instant.now())
        );
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<ApiResponse<String>> deleteItem(@PathVariable Long id) {
        itemService.deleteItem(id);
        return ResponseEntity.ok(
                new ApiResponse<>(200, "Item deleted successfully", "Deleted item " + id, Instant.now())
        );
    }

    @PostMapping("/sell/{variantId}")
    public ResponseEntity<ApiResponse<Variant>> sellVariant(@PathVariable Long variantId, @RequestParam int quantity) {
        Variant updated = itemService.sellVariant(variantId, quantity);
        return ResponseEntity.ok(
                new ApiResponse<>(200, "Variant sold successfully", updated, Instant.now())
        );
    }
}