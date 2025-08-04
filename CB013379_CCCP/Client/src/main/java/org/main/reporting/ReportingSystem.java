package org.main.reporting;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;
import org.main.billing.Item;
import org.main.db.DatabaseConnectionManager;

public class ReportingSystem {


    public List<StockReport> fetchAdditionalStockReports(int offset, int limit) {
        List<StockReport> stockReports = new ArrayList<>();
        String sql = "SELECT item_code, item_name, purchase_date, expiry_date, quantity FROM stock_reports LIMIT ? OFFSET ?";

        try (Connection connection = DatabaseConnectionManager.getInstance().getConnection();
             PreparedStatement statement = connection.prepareStatement(sql)) {
            statement.setInt(1, limit);
            statement.setInt(2, offset);
            ResultSet resultSet = statement.executeQuery();

            while (resultSet.next()) {
                StockReport stockReport = new StockReport(
                        resultSet.getString("item_code"),
                        resultSet.getString("item_name"),
                        resultSet.getString("purchase_date"),
                        resultSet.getString("expiry_date"),
                        resultSet.getInt("quantity")
                );
                stockReports.add(stockReport);
            }

        } catch (Exception e) {
            e.printStackTrace(); // Handle exceptions appropriately
        }
        return stockReports;
    }
    // a. Total sales for a given day
    public List<SaleReport> getTotalSales(String date) {
        List<SaleReport> sales = new ArrayList<>();
        String query = "SELECT bi.item_name, i.code, SUM(bi.quantity) AS total_quantity, SUM(bi.total_price) AS total_revenue " +
                "FROM bill_items bi " +
                "JOIN bills b ON bi.bill_id = b.id " +
                "JOIN items i ON i.name = bi.item_name " +
                "WHERE DATE(b.bill_date) = ? " +
                "GROUP BY bi.item_name, i.code";

        try (Connection connection = DatabaseConnectionManager.getInstance().getConnection();
             PreparedStatement statement = connection.prepareStatement(query)) {
            statement.setString(1, date);
            ResultSet resultSet = statement.executeQuery();
            while (resultSet.next()) {
                String itemName = resultSet.getString("item_name");
                String itemCode = resultSet.getString("code");
                int totalQuantity = resultSet.getInt("total_quantity");
                double totalRevenue = resultSet.getDouble("total_revenue");
                sales.add(new SaleReport(itemName, itemCode, totalQuantity, totalRevenue));
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return sales;
    }

    // b. Total items to be reshelved
    public List<Item> getItemsToReshelve() {
        List<Item> items = new ArrayList<>();
        String query = "SELECT code, name, total_quantity FROM items WHERE total_quantity > 0";

        try (Connection connection = DatabaseConnectionManager.getInstance().getConnection();
             PreparedStatement statement = connection.prepareStatement(query)) {
            ResultSet resultSet = statement.executeQuery();
            while (resultSet.next()) {
                String code = resultSet.getString("code");
                String name = resultSet.getString("name");
                int quantity = resultSet.getInt("total_quantity");
                items.add(new Item(code, name, quantity, 0)); // Price is irrelevant here
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return items;
    }

    // c. Reorder levels of stock
    public List<Item> getReorderItems() {
        List<Item> items = new ArrayList<>();
        String query = "SELECT code, name, total_quantity FROM items WHERE total_quantity < 50";

        try (Connection connection = DatabaseConnectionManager.getInstance().getConnection();
             PreparedStatement statement = connection.prepareStatement(query)) {
            ResultSet resultSet = statement.executeQuery();
            while (resultSet.next()) {
                String code = resultSet.getString("code");
                String name = resultSet.getString("name");
                int quantity = resultSet.getInt("total_quantity");
                items.add(new Item(code, name, quantity, 0)); // Price is irrelevant here
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return items;
    }

    // d. Stock report
    public List<StockReport> getStockReport() {
        List<StockReport> stockReports = new ArrayList<>();
        String query = "SELECT i.code, i.name, ib.purchase_date, ib.expiry_date, ib.quantity " +
                "FROM item_batches ib " +
                "JOIN items i ON ib.item_code = i.code " +
                "WHERE ib.quantity > 0 " +
                "ORDER BY i.code, ib.expiry_date ASC, ib.purchase_date ASC";

        try (Connection connection = DatabaseConnectionManager.getInstance().getConnection();
             PreparedStatement statement = connection.prepareStatement(query)) {
            ResultSet resultSet = statement.executeQuery();
            while (resultSet.next()) {
                String code = resultSet.getString("code");
                String name = resultSet.getString("name");
                String purchaseDate = resultSet.getString("purchase_date");
                String expiryDate = resultSet.getString("expiry_date");
                int quantity = resultSet.getInt("quantity");
                stockReports.add(new StockReport(code, name, purchaseDate, expiryDate, quantity));
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return stockReports;
    }

    // e. Bill report
    public List<BillReport> getBillReport() {
        List<BillReport> billReports = new ArrayList<>();
        String query = "SELECT b.id, b.total_amount, b.discount, b.cash_tendered, b.change_amount, b.bill_date, b.serial_number " +
                "FROM bills b " +
                "ORDER BY b.bill_date DESC";

        try (Connection connection = DatabaseConnectionManager.getInstance().getConnection();
             PreparedStatement statement = connection.prepareStatement(query)) {
            ResultSet resultSet = statement.executeQuery();
            while (resultSet.next()) {
                int billId = resultSet.getInt("id");
                double totalAmount = resultSet.getDouble("total_amount");
                double discount = resultSet.getDouble("discount");
                double cashTendered = resultSet.getDouble("cash_tendered");
                double changeAmount = resultSet.getDouble("change_amount");
                String billDate = resultSet.getString("bill_date");
                int serialNumber = resultSet.getInt("serial_number");
                billReports.add(new BillReport(billId, totalAmount, discount, cashTendered, changeAmount, billDate, serialNumber));
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return billReports;
    }
}
