package org.main.billing;

public class BillFactory {
    public static Bill createBill(String billType) {
        if (billType.equals("regular")) {
            return new RegularBill();
        } else if (billType.equals("discounted")) {
            return new DiscountedBill();
        }
        return null;
    }
}
