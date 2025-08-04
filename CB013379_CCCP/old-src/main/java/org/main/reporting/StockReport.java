package org.main.reporting;

public class StockReport {
    private String itemCode;
    private String itemName;
    private String purchaseDate;
    private String expiryDate;
    private int quantity;

    public StockReport(String itemCode, String itemName, String purchaseDate, String expiryDate, int quantity) {
        this.itemCode = itemCode;
        this.itemName = itemName;
        this.purchaseDate = purchaseDate;
        this.expiryDate = expiryDate;
        this.quantity = quantity;
    }

    // Getters and toString() method for display
    public String getItemCode() { return itemCode; }
    public String getItemName() { return itemName; }
    public String getPurchaseDate() { return purchaseDate; }
    public String getExpiryDate() { return expiryDate; }
    public int getQuantity() { return quantity; }

    @Override
    public String toString() {
        return "Item: " + itemName + " (Code: " + itemCode + "), Purchase Date: " + purchaseDate + ", Expiry Date: " + expiryDate + ", Quantity: " + quantity;
    }
}