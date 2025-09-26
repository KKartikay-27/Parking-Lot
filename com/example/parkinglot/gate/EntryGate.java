package com.example.parkinglot.gate;

import com.example.parkinglot.domain.Ticket;
import com.example.parkinglot.domain.Vehicle;
import com.example.parkinglot.service.NoSpotAvailableException;
import com.example.parkinglot.service.ParkingManager;

public class EntryGate {
    private final String gateId;
    private final ParkingManager manager;

    public EntryGate(String gateId, ParkingManager manager) {
        this.gateId = gateId;
        this.manager = manager;
    }

    public String getGateId() { return gateId; }

    public Ticket issueTicket(Vehicle vehicle) throws NoSpotAvailableException {
        return manager.enter(vehicle);
    }

    public boolean hasAvailability(Vehicle vehicle) {
        return manager.hasAvailability(vehicle);
    }
}
