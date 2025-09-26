package com.example.parkinglot.pricing;

public final class BillingStrategies {
    private BillingStrategies() {}

    public static BillingStrategy timePlusEV() {
        return new ChargingFeeDecorator(new TimeBasedBillingStrategy());
    }
}
