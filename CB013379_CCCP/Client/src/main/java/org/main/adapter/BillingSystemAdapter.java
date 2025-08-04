package org.main.adapter;

import org.main.billing.Item;

import java.util.List;

public class BillingSystemAdapter implements OldBillingSystem {
    private NewBillingSystem newBillingSystem;

    public BillingSystemAdapter(NewBillingSystem newBillingSystem) {
        this.newBillingSystem = newBillingSystem;
    }

    public void oldGenerateBill() {
        newBillingSystem.generateBill();
    }

    public double calculateTotalDue(List<Item> items) {

        return 0.0;
    }
}
