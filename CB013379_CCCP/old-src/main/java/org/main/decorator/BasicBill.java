package org.main.decorator;

public class BasicBill extends Bill {
    public String getDescription() {
        return "Basic Bill";
    }

    public double getCost() {
        return 50.0;
    }
}
