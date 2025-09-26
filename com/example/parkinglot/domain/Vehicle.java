package com.example.parkinglot.domain;

public class Vehicle {
    private final String id;
    private final VehicleType type;
    private final boolean ev;

    public Vehicle(String id, VehicleType type, boolean ev) {
        this.id = id;
        this.type = type;
        this.ev = ev;
    }

    public String getId() { return id; }
    public VehicleType getType() { return type; }
    public boolean isEv() { return ev; }
}
