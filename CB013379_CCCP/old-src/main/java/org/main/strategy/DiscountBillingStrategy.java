package org.main.strategy;

public class DiscountBillingStrategy implements BillingStrategy {
    public double getFinalBill(double rawBill) {
        return rawBill * 0.9; // 10% discount
    }
}
