package com.ap.repo;

import com.ap.entity.Reservation;

import java.util.HashMap;
import java.util.Map;
import java.util.UUID;
import java.util.concurrent.ConcurrentHashMap;

public class ReservationRepo {
    private final Map<UUID, Reservation> reservationMap;

    public ReservationRepo() {
        this.reservationMap = new ConcurrentHashMap<>();
    }

    public Reservation getReservation(UUID reservationId){
        return reservationMap.get(reservationId);
    }

    public void addReservation(Reservation reservation){
        reservationMap.put(reservation.getId(), reservation);
    }
}
