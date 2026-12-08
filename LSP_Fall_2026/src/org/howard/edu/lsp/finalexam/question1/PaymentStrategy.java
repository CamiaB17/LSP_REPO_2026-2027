package org.howard.edu.lsp.finalexam.question1;

public interface PaymentStrategy {

    /**
     * Processes a payment using this strategy's payment method.
     *
     * @param amount the payment amount (no validation is performed)
     * @return the payment confirmation message
     */
    String pay(double amount);
}