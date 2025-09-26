package com.example.parkinglot.pricing;

import com.example.parkinglot.domain.Receipt;
import com.example.parkinglot.domain.Ticket;

public interface BillingStrategy {
    Receipt calculate(Ticket ticket, PricingContext context);
}
