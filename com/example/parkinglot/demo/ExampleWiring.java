package com.example.parkinglot.demo;

import com.example.parkinglot.domain.*;
import com.example.parkinglot.factory.SpotFactory;
import com.example.parkinglot.factory.TicketFactory;
import com.example.parkinglot.gate.EntryGate;
import com.example.parkinglot.gate.ExitGate;
import com.example.parkinglot.pricing.*;
import com.example.parkinglot.service.ParkingManager;
import com.example.parkinglot.strategy.allocation.NearestFirstAllocationStrategy;
import com.example.parkinglot.strategy.allocation.SpotAllocationStrategy;

public class ExampleWiring {
    public static void main(String[] args) {
        ParkingLot lot = new ParkingLot();
        SpotFactory spotFactory = new SpotFactory();
        Floor f0 = new Floor(0);
        f0.addSpot(spotFactory.create("S0-C1", VehicleType.CAR, true, 0, 5));
        f0.addSpot(spotFactory.create("S0-C2", VehicleType.CAR, false, 0, 10));
        f0.addSpot(spotFactory.create("S0-B1", VehicleType.BIKE, false, 0, 3));
        Floor f1 = new Floor(1);
        f1.addSpot(spotFactory.create("S1-C1", VehicleType.CAR, true, 1, 6));
        f1.addSpot(spotFactory.create("S1-T1", VehicleType.TRUCK, false, 1, 12));
        lot.addFloor(f0);
        lot.addFloor(f1);

        SpotAllocationStrategy allocation = new NearestFirstAllocationStrategy(true);
        BillingStrategy billing = BillingStrategies.timePlusEV();

        ParkingManager manager = new ParkingManager(lot, allocation, billing, new TicketFactory());

        EntryGate entry = new EntryGate("G0", manager);
        ExitGate exit = new ExitGate("X0", manager);

        PricingContext pricing = new PricingContext()
                .withHourlyRate(VehicleType.BIKE, 20)
                .withHourlyRate(VehicleType.CAR, 50)
                .withHourlyRate(VehicleType.TRUCK, 100)
                .setBillingUnitMinutes(15)
                .setEvSessionFee(10)
                .setEvPerKWh(12)
                .setEvPerMinute(0.0);

        Vehicle evCar = new Vehicle("V-123", VehicleType.CAR, true);
        if (!entry.hasAvailability(evCar)) {
            System.out.println("No spot available at entry for CAR EV");
            return;
        }

        Ticket ticket = entry.issueTicket(evCar);
        manager.startCharging(ticket.getTicketId());
        manager.addChargingKWh(ticket.getTicketId(), 7.5);
        manager.stopCharging(ticket.getTicketId());

        Receipt receipt = exit.processExit(ticket.getTicketId(), pricing);
        System.out.println("Receipt for ticket " + receipt.getTicketId());
        receipt.getLineItems().forEach(li -> System.out.println(li.getDescription() + ": " + li.getAmount()));
        System.out.println("Total: " + receipt.getTotalAmount());
    }
}
