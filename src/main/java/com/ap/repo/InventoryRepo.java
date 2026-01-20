package com.ap.repo;

import com.ap.entity.InventoryItem;

import java.util.HashMap;
import java.util.Map;
import java.util.UUID;
import java.util.concurrent.ConcurrentHashMap;

public class InventoryRepo {
    private final Map<UUID, InventoryItem> inventoryItemMap;

    public InventoryRepo() {
        this.inventoryItemMap = new ConcurrentHashMap<>();
    }

    public InventoryItem getInventoryItem(UUID productId){
        return inventoryItemMap.get(productId);
    }

    public void addInventoryItem(InventoryItem inventoryItem){
        inventoryItemMap.put(inventoryItem.getId(), inventoryItem);
    }
}
