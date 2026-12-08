package org.howard.edu.lsp.finalexam.question1;

public class CreditCardPayment implements PaymentStrategy {

    /**
     * Processes a Credit Card payment.
     *
     * @param amount the payment amount
     * @return the Credit Card payment message
     */
    @Override
    public String pay(double amount) {
        return "Credit Card payment: $" + amount;
    }
}