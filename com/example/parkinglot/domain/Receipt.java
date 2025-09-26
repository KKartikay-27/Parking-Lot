package com.example.parkinglot.domain;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public class Receipt {
    private final String ticketId;
    private final List<ChargeLineItem> lineItems = new ArrayList<>();

    public Receipt(String ticketId) {
        this.ticketId = ticketId;
    }

    public String getTicketId() { return ticketId; }

    public void addLineItem(String description, double amount) {
        lineItems.add(new ChargeLineItem(description, amount));
    }

    public List<ChargeLineItem> getLineItems() {
        return Collections.unmodifiableList(lineItems);
    }

    public double getTotalAmount() {
        return lineItems.stream().mapToDouble(ChargeLineItem::getAmount).sum();
    }
}
