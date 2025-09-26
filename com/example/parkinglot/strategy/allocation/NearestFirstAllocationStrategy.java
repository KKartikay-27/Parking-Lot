package com.example.parkinglot.strategy.allocation;

import com.example.parkinglot.domain.Floor;
import com.example.parkinglot.domain.ParkingLot;
import com.example.parkinglot.domain.Spot;
import com.example.parkinglot.domain.SpotState;
import com.example.parkinglot.domain.Vehicle;
import com.example.parkinglot.domain.VehicleType;

import java.util.Comparator;
import java.util.List;
import java.util.Optional;

public class NearestFirstAllocationStrategy implements SpotAllocationStrategy {
    private final boolean preferChargerForEV;

    public NearestFirstAllocationStrategy(boolean preferChargerForEV) {
        this.preferChargerForEV = preferChargerForEV;
    }

    @Override
    public Spot allocate(Vehicle vehicle, ParkingLot lot) {
        List<Floor> floors = lot.getFloors();
        if (vehicle.isEv() && preferChargerForEV) {
            Optional<Spot> s = findNearest(vehicle.getType(), floors, true);
            if (s.isPresent()) return s.get();
        }
        return findNearest(vehicle.getType(), floors, false).orElse(null);
    }

    private Optional<Spot> findNearest(VehicleType type, List<Floor> floors, boolean requireCharger) {
        for (Floor floor : floors) {
            Optional<Spot> candidate = floor.getSpots().stream()
                .filter(sp -> sp.getType() == type)
                .filter(sp -> sp.getState() == SpotState.FREE)
                .filter(sp -> !requireCharger || sp.isHasCharger())
                .sorted(Comparator.comparingInt(Spot::getDistanceFromEntry))
                .findFirst();
            if (candidate.isPresent()) {
                return candidate;
            }
        }
        return Optional.empty();
    }
}
