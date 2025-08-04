package org.main.strategy;

public class RegularBillingStrategy implements BillingStrategy {
    public double getFinalBill(double rawBill) {
        return rawBill;
    }
}
