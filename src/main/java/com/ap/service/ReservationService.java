package com.ap.service;

import com.ap.constant.ReservationStatus;
import com.ap.entity.Reservation;
import com.ap.repo.ReservationRepo;
import com.ap.repo.UserRepo;

import java.time.LocalDateTime;
import java.util.UUID;

public class ReservationService {
    private final static int RESERVATION_EXPIRY_DAYS = 15;

    private final InventoryService inventoryService;
    private final ReservationRepo reservationRepo;

    public ReservationService(InventoryService inventoryService, ReservationRepo reservationRepo) {
        this.inventoryService = inventoryService;
        this.reservationRepo = reservationRepo;
    }

    public Reservation createReservation(UUID userId, UUID productId, int quantity, double partialAmount, double itemPrice){
        boolean reservationCreated = inventoryService.reserve(productId, quantity);
        if (!reservationCreated) {
            throw new IllegalArgumentException("Failed to reserve inventory");
        }

        Reservation reservation = new Reservation(userId, productId, quantity, 
            LocalDateTime.now().plusDays(RESERVATION_EXPIRY_DAYS), itemPrice, partialAmount);
        reservationRepo.addReservation(reservation);
        return reservation;
    }

    public void completeReservation(UUID reservationId){
        Reservation reservation = reservationRepo.getReservation(reservationId);
        if (reservation == null) {
            throw new IllegalArgumentException("Reservation not found");
        }

        synchronized (reservation){
            if(reservation.getStatus() != ReservationStatus.RESERVED){
                return;
            }

            if (reservation.isExpired()){
                expireReservation(reservationId);
                return;
            }
            reservation.complete();
            inventoryService.confirm(reservation.getProductId(), reservation.getQuantity());
        }
    }

    private void expireReservation(UUID reservationId){
        Reservation reservation = reservationRepo.getReservation(reservationId);
        if(reservation == null){
            throw new RuntimeException("Reservation not found: "+ reservationId);
        }

        synchronized (reservation){
            if(reservation.getStatus() != ReservationStatus.RESERVED){
                return;
            }
            reservation.expire();
            inventoryService.release(reservation.getProductId(), reservation.getQuantity());
        }
    }
}
