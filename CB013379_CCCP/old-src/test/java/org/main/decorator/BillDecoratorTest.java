package org.main.decorator;

import org.junit.Before;
import org.junit.Test;
import org.main.billing.Bill;
import org.main.billing.Item;
import org.main.billing.RegularBill;

import java.util.ArrayList;
import java.util.List;

import static org.junit.Assert.assertEquals;

public class BillDecoratorTest {
    private Bill bill;
    private List<Item> items;

    @Before
    public void setUp() {
        bill = new RegularBill();
        items = new ArrayList<>();
        items.add(new Item("101", "Apple", 10, 2.50));
    }

    @Test
    public void testGenerateBill() {
        Bill decoratedBill = new DiscountedBill(bill);
        decoratedBill.generateBill(items, 100.0, 50.0, 5.0, 1, "2024-06-08");
        // Add assertions to verify the decorated bill output
    }
}
