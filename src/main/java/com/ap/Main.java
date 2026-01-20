package com.ap;

import com.ap.entity.InventoryItem;
import com.ap.entity.Reservation;
import com.ap.repo.InventoryRepo;
import com.ap.repo.ReservationRepo;
import com.ap.service.InventoryService;
import com.ap.service.ReservationService;

import java.util.UUID;

public class Main {
    public static void main(String[] args) {
        // Initialize repositories and services
        InventoryRepo inventoryRepo = new InventoryRepo();
        ReservationRepo reservationRepo = new ReservationRepo();

        InventoryService inventoryService = new InventoryService(inventoryRepo);
        ReservationService reservationService = new ReservationService(inventoryService, reservationRepo);

        // Create a sample product
        UUID productId = UUID.randomUUID();
        int initialStock = 10;
        double itemPrice = 29.99;
        inventoryRepo.addInventoryItem(new InventoryItem(productId, initialStock, itemPrice));

        System.out.println("=== Inventory System Demo ===");
        System.out.println("Created product with ID: " + productId);
        System.out.println("Initial stock: " + initialStock);
        System.out.println("Price per item: $" + itemPrice);
        System.out.println("----------------------------");

        // Demo 1: Successful reservation with payment details
        System.out.println("\n=== Demo 1: Successful Reservation with Payment ===");
        UUID userId1 = UUID.randomUUID();
        int quantity1 = 3;
        double itemPrice1 = inventoryRepo.getInventoryItem(productId).getPrice();
        double partialAmount1 = 50.00;

        System.out.println("Attempting to reserve " + quantity1 + " items");
        System.out.println("Price per item: $" + String.format("%.2f", itemPrice1));

        try {
            Reservation reservation1 = reservationService.createReservation(userId1, productId, quantity1, partialAmount1, itemPrice1);

            // Get the calculated amounts from the reservation
            System.out.println("Total amount: $" + String.format("%.2f", reservation1.getTotalAmount()));
            System.out.println("Partial payment: $" + String.format("%.2f", reservation1.getPartialAmount()));
            System.out.println("Remaining amount: $" + String.format("%.2f", reservation1.getRemainingAmount()));
            System.out.println("\n✅ Reservation successful! ID: " + reservation1.getId());
            System.out.println("Remaining available quantity: " +
                    inventoryRepo.getInventoryItem(productId).availableQuantity());

            // Complete the reservation
            System.out.println("\nCompleting the reservation...");
            System.out.println("Paying remaining amount: $" +
                    String.format("%.2f", reservation1.getRemainingAmount()));
            reservationService.completeReservation(reservation1.getId());

            System.out.println("\n✅ Reservation completed successfully!");
            System.out.println("Payment summary:");
            System.out.println("- Total amount: $" +
                    String.format("%.2f", reservation1.getTotalAmount()));
            System.out.println("- Partial payment: $" +
                    String.format("%.2f", reservation1.getPartialAmount()));
            System.out.println("- Paid now: $" +
                    String.format("%.2f", reservation1.getRemainingAmount()));
            System.out.println("- Remaining amount: $0.00");
            System.out.println("\nFinal stock: " +
                    (inventoryRepo.getInventoryItem(productId).getTotalQuantity() -
                            inventoryRepo.getInventoryItem(productId).getReservedQuantity()));
        } catch (Exception e) {
            System.out.println("❌ Error: " + e.getMessage());
        }

        // Demo 2: Insufficient stock
        System.out.println("\n=== Demo 2: Insufficient Stock ===");
        UUID userId2 = UUID.randomUUID();
        int quantity2 = 20; // More than available
        double partialAmount2 = 100.00;

        System.out.println("Attempting to reserve " + quantity2 + " items");
        System.out.println("Price per item: $" + String.format("%.2f", itemPrice1));
        System.out.println("Partial payment: $" + String.format("%.2f", partialAmount2));

        try {
            Reservation reservation2 = reservationService.createReservation(
                    userId2, productId, quantity2, partialAmount2, itemPrice1);
            System.out.println("\n✅ Reservation successful! ID: " + reservation2.getId());
        } catch (Exception e) {
            System.out.println("❌ Failed to create reservation: " + e.getMessage());
        }

        // Demo 3: Multiple reservations with payment details
        System.out.println("\n=== Demo 3: Multiple Reservations ===");
        int quantity3a = 4;
        int quantity3b = 3;
        double partialAmount3 = 75.00;

        System.out.println("Creating first reservation for " + quantity3a + " items...");
        System.out.println("Price per item: $" + String.format("%.2f", itemPrice1));
        System.out.println("Partial payment: $" + String.format("%.2f", partialAmount3));

        try {
            Reservation reservation3a = reservationService.createReservation(
                    UUID.randomUUID(), productId, quantity3a, partialAmount3, itemPrice1);

            System.out.println("\n✅ First reservation successful! ID: " + reservation3a.getId());
            System.out.println("Total amount: $" + String.format("%.2f", reservation3a.getTotalAmount()));
            System.out.println("Remaining amount to pay: $" +
                    String.format("%.2f", reservation3a.getRemainingAmount()));

            System.out.println("\nAvailable quantity after first reservation: " +
                    inventoryRepo.getInventoryItem(productId).availableQuantity());

            System.out.println("\nAttempting second reservation for " + quantity3b + " items...");
            System.out.println("Price per item: $" + String.format("%.2f", itemPrice1));
            System.out.println("Partial payment: $" + String.format("%.2f", partialAmount3));

            Reservation reservation3b = reservationService.createReservation(
                    UUID.randomUUID(), productId, quantity3b, partialAmount3, itemPrice1);

            System.out.println("\n✅ Second reservation successful! ID: " + reservation3b.getId());
            System.out.println("Total amount: $" + String.format("%.2f", reservation3b.getTotalAmount()));
            System.out.println("Remaining amount to pay: $" +
                    String.format("%.2f", reservation3b.getRemainingAmount()));

            System.out.println("\nAvailable quantity after second reservation: " +
                    inventoryRepo.getInventoryItem(productId).availableQuantity());
        } catch (Exception e) {
            System.out.println("❌ Error: " + e.getMessage());
        }

        // Demo 4: Expired reservation with payment details
        System.out.println("\n=== Demo 4: Expired Reservation ===");
        UUID userId4 = UUID.randomUUID();
        int quantity4 = 2;
        double partialAmount4 = 30.00;

        System.out.println("Creating reservation that will expire...");
        System.out.println("Reserving " + quantity4 + " items");
        System.out.println("Price per item: $" + String.format("%.2f", itemPrice1));
        System.out.println("Partial payment: $" + String.format("%.2f", partialAmount4));

        try {
            // In a real scenario, we'd create the reservation and wait for it to expire
            // For demo purposes, we'll just show the flow
            System.out.println("\n(In a real scenario, we'd create the reservation and wait for it to expire)");
            System.out.println("After expiration, inventory would be automatically released.");
            System.out.println("Partial payment of $" + String.format("%.2f", partialAmount4) +
                    " would be refunded.");

            try {
                // In a real scenario, we'd wait for the reservation to expire
                // For demo purposes, we'll just show the flow
                System.out.println("\n(In a real scenario, we'd wait for the reservation to expire)");
                System.out.println("After expiration, inventory would be automatically released.");
                System.out.println("Partial payment of $" + String.format("%.2f", partialAmount4) +
                        " would be refunded.");
            } catch (Exception e) {
                System.out.println("❌ Error: " + e.getMessage());
            }

            System.out.println("\n=== Final Summary ===");
            System.out.println("Initial stock: " + initialStock);
            System.out.println("Current available: " +
                    inventoryRepo.getInventoryItem(productId).availableQuantity());
            System.out.println("Reserved quantity: " +
                    inventoryRepo.getInventoryItem(productId).getReservedQuantity());
            System.out.println("Total sold: " +
                    (initialStock - inventoryRepo.getInventoryItem(productId).getTotalQuantity()));
        } catch (Exception e) {
            throw new RuntimeException(e);
        }
    }
}