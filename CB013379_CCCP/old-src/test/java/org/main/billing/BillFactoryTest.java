package org.main.billing;

import org.junit.Test;

import static org.junit.Assert.assertTrue;

public class BillFactoryTest {

    @Test
    public void testCreateBill() {
        Bill regularBill = BillFactory.createBill("regular");
        assertTrue(regularBill instanceof RegularBill);

        Bill discountedBill = BillFactory.createBill("discounted");
        assertTrue(discountedBill instanceof DiscountedBill);
    }
}
