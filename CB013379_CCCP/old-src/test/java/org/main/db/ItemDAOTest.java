package org.main.db;

import org.junit.Before;
import org.junit.Test;
import org.main.billing.Item;

import java.sql.SQLException;

import static org.junit.Assert.*;

public class ItemDAOTest {
    private ItemDAO itemDAO;

    @Before
    public void setUp() {
        itemDAO = new ItemDAO();
    }

    @Test
    public void testGetItemByCode() {
        Item item = itemDAO.getItemByCode("101");
        assertNotNull(item);
        assertEquals("Apple", item.getName());
    }

    @Test
    public void testUpdateItemQuantity() {
        Item item = itemDAO.getItemByCode("101");
        int initialQuantity = item.getQuantity();
        itemDAO.updateItemQuantity("101", 5);
        item = itemDAO.getItemByCode("101");
        assertEquals(initialQuantity - 5, item.getQuantity());
    }
}
