package org.main.reporting;

public class BillReport {
    private int billId;
    private double totalAmount;
    private double discount;
    private double cashTendered;
    private double changeAmount;
    private String billDate;
    private int serialNumber;

    public BillReport(int billId, double totalAmount, double discount, double cashTendered, double changeAmount, String billDate, int serialNumber) {
        this.billId = billId;
        this.totalAmount = totalAmount;
        this.discount = discount;
        this.cashTendered = cashTendered;
        this.changeAmount = changeAmount;
        this.billDate = billDate;
        this.serialNumber = serialNumber;
    }

    // Getters and toString() method for display
    public int getBillId() { return billId; }
    public double getTotalAmount() { return totalAmount; }
    public double getDiscount() { return discount; }
    public double getCashTendered() { return cashTendered; }
    public double getChangeAmount() { return changeAmount; }
    public String getBillDate() { return billDate; }
    public int getSerialNumber() { return serialNumber; }

    @Override
    public String toString() {
        return "Bill ID: " + billId + ", Total Amount: " + totalAmount + ", Discount: " + discount + ", Cash Tendered: " + cashTendered + ", Change Amount: " + changeAmount + ", Bill Date: " + billDate + ", Serial Number: " + serialNumber;
    }
}