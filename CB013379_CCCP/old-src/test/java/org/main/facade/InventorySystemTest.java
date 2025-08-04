package org.main.facade;

import org.junit.Before;
import org.junit.Test;
import org.main.billing.Item;

import java.util.ArrayList;
import java.util.List;

import static org.junit.Assert.assertNotNull;

public class InventorySystemTest {
    private InventorySystem inventorySystem;

    @Before
    public void setUp() {
        inventorySystem = new InventorySystem();
    }

    @Test
    public void testUpdateStock() {
        List<Item> items = new ArrayList<>();
        items.add(new Item("101", "Apple", 5, 2.50));
        inventorySystem.updateStock(items);
        // You can add assertions to verify the output if needed
    }
}
