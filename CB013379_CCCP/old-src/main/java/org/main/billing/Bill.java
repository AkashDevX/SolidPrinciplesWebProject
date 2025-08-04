package org.main.billing;

import java.util.List;

public abstract class Bill {

    public abstract void generateBill(List<Item> items, double cashTendered, double change, double discount, int serialNumber, String billDate);

    // Method to add an item to the bill
    public void addItem(Item item) {
        // Implementation for adding an item to the bill
    }

    // Method to process payment
    public void processPayment(double payment) {
        // Implementation for processing payment
    }

    public abstract void generateBill();
}
