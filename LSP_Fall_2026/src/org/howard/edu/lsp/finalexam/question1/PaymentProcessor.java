package org.howard.edu.lsp.finalexam.question1;

import java.util.HashMap;
import java.util.Locale;
import java.util.Map;


public class PaymentProcessor {

    private final Map<String, PaymentStrategy> strategies = new HashMap<>();
    private PaymentStrategy currentStrategy;

    /**
     * Creates a processor with the supported payment types registered.
     * No payment type is selected initially.
     */
    public PaymentProcessor() {
        strategies.put("CREDIT", new CreditCardPayment());
        strategies.put("PAYPAL", new PayPalPayment());
        strategies.put("BANK", new BankTransferPayment());
    }

    /**
     * Selects the payment type (case-insensitive) used by later payments.
     *
     * @param paymentType "CREDIT", "PAYPAL", or "BANK" in any letter case
     * @throws IllegalArgumentException with message "Unsupported payment type"
     *                                  if the type is null or not supported
     */
    public void setPaymentType(String paymentType) {
        PaymentStrategy strategy = (paymentType == null)
                ? null
                : strategies.get(paymentType.toUpperCase(Locale.ROOT));
        if (strategy == null) {
            throw new IllegalArgumentException("Unsupported payment type");
        }
        this.currentStrategy = strategy;
    }

    /**
     * Processes a payment using the selected payment type.
     *
     * @param amount the payment amount (zero and negative values are allowed)
     * @return the payment confirmation message
     * @throws IllegalStateException if no payment type has been selected
     */
    public String processPayment(double amount) {
        if (currentStrategy == null) {
            throw new IllegalStateException("No payment type selected");
        }
        return currentStrategy.pay(amount);
    }
}