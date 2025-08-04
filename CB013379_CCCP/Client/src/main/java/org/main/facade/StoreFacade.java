package org.main.facade;

import org.main.billing.Bill;
import org.main.billing.BillManager;
import org.main.billing.DiscountedBill;
import org.main.billing.Item;
import org.main.billing.RegularBill;
import org.main.facade.BillingSystem;
import org.main.db.DatabaseConnectionManager;
import org.main.db.ItemDAO;
import org.main.facade.InventorySystem;
import org.main.reporting.BillReport;
import org.main.reporting.ReportingSystem;
import org.main.reporting.SaleReport;
import org.main.reporting.StockReport;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.List;

public class StoreFacade {
    private BillingSystem billingSystem;
    private InventorySystem inventorySystem;
    private ReportingSystem reportingSystem;
    private BillManager billManager;
    private ItemDAO itemDAO;


    public StoreFacade() {
        billingSystem = new BillingSystem();
        inventorySystem = new InventorySystem();
        reportingSystem = new ReportingSystem();
        billManager = new BillManager();
        itemDAO = new ItemDAO();
    }

    public void addItem(Item item) {
        itemDAO.updateItemQuantity(item.getCode(), item.getQuantity());
    }

    public List<StockReport> fetchAdditionalStockReports(int offset, int limit) {
        return reportingSystem.fetchAdditionalStockReports(offset, limit);
    }
    public Item getItemByCode(String code) {
        return itemDAO.getItemByCode(code);
    }


    public double calculateTotalDue(List<Item> items) {
        return billingSystem.calculateTotalDue(items);
    }

    public double processPayment(List<Item> items, double cashTendered) {
        double totalDue = billingSystem.calculateTotalDue(items);
        return cashTendered - totalDue;
    }

    public void generateBill(List<Item> items, double cashTendered, double change, double discountRate) {
        double totalAmount = billingSystem.calculateTotalDue(items);
        double discount = billManager.calculateDiscount(totalAmount, discountRate);
        Bill bill;
        if (discount > 0) {
            bill = new DiscountedBill();
        } else {
            bill = new RegularBill();
        }
        billManager.generateBill(bill, items, cashTendered, change, discount);
        inventorySystem.updateStock(items); // Update stock here
        saveBillToDatabase(items, cashTendered, change, discount);
        itemDAO.updateItemQuantities(items);
    }

    public void addNewStock(String itemCode,String itemName,double itemPrice, int quantity, String purchaseDate, String expiryDate) {
        inventorySystem.addNewStock(itemCode,itemName,itemPrice, quantity, purchaseDate, expiryDate);
    }

    private void saveBillToDatabase(List<Item> items, double cashTendered, double change, double discount) {
        Connection connection = null;
        PreparedStatement insertBillStatement = null;
        PreparedStatement insertBillItemsStatement = null;
        ResultSet generatedKeys = null;

        try {
            connection = DatabaseConnectionManager.getInstance().getConnection();
            connection.setAutoCommit(false);

            String insertBillSQL = "INSERT INTO bills (total_amount, discount, cash_tendered, change_amount, bill_date, serial_number) VALUES (?, ?, ?, ?, ?, ?)";
            insertBillStatement = connection.prepareStatement(insertBillSQL, PreparedStatement.RETURN_GENERATED_KEYS);
            double totalAmount = billingSystem.calculateTotalDue(items);
            insertBillStatement.setDouble(1, totalAmount);
            insertBillStatement.setDouble(2, discount);
            insertBillStatement.setDouble(3, cashTendered);
            insertBillStatement.setDouble(4, change);
            insertBillStatement.setTimestamp(5, new java.sql.Timestamp(System.currentTimeMillis()));
            insertBillStatement.setInt(6, BillManager.getSerialNumber());
            insertBillStatement.executeUpdate();

            generatedKeys = insertBillStatement.getGeneratedKeys();
            if (generatedKeys.next()) {
                int billId = generatedKeys.getInt(1);

                String insertBillItemsSQL = "INSERT INTO bill_items (bill_id, item_name, quantity, total_price) VALUES (?, ?, ?, ?)";
                insertBillItemsStatement = connection.prepareStatement(insertBillItemsSQL);
                for (Item item : items) {
                    insertBillItemsStatement.setInt(1, billId);
                    insertBillItemsStatement.setString(2, item.getName());
                    insertBillItemsStatement.setInt(3, item.getQuantity());
                    insertBillItemsStatement.setDouble(4, item.getQuantity() * item.getPrice());
                    insertBillItemsStatement.executeUpdate();
                }
            }

            connection.commit();
        } catch (SQLException e) {
            try {
                connection.rollback();
            } catch (SQLException ex) {
                ex.printStackTrace();
            }
            e.printStackTrace();
        } finally {
            try {
                if (generatedKeys != null) generatedKeys.close();
                if (insertBillStatement != null) insertBillStatement.close();
                if (insertBillItemsStatement != null) insertBillItemsStatement.close();
                if (connection != null && !connection.isClosed()) {
                    connection.setAutoCommit(true);
                    connection.close();
                }
            } catch (SQLException e) {
                e.printStackTrace();
            }
        }
    }


    // Reporting methods
    public List<SaleReport> getTotalSales(String date) {
        return reportingSystem.getTotalSales(date);
    }

    public List<Item> getItemsToReshelve() {
        return reportingSystem.getItemsToReshelve();
    }

    public List<Item> getReorderItems() {
        return reportingSystem.getReorderItems();
    }

    public List<StockReport> getStockReport() {
        return reportingSystem.getStockReport();
    }

    public List<BillReport> getBillReport() {
        return reportingSystem.getBillReport();
    }
}
