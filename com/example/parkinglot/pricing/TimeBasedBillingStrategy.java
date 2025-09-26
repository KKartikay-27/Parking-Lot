package com.example.parkinglot.pricing;

import com.example.parkinglot.domain.Receipt;
import com.example.parkinglot.domain.Ticket;
import com.example.parkinglot.domain.VehicleType;

import java.time.Duration;
import java.time.Instant;

public class TimeBasedBillingStrategy implements BillingStrategy {
    @Override
    public Receipt calculate(Ticket ticket, PricingContext context) {
        Instant end = ticket.getPaidAt() != null ? ticket.getPaidAt() : Instant.now();
        long minutes = Math.max(0, Duration.between(ticket.getIssuedAt(), end).toMinutes());
        int unit = Math.max(1, context.getBillingUnitMinutes());
        long roundedUnits = (minutes + unit - 1) / unit;
        double hours = (roundedUnits * unit) / 60.0;

        VehicleType type = ticket.getVehicleType();
        double rate = context.getHourlyRate(type);
        double base = rate * hours;

        Receipt receipt = new Receipt(ticket.getTicketId());
        receipt.addLineItem("Parking (" + type + ")", base);
        return receipt;
    }
}
