package org.main.decorator;

import org.main.billing.Bill;
import org.main.billing.Item;

import java.util.List;

public class DiscountedBill extends BillDecorator {

    public DiscountedBill(Bill decoratedBill) {
        super(decoratedBill);
    }

    @Override
    public void generateBill(List<Item> items, double cashTendered, double change, double discount, int serialNumber, String billDate) {
        super.generateBill(items, cashTendered, change, discount, serialNumber, billDate);
        // Additional logic for discounted bill
        System.out.println("Discounted Bill:");
        double totalAmount = calculateTotal(items);
        System.out.println("Discount: " + discount);
        System.out.println("Total Amount after Discount: " + (totalAmount - discount));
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
        super.generateBill();
    }
}
