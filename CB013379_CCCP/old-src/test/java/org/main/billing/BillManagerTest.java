package org.main.billing;

import org.junit.Before;
import org.junit.Test;

import java.util.ArrayList;
import java.util.List;

import static org.junit.Assert.assertEquals;

public class BillManagerTest {
    private BillManager billManager;
    private List<Item> items;

    @Before
    public void setUp() {
        billManager = new BillManager();
        items = new ArrayList<>();
        items.add(new Item("101", "Apple", 10, 2.50));
    }

    @Test
    public void testCalculateDiscount() {
        double discount = billManager.calculateDiscount(100.0, 10.0);
        assertEquals(10.0, discount, 0.01);
    }

    @Test
    public void testCalculateTotalDue() {
        double totalDue = billManager.calculateTotalDue(items);
        assertEquals(25.0, totalDue, 0.01);
    }


}
