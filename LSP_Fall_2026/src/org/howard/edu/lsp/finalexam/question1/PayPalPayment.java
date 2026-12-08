package org.howard.edu.lsp.finalexam.question1;

public class PayPalPayment implements PaymentStrategy {

    /**
     * Processes a PayPal payment.
     *
     * @param amount the payment amount
     * @return the PayPal payment message
     */
    @Override
    public String pay(double amount) {
        return "PayPal payment: $" + amount;
    }
}
