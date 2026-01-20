package com.ap.entity;

import lombok.Getter;

import java.util.UUID;
import java.util.concurrent.locks.ReentrantLock;

@Getter
public class InventoryItem {
    private UUID id;
    private int totalQuantity;
    private int reservedQuantity;
    private double price;

    private final ReentrantLock lock = new ReentrantLock();

    public InventoryItem(UUID productId, int quantity, double price) {
        this.id = productId;
        this.totalQuantity = quantity;
        this.reservedQuantity = 0;
        this.price = price;
    }

    public boolean reserve(int quantity) {
        lock.tryLock();
        try {
            if (availableQuantity() < quantity) {
                return false;
            }
            reservedQuantity += quantity;
            return true;
        } finally {
            lock.unlock();
        }
    }

    public void release(int quantity) {
        lock.tryLock();
        try {
            reservedQuantity -= quantity;
        } finally {
            lock.unlock();
        }
    }

    public void confirm(int quantity) {
        lock.tryLock();
        try {
            reservedQuantity -= quantity;
            totalQuantity -= quantity;
        } finally {
            lock.unlock();
        }
    }

    public int availableQuantity() {
        lock.tryLock();

        try {
            return totalQuantity - reservedQuantity;
        } finally {
            lock.unlock();
        }
    }
}
