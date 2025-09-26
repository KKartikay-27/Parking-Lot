package com.example.parkinglot.domain;

import java.time.Instant;

public class EVSession {
    private final Instant startedAt;
    private Instant endedAt;
    private double kWhConsumed; // optional if metered

    public EVSession(Instant startedAt) {
        this.startedAt = startedAt;
    }

    public Instant getStartedAt() { return startedAt; }
    public Instant getEndedAt() { return endedAt; }
    public void end(Instant endedAt) { this.endedAt = endedAt; }

    public double getKWhConsumed() { return kWhConsumed; }
    public void addKWh(double delta) { this.kWhConsumed += delta; }
}
