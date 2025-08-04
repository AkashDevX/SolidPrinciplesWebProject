package org.main.billing;

import java.util.List;

public class RegularBill extends Bill {

    @Override
    public void generateBill(List<Item> items, double cashTendered, double change, double discount, int serialNumber, String billDate) {
        System.out.println("Generating Regular Bill...");
        System.out.println("=====================================");
        System.out.println("Item Name\tQuantity\tTotal Price");
        for (Item item : items) {
            System.out.println(item.getName() + "\t" + item.getQuantity() + "\t" + (item.getQuantity() * item.getPrice()));
        }
        System.out.println("=====================================");
        System.out.println("Total Amount: " + (calculateTotal(items) - discount));
        System.out.println("Discount: " + discount);
        System.out.println("Cash Tendered: " + cashTendered);
        System.out.println("Change: " + change);
        System.out.println("=====================================");
        System.out.println("Serial Number: " + serialNumber);
        System.out.println("Bill Date: " + billDate);
    }

    private double calculateTotal(List<Item> items) {
        double total = 0;
        for (Item item : items) {
            total += item.getQuantity() * item.getPrice();
        }
        return total;
    }

    @Override
    public void generateBill() {
        // Implementation not required for this example
    }
}