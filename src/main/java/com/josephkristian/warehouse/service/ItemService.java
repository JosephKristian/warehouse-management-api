package com.josephkristian.warehouse.service;

import com.josephkristian.warehouse.exception.InsufficientStockException;
import com.josephkristian.warehouse.exception.ResourceNotFoundException;
import com.josephkristian.warehouse.model.Item;
import com.josephkristian.warehouse.model.Variant;
import com.josephkristian.warehouse.repository.ItemRepository;
import com.josephkristian.warehouse.repository.VariantRepository;
import org.springframework.stereotype.Service;

import java.util.List;


@Service
public class ItemService {

    private final ItemRepository itemRepository;
    private final VariantRepository variantRepository;

    public ItemService(ItemRepository itemRepository, VariantRepository variantRepository) {
        this.itemRepository = itemRepository;
        this.variantRepository = variantRepository;
    }

    public List<Item> getAllItems() {
        return itemRepository.findAll();
    }

    public Item createItem(Item item) {
        if(item.getVariants() != null) {
            item.getVariants().forEach(v -> v.setItem(item));
        }
        return itemRepository.save(item);
    }

    public Item getItemById(Long id) {
        return itemRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Item with id " + id + " not found"));
    }

    public void deleteItem(Long id) {
        Item item = itemRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Item with id " + id + " not found"));
        itemRepository.delete(item);
    }

    public Variant sellVariant(Long variantId, int quantity) {
        Variant variant = variantRepository.findById(variantId)
            .orElseThrow(() -> new ResourceNotFoundException("Variant not found: " + variantId));

        if (variant.getStock() < quantity) {
            throw new InsufficientStockException(
                "Not enough stock for variant: " + variant.getName() + 
                ". Available stock: " + variant.getStock()
            );
        }
        variant.setStock(variant.getStock() - quantity);
        return variantRepository.save(variant);
    }
}