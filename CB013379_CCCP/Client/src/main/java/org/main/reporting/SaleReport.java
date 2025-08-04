package org.main.reporting;

public class SaleReport {
    private String itemName;
    private String itemCode;
    private int totalQuantity;
    private double totalRevenue;

    public SaleReport(String itemName, String itemCode, int totalQuantity, double totalRevenue) {
        this.itemName = itemName;
        this.itemCode = itemCode;
        this.totalQuantity = totalQuantity;
        this.totalRevenue = totalRevenue;
    }

    // Getters and toString() method for display
    public String getItemName() { return itemName; }
    public String getItemCode() { return itemCode; }
    public int getTotalQuantity() { return totalQuantity; }
    public double getTotalRevenue() { return totalRevenue; }

    @Override
    public String toString() {
        return "Item: " + itemName + " (Code: " + itemCode + "), Quantity: " + totalQuantity + ", Revenue: " + totalRevenue;
    }
}