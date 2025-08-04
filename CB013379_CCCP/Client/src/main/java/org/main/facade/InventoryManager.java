package org.main.facade;

import org.main.billing.Item;

import java.util.List;

public interface InventoryManager {
    void updateStock(List<Item> items);
    void reduceStock(String itemCode, int quantity);
    void addNewStock(String itemCode,String itemName,double itemPrice, int quantity, String purchaseDate, String expiryDate); // Add this line
}
