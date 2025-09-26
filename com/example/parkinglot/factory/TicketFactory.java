package com.example.parkinglot.factory;

import com.example.parkinglot.domain.Ticket;
import com.example.parkinglot.domain.VehicleType;

import java.time.Instant;
import java.util.UUID;

public class TicketFactory {
    public Ticket create(String vehicleId, VehicleType vehicleType, String spotId, int floorNumber) {
        String ticketId = UUID.randomUUID().toString();
        return new Ticket(ticketId, vehicleId, vehicleType, spotId, floorNumber, Instant.now());
    }
}
