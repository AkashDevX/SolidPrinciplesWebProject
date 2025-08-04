package org.main.db;

import org.main.billing.Item;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.List;

public class ItemDAO {
    public Item getItemByCode(String code) {
        String query = "SELECT * FROM items WHERE code = ?";
        try (Connection connection = DatabaseConnectionManager.getInstance().getConnection();
             PreparedStatement preparedStatement = connection.prepareStatement(query)) {
            preparedStatement.setString(1, code);
            ResultSet resultSet = preparedStatement.executeQuery();
            if (resultSet.next()) {
                String name = resultSet.getString("name");
                int totalQuantity = resultSet.getInt("total_quantity");
                double price = resultSet.getDouble("price");
                return new Item(code, name, totalQuantity, price);
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return null;
    }

    public void updateItemQuantity(String code, int quantity) {
        String updateQuery = "UPDATE items SET total_quantity = total_quantity - ? WHERE code = ?";
        try (Connection connection = DatabaseConnectionManager.getInstance().getConnection();
             PreparedStatement preparedStatement = connection.prepareStatement(updateQuery)) {
            preparedStatement.setInt(1, quantity);
            preparedStatement.setString(2, code);
            preparedStatement.executeUpdate();
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }

    public void updateItemQuantities(List<Item> items) {
        for (Item item : items) {
            updateItemQuantity(item.getCode(), item.getQuantity());
        }
    }
}
