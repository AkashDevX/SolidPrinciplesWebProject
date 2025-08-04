package org.main.command;

import org.main.billing.Bill;

public class ProcessPaymentCommand implements Command {
    private Bill bill;
    private double payment;

    public ProcessPaymentCommand(Bill bill, double payment) {
        this.bill = bill;
        this.payment = payment;
    }

    public void execute() {
        bill.processPayment(payment); // Ensure this method exists in the Bill class or its subclass
    }
}
