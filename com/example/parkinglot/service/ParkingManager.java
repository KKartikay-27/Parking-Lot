package com.example.parkinglot.service;

import com.example.parkinglot.domain.*;
import com.example.parkinglot.factory.TicketFactory;
import com.example.parkinglot.pricing.BillingStrategy;
import com.example.parkinglot.pricing.PricingContext;
import com.example.parkinglot.strategy.allocation.SpotAllocationStrategy;

import java.time.Instant;
import java.util.Map;
import java.util.Optional;
import java.util.concurrent.ConcurrentHashMap;

public class ParkingManager {
    private final ParkingLot lot;
    private final SpotAllocationStrategy allocationStrategy;
    private final BillingStrategy billingStrategy;
    private final TicketFactory ticketFactory;

    private final Map<String, Ticket> tickets = new ConcurrentHashMap<>();

    public ParkingManager(ParkingLot lot,
                          SpotAllocationStrategy allocationStrategy,
                          BillingStrategy billingStrategy,
                          TicketFactory ticketFactory) {
        this.lot = lot;
        this.allocationStrategy = allocationStrategy;
        this.billingStrategy = billingStrategy;
        this.ticketFactory = ticketFactory;
    }

    public Ticket enter(Vehicle vehicle) {
        Spot spot = allocationStrategy.allocate(vehicle, lot);
        if (spot == null) throw new NoSpotAvailableException("No spot available for " + vehicle.getType());
        spot.occupy();
        Ticket ticket = ticketFactory.create(vehicle.getId(), vehicle.getType(), spot.getId(), spot.getFloorNumber());
        tickets.put(ticket.getTicketId(), ticket);
        return ticket;
    }

    public boolean hasAvailability(Vehicle vehicle) {
        return allocationStrategy.allocate(vehicle, lot) != null;
    }

    public void startCharging(String ticketId) {
        Ticket ticket = requireTicket(ticketId);
        if (ticket.getEvSession() == null) {
            ticket.setEvSession(new EVSession(Instant.now()));
        }
    }

    public void addChargingKWh(String ticketId, double kwh) {
        Ticket ticket = requireTicket(ticketId);
        if (ticket.getEvSession() == null) {
            ticket.setEvSession(new EVSession(Instant.now()));
        }
        ticket.getEvSession().addKWh(kwh);
    }

    public void stopCharging(String ticketId) {
        Ticket ticket = requireTicket(ticketId);
        if (ticket.getEvSession() != null) {
            ticket.getEvSession().end(Instant.now());
        }
    }

    public Receipt exit(String ticketId, PricingContext context) {
        Ticket ticket = requireTicket(ticketId);
        ticket.setPaidAt(Instant.now());
        Receipt receipt = billingStrategy.calculate(ticket, context);
        findSpotById(ticket.getSpotId()).ifPresent(Spot::free);
        tickets.remove(ticketId);
        return receipt;
    }

    private Ticket requireTicket(String ticketId) {
        Ticket t = tickets.get(ticketId);
        if (t == null) throw new IllegalArgumentException("Invalid ticketId: " + ticketId);
        return t;
    }

    private Optional<Spot> findSpotById(String spotId) {
        for (Floor f : lot.getFloors()) {
            for (Spot s : f.getSpots()) {
                if (s.getId().equals(spotId)) return Optional.of(s);
            }
        }
        return Optional.empty();
    }
}
