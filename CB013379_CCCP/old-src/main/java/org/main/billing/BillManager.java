package org.main.billing;

import java.util.List;

public class BillManager {
    private static int serialNumber = 1;

    public void generateBill(Bill bill, List<Item> items, double cashTendered, double change, double discountRate) {
        String billDate = new java.util.Date().toString();
        double totalAmount = calculateTotalDue(items);
        double discount = calculateDiscount(totalAmount, discountRate); // Correct discount calculation
        double amountAfterDiscount = totalAmount - discount; // Calculate the amount after applying discount
        bill.generateBill(items, cashTendered, change, discount, serialNumber, billDate);
        serialNumber++;
    }

    // Calculate discount correctly
    public double calculateDiscount(double totalAmount, double discountRate) {
        return totalAmount * discountRate / 100.0; // Discount is a fraction of 100
    }

    public double calculateTotalDue(List<Item> items) {
        double total = 0;
        for (Item item : items) {
            total += item.getPrice() * item.getQuantity();
        }
        return total;
    }

    public static int getSerialNumber() {
        return serialNumber;
    }
}
