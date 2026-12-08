package org.howard.edu.lsp.finalexam.question1;

public class BankTransferPayment implements PaymentStrategy {

    /**
     * Processes a Bank Transfer payment.
     *
     * @param amount the payment amount
     * @return the Bank Transfer payment message
     */
    @Override
    public String pay(double amount) {
        return "Bank Transfer payment: $" + amount;
    }
}