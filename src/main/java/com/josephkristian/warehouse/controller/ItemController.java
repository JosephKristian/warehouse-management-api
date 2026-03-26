package com.josephkristian.warehouse.controller;

import com.josephkristian.warehouse.model.Item;
import com.josephkristian.warehouse.model.Variant;
import com.josephkristian.warehouse.service.ItemService;
import org.springframework.web.bind.annotation.*;
import org.springframework.http.HttpStatus;

import java.util.List;

@RestController
@RequestMapping("/api/items")
public class ItemController {

    private final ItemService itemService;

    public ItemController(ItemService itemService) {
        this.itemService = itemService;
    }

    @GetMapping
    public List<Item> getItems() {
        return itemService.getAllItems();
    }

    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public Item addItem(@RequestBody Item item) {
        return itemService.createItem(item);
    }

    @GetMapping("/{id}")
    public Item getItem(@PathVariable Long id) {
        return itemService.getItemById(id);
    }

    @DeleteMapping("/{id}")
    public String deleteItem(@PathVariable Long id) {
        itemService.deleteItem(id);
        return "Deleted item " + id;
    }

    @PostMapping("/sell/{variantId}")
    public Variant sellVariant(@PathVariable Long variantId, @RequestParam int quantity) {
        return itemService.sellVariant(variantId, quantity);
    }
}