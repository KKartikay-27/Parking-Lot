package com.example.parkinglot.domain;

import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.List;

// Composite: ParkingLot contains multiple Floors
public class ParkingLot {
    private final List<Floor> floors = new ArrayList<>();

    public void addFloor(Floor floor) {
        floors.add(floor);
        floors.sort(Comparator.comparingInt(Floor::getLevel));
    }

    public List<Floor> getFloors() {
        return Collections.unmodifiableList(floors);
    }
}
