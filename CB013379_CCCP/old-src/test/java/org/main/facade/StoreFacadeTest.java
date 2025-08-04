package org.main.facade;

import org.junit.Before;
import org.junit.Test;
import org.main.billing.Item;

import java.util.ArrayList;
import java.util.List;

import static org.junit.Assert.*;

public class StoreFacadeTest {
    private StoreFacade storeFacade;

    @Before
    public void setUp() {
        storeFacade = new StoreFacade();
    }

    @Test
    public void testGetItemByCode() {
        Item item = storeFacade.getItemByCode("101");
        assertNotNull(item);
        assertEquals("Apple", item.getName());
    }

    @Test
    public void testCalculateTotalDue() {
        List<Item> items = new ArrayList<>();
        items.add(new Item("101", "Apple", 10, 2.50));
        double totalDue = storeFacade.calculateTotalDue(items);
        assertEquals(25.0, totalDue, 0.01);
    }

    @Test
    public void testProcessPayment() {
        List<Item> items = new ArrayList<>();
        items.add(new Item("101", "Apple", 10, 2.50));
        double change = storeFacade.processPayment(items, 30.0);
        assertEquals(5.0, change, 0.01);
    }

    @Test
    public void testGenerateBill() {
        List<Item> items = new ArrayList<>();
        items.add(new Item("101", "Apple", 10, 2.50));
        double cashTendered = 30.0;
        double change = 5.0;
        int discountPercentage = 10;
        storeFacade.generateBill(items, cashTendered, change, discountPercentage);
        // You can add assertions to verify the output if needed
    }
}
