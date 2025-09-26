package com.example.parkinglot.pricing;

import com.example.parkinglot.domain.EVSession;
import com.example.parkinglot.domain.Receipt;
import com.example.parkinglot.domain.Ticket;

import java.time.Duration;
import java.time.Instant;

public class ChargingFeeDecorator implements BillingStrategy {
    private final BillingStrategy base;

    public ChargingFeeDecorator(BillingStrategy base) {
        this.base = base;
    }

    @Override
    public Receipt calculate(Ticket ticket, PricingContext context) {
        Receipt receipt = base.calculate(ticket, context);
        EVSession session = ticket.getEvSession();
        if (session != null) {
            double sessionFee = context.getEvSessionFee();
            if (sessionFee > 0) {
                receipt.addLineItem("EV Session Fee", sessionFee);
            }
            if (context.getEvPerKWh() > 0 && session.getKWhConsumed() > 0) {
                double energyCost = session.getKWhConsumed() * context.getEvPerKWh();
                receipt.addLineItem("EV Energy (" + session.getKWhConsumed() + " kWh)", energyCost);
            }
            if (context.getEvPerMinute() > 0) {
                Instant end = session.getEndedAt() != null ? session.getEndedAt() : Instant.now();
                long minutes = Math.max(0, Duration.between(session.getStartedAt(), end).toMinutes());
                double timeCost = minutes * context.getEvPerMinute();
                receipt.addLineItem("EV Charging Time (" + minutes + " min)", timeCost);
            }
        }
        return receipt;
    }
}
