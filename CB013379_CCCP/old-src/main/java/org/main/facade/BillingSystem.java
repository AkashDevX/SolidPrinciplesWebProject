package org.main.facade;

import org.main.billing.Item;

import java.util.List;

public class BillingSystem {
    public double calculateTotalDue(List<Item> items) {
        double totalDue = 0;
        for (Item item : items) {
            totalDue += item.getQuantity() * item.getPrice();
        }
        return totalDue;
    }
}
