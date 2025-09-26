package com.example.parkinglot.factory;

import com.example.parkinglot.domain.Spot;
import com.example.parkinglot.domain.VehicleType;

public class SpotFactory {
    public Spot create(String id, VehicleType type, boolean hasCharger, int floorNumber, int distanceFromEntry) {
        return new Spot(id, type, hasCharger, floorNumber, distanceFromEntry);
    }
}
