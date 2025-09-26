package com.example.parkinglot.domain;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public class Floor {
    private final int level;
    private final List<Spot> spots = new ArrayList<>();

    public Floor(int level) {
        this.level = level;
    }

    public int getLevel() { return level; }

    public List<Spot> getSpots() { return Collections.unmodifiableList(spots); }

    public void addSpot(Spot spot) {
        spots.add(spot);
    }
}
