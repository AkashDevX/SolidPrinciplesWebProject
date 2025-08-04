package org.main.facade;

import org.junit.Before;
import org.junit.Test;
import org.main.billing.Item;

import java.util.ArrayList;
import java.util.List;

import static org.junit.Assert.assertEquals;

public class BillingSystemTest {
    private BillingSystem billingSystem;
    private List<Item> items;

    @Before
    public void setUp() {
        billingSystem = new BillingSystem();
        items = new ArrayList<>();
        items.add(new Item("101", "Apple", 10, 2.50));
        items.add(new Item("102", "Banana", 5, 1.50));
    }

    @Test
    public void testCalculateTotalDue() {
        double totalDue = billingSystem.calculateTotalDue(items);
        assertEquals(32.50, totalDue, 0.01);
    }
}
