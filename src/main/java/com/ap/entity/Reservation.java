package com.ap.entity;

import com.ap.constant.ReservationStatus;
import lombok.Getter;

import java.time.LocalDateTime;
import java.util.UUID;

@Getter
public class Reservation {
    private UUID id;
    private UUID userId;
    private UUID productId;
    private int quantity;
    private ReservationStatus status;
    private LocalDateTime expiryTime;
    private double totalAmount;
    private double partialAmount;
    private double remainingAmount;

    public Reservation(UUID userId, UUID productId, int quantity, LocalDateTime expiryTime, double itemPrice, double partialAmount) {
        this.id = UUID.randomUUID();
        this.userId = userId;
        this.productId = productId;
        this.quantity = quantity;
        status = ReservationStatus.RESERVED;
        this.expiryTime = expiryTime;
        this.totalAmount = quantity * itemPrice;
        this.partialAmount = partialAmount;
        this.remainingAmount = this.totalAmount - partialAmount;
    }

    public synchronized boolean isExpired(){
        return LocalDateTime.now().isAfter(expiryTime);
    }

    public synchronized void expire(){
        status = ReservationStatus.EXPIRED;
    }

    public synchronized void complete(){
        status = ReservationStatus.COMPLETED;
    }
}
