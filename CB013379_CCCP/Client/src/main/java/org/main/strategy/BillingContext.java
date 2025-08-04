package org.main.strategy;

public class BillingContext {
    private BillingStrategy strategy;

    public BillingContext(BillingStrategy strategy) {
        this.strategy = strategy;
    }

    public void setStrategy(BillingStrategy strategy) {
        this.strategy = strategy;
    }

    public double getFinalBill(double rawBill) {
        return strategy.getFinalBill(rawBill);
    }
}
