package com.example.parkinglot.strategy.allocation;

import com.example.parkinglot.domain.ParkingLot;
import com.example.parkinglot.domain.Spot;
import com.example.parkinglot.domain.Vehicle;

public interface SpotAllocationStrategy {
    Spot allocate(Vehicle vehicle, ParkingLot lot);
}
