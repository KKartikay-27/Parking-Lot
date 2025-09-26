package com.example.parkinglot.domain;

public class ChargeLineItem {
    private final String description;
    private final double amount;

    public ChargeLineItem(String description, double amount) {
        this.description = description;
        this.amount = amount;
    }

    public String getDescription() { return description; }
    public double getAmount() { return amount; }
}
