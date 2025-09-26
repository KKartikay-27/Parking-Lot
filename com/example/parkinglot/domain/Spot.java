package com.example.parkinglot.domain;

import java.util.Objects;

public class Spot {
    private final String id;
    private final VehicleType type;
    private final boolean hasCharger;
    private final int floorNumber;
    private final int distanceFromEntry; // lower = nearer
    private SpotState state = SpotState.FREE;

    public Spot(String id, VehicleType type, boolean hasCharger, int floorNumber, int distanceFromEntry) {
        this.id = id;
        this.type = type;
        this.hasCharger = hasCharger;
        this.floorNumber = floorNumber;
        this.distanceFromEntry = distanceFromEntry;
    }

    public String getId() { return id; }
    public VehicleType getType() { return type; }
    public boolean isHasCharger() { return hasCharger; }
    public int getFloorNumber() { return floorNumber; }
    public int getDistanceFromEntry() { return distanceFromEntry; }
    public SpotState getState() { return state; }

    public void occupy() { this.state = SpotState.OCCUPIED; }
    public void hold() { this.state = SpotState.HELD; }
    public void free() { this.state = SpotState.FREE; }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || getClass() != o.getClass()) return false;
        Spot spot = (Spot) o;
        return Objects.equals(id, spot.id);
    }

    @Override
    public int hashCode() {
        return Objects.hash(id);
    }
}
