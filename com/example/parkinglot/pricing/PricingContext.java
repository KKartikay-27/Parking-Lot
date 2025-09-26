package com.example.parkinglot.pricing;

import com.example.parkinglot.domain.VehicleType;

import java.util.EnumMap;
import java.util.Map;

public class PricingContext {
    private final Map<VehicleType, Double> hourlyRates = new EnumMap<>(VehicleType.class);
    private int billingUnitMinutes = 15;
    private double evPerKWh = 0.0;
    private double evSessionFee = 0.0;
    private double evPerMinute = 0.0;

    public PricingContext withHourlyRate(VehicleType type, double rate) {
        hourlyRates.put(type, rate);
        return this;
    }

    public double getHourlyRate(VehicleType type) {
        return hourlyRates.getOrDefault(type, 0.0);
    }

    public int getBillingUnitMinutes() {
        return billingUnitMinutes;
    }

    public PricingContext setBillingUnitMinutes(int billingUnitMinutes) {
        this.billingUnitMinutes = billingUnitMinutes;
        return this;
    }

    public double getEvPerKWh() {
        return evPerKWh;
    }

    public PricingContext setEvPerKWh(double evPerKWh) {
        this.evPerKWh = evPerKWh;
        return this;
    }

    public double getEvSessionFee() {
        return evSessionFee;
    }

    public PricingContext setEvSessionFee(double evSessionFee) {
        this.evSessionFee = evSessionFee;
        return this;
    }

    public double getEvPerMinute() {
        return evPerMinute;
    }

    public PricingContext setEvPerMinute(double evPerMinute) {
        this.evPerMinute = evPerMinute;
        return this;
    }
}
