package org.main.reporting;

import org.junit.Before;
import org.junit.Test;
import org.main.billing.Item;

import java.util.List;

import static org.junit.Assert.assertNotNull;

public class ReportingSystemTest {
    private ReportingSystem reportingSystem;

    @Before
    public void setUp() {
        reportingSystem = new ReportingSystem();
    }

    @Test
    public void testGetTotalSales() {
        List<SaleReport> reports = reportingSystem.getTotalSales("2024-06-08");
        assertNotNull(reports);
    }

    @Test
    public void testGetItemsToReshelve() {
        List<Item> items = reportingSystem.getItemsToReshelve();
        assertNotNull(items);
    }

    @Test
    public void testGetReorderItems() {
        List<Item> items = reportingSystem.getReorderItems();
        assertNotNull(items);
    }

    @Test
    public void testGetStockReport() {
        List<StockReport> reports = reportingSystem.getStockReport();
        assertNotNull(reports);
    }

    @Test
    public void testGetBillReport() {
        List<BillReport> reports = reportingSystem.getBillReport();
        assertNotNull(reports);
    }
}
