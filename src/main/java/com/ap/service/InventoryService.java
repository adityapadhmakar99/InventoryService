package com.ap.service;

import com.ap.entity.InventoryItem;
import com.ap.repo.InventoryRepo;
import com.ap.repo.ReservationRepo;
import com.ap.repo.UserRepo;

import java.util.UUID;

public class InventoryService {
    private final InventoryRepo inventoryRepo;

    public InventoryService(InventoryRepo inventoryRepo) {
        this.inventoryRepo = inventoryRepo;
    }

    public boolean reserve(UUID productId, int quantity){
        InventoryItem inventoryItem = inventoryRepo.getInventoryItem(productId);
        if (inventoryItem == null) {
            throw new IllegalArgumentException("Product not found");
        }
        return inventoryItem.reserve(quantity);
    }

    public void release(UUID productId, int quantity){
        InventoryItem inventoryItem = inventoryRepo.getInventoryItem(productId);
        if (inventoryItem == null) {
            throw new IllegalArgumentException("Product not found");
        }
        inventoryItem.release(quantity);
    }

    public void confirm(UUID productId, int quantity){
        InventoryItem inventoryItem = inventoryRepo.getInventoryItem(productId);
        if (inventoryItem == null) {
            throw new IllegalArgumentException("Product not found");
        }
        inventoryItem.confirm(quantity);
    }
}
