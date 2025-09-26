package com.example.parkinglot.domain;

import java.time.Instant;
import java.util.ArrayList;
import java.util.List;

public class Ticket {
    private final String ticketId;
    private final String vehicleId;
    private final VehicleType vehicleType;
    private final String spotId;
    private final int floorNumber;
    private final Instant issuedAt;
    private Instant paidAt;
    private EVSession evSession; // nullable
    private final List<ChargeLineItem> charges = new ArrayList<>();

    public Ticket(String ticketId, String vehicleId, VehicleType vehicleType, String spotId, int floorNumber, Instant issuedAt) {
        this.ticketId = ticketId;
        this.vehicleId = vehicleId;
        this.vehicleType = vehicleType;
        this.spotId = spotId;
        this.floorNumber = floorNumber;
        this.issuedAt = issuedAt;
    }

    public String getTicketId() { return ticketId; }
    public String getVehicleId() { return vehicleId; }
    public VehicleType getVehicleType() { return vehicleType; }
    public String getSpotId() { return spotId; }
    public int getFloorNumber() { return floorNumber; }
    public Instant getIssuedAt() { return issuedAt; }

    public Instant getPaidAt() { return paidAt; }
    public void setPaidAt(Instant paidAt) { this.paidAt = paidAt; }

    public EVSession getEvSession() { return evSession; }
    public void setEvSession(EVSession evSession) { this.evSession = evSession; }

    public List<ChargeLineItem> getCharges() { return charges; }
}
