package org.main.facade;

import org.main.billing.Item;
import org.main.db.DatabaseConnectionManager;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.List;

public class InventorySystem implements org.main.inventory.InventoryManager {

    @Override
    public void updateStock(List<Item> items) {
        for (Item item : items) {
            reduceStock(item.getCode(), item.getQuantity());
        }
    }

    @Override
    public void reduceStock(String itemCode, int quantity) {
        Connection connection = null;
        PreparedStatement updateBatchStatement = null;
        PreparedStatement selectBatchStatement = null;

        try {
            connection = DatabaseConnectionManager.getInstance().getConnection();
            String selectBatchSQL = "SELECT id, quantity FROM item_batches WHERE item_code = ? AND quantity > 0 ORDER BY expiry_date ASC, purchase_date ASC";
            selectBatchStatement = connection.prepareStatement(selectBatchSQL);
            selectBatchStatement.setString(1, itemCode);
            ResultSet resultSet = selectBatchStatement.executeQuery();

            while (resultSet.next() && quantity > 0) {
                int batchId = resultSet.getInt("id");
                int batchQuantity = resultSet.getInt("quantity");

                int quantityToDeduct = Math.min(batchQuantity, quantity);
                quantity -= quantityToDeduct;

                String updateBatchSQL = "UPDATE item_batches SET quantity = quantity - ? WHERE id = ?";
                updateBatchStatement = connection.prepareStatement(updateBatchSQL);
                updateBatchStatement.setInt(1, quantityToDeduct);
                updateBatchStatement.setInt(2, batchId);
                updateBatchStatement.executeUpdate();
            }

        } catch (SQLException e) {
            e.printStackTrace();
        } finally {
            try {
                if (updateBatchStatement != null) updateBatchStatement.close();
                if (selectBatchStatement != null) selectBatchStatement.close();
                if (connection != null && !connection.isClosed()) connection.close();
            } catch (SQLException e) {
                e.printStackTrace();
            }
        }
    }

    @Override
    public void addNewStock(String itemCode, int quantity, String purchaseDate, String expiryDate) {
        Connection connection = null;
        PreparedStatement insertBatchStatement = null;

        try {
            connection = DatabaseConnectionManager.getInstance().getConnection();

            // Check if the item code exists in the items table
            String checkItemSQL = "SELECT COUNT(*) FROM items WHERE code = ?";
            PreparedStatement checkItemStatement = connection.prepareStatement(checkItemSQL);
            checkItemStatement.setString(1, itemCode);
            ResultSet resultSet = checkItemStatement.executeQuery();
            if (resultSet.next() && resultSet.getInt(1) == 0) {
                System.out.println("Item code does not exist in the database.");
                return;
            }

            String insertBatchSQL = "INSERT INTO item_batches (item_code, purchase_date, expiry_date, quantity) VALUES (?, ?, ?, ?)";
            insertBatchStatement = connection.prepareStatement(insertBatchSQL);
            insertBatchStatement.setString(1, itemCode);
            insertBatchStatement.setString(2, purchaseDate);
            insertBatchStatement.setString(3, expiryDate);
            insertBatchStatement.setInt(4, quantity);
            insertBatchStatement.executeUpdate();

            String updateItemSQL = "UPDATE items SET total_quantity = total_quantity + ? WHERE code = ?";
            PreparedStatement updateItemStatement = connection.prepareStatement(updateItemSQL);
            updateItemStatement.setInt(1, quantity);
            updateItemStatement.setString(2, itemCode);
            updateItemStatement.executeUpdate();

        } catch (SQLException e) {
            e.printStackTrace();
        } finally {
            try {
                if (insertBatchStatement != null) insertBatchStatement.close();
                if (connection != null && !connection.isClosed()) connection.close();
            } catch (SQLException e) {
                e.printStackTrace();
            }
        }
    }
}
