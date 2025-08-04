package org.main.decorator;

import org.main.billing.Bill;
import org.main.billing.Item;

import java.util.List;

public abstract class BillDecorator extends Bill {
    protected Bill decoratedBill;

    public BillDecorator(Bill decoratedBill) {
        this.decoratedBill = decoratedBill;
    }

    @Override
    public void generateBill(List<Item> items, double cashTendered, double change, double discount, int serialNumber, String billDate) {
        decoratedBill.generateBill(items, cashTendered, change, discount, serialNumber, billDate);
    }

    @Override
    public void generateBill() {
        decoratedBill.generateBill();
    }
}
