package org.main.adapter;

import org.junit.Before;
import org.junit.Test;
import org.main.billing.Item;

import java.util.ArrayList;
import java.util.List;

import static org.junit.Assert.assertEquals;

public class BillingSystemAdapterTest {
    private BillingSystemAdapter billingSystemAdapter;

    @Before
    public void setUp() {
        billingSystemAdapter = new BillingSystemAdapter(new NewBillingSystem() {
            @Override
            public void generateBill() {
                System.out.println("Generating bill using new billing system");
            }
        });
    }

    @Test
    public void testCalculateTotalDue() {
        List<Item> items = new ArrayList<>();
        items.add(new Item("101", "Apple", 10, 2.50));
        items.add(new Item("102", "Banana", 5, 1.50));
        items.add(new Item("103", "Orange", 15, 1.00));
        double totalDue = billingSystemAdapter.calculateTotalDue(items);
        assertEquals(0.0, totalDue, 0.0);

    }
}
