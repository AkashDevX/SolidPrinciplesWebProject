package org.main.decorator;

import org.junit.Before;
import org.junit.Test;
import org.main.billing.Item;

import java.util.ArrayList;
import java.util.List;

import static org.junit.Assert.assertEquals;

public class BasicBillTest {
    private BasicBill basicBill;
    private List<Item> items;

    @Before
    public void setUp() {
        basicBill = new BasicBill();
        items = new ArrayList<>();
        items.add(new Item("101", "Apple", 10, 2.50));
    }

   
}
