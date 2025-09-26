package com.example.parkinglot.gate;

import com.example.parkinglot.domain.Receipt;
import com.example.parkinglot.pricing.PricingContext;
import com.example.parkinglot.service.ParkingManager;

public class ExitGate {
    private final String gateId;
    private final ParkingManager manager;

    public ExitGate(String gateId, ParkingManager manager) {
        this.gateId = gateId;
        this.manager = manager;
    }

    public String getGateId() { return gateId; }

    public Receipt processExit(String ticketId, PricingContext context) {
        return manager.exit(ticketId, context);
    }
}
