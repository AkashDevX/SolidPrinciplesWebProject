package org.main.mvc;

public class ItemView {
    public void printItemDetails(String itemName, String itemCode, int itemQuantity, double itemPrice) {
        System.out.println("Item: ");
        System.out.println("Name: " + itemName);
        System.out.println("Code: " + itemCode);
        System.out.println("Quantity: " + itemQuantity);
        System.out.println("Price: " + itemPrice);
    }
}
