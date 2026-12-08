package org.howard.edu.lsp.finalexam.question1;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

/**
 * JUnit 5 tests for {@link PaymentProcessor}.
 */
public class PaymentProcessorTest {
    private PaymentProcessor processor;

    @BeforeEach
    void setUp() {
        processor = new PaymentProcessor();
    }

    /** Verifies a Credit Card payment of $100.0 returns the expected message. */
    @Test
    void testCreditCardPayment() {
        processor.setPaymentType("CREDIT");
        assertEquals("Credit Card payment: $100.0", processor.processPayment(100.0));
    }

    /** Verifies a PayPal payment of $50.5 returns the expected message. */
    @Test
    void testPayPalPayment() {
        processor.setPaymentType("PAYPAL");
        assertEquals("PayPal payment: $50.5", processor.processPayment(50.5));
    }

    /** Verifies a Bank Transfer payment of $250.0 returns the expected message. */
    @Test
    void testBankTransferPayment() {
        processor.setPaymentType("BANK");
        assertEquals("Bank Transfer payment: $250.0", processor.processPayment(250.0));
    }

    /** Verifies one instance can switch Credit Card -> PayPal -> Bank at runtime. */
    @Test
    void testSwitchingPaymentTypes() {
        processor.setPaymentType("CREDIT");
        assertEquals("Credit Card payment: $100.0", processor.processPayment(100.0));
        processor.setPaymentType("PAYPAL");
        assertEquals("PayPal payment: $100.0", processor.processPayment(100.0));
        processor.setPaymentType("BANK");
        assertEquals("Bank Transfer payment: $100.0", processor.processPayment(100.0));
    }

    /** Verifies a previously selected payment type can be selected again. */
    @Test
    void testSwitchBackToOriginalPaymentType() {
        processor.setPaymentType("CREDIT");
        assertEquals("Credit Card payment: $200.0", processor.processPayment(200.0));
        processor.setPaymentType("PAYPAL");
        assertEquals("PayPal payment: $200.0", processor.processPayment(200.0));
        processor.setPaymentType("CREDIT");
        assertEquals("Credit Card payment: $200.0", processor.processPayment(200.0));
    }

    /** Verifies original behavior is preserved for zero and negative amounts. */
    @Test
    void testZeroAndNegativeAmounts() {
        processor.setPaymentType("CREDIT");
        assertEquals("Credit Card payment: $0.0", processor.processPayment(0.0));
        processor.setPaymentType("PAYPAL");
        assertEquals("PayPal payment: $-10.0", processor.processPayment(-10.0));
    }

    /** Verifies payment type names are case-insensitive. */
    @Test
    void testCaseInsensitivePaymentType() {
        processor.setPaymentType("credit");
        assertEquals("Credit Card payment: $100.0", processor.processPayment(100.0));
    }

    /** Verifies an unsupported type throws IllegalArgumentException with the required message. */
    @Test
    void testUnsupportedPaymentType() {
        IllegalArgumentException ex = assertThrows(IllegalArgumentException.class,
                () -> processor.setPaymentType("BITCOIN"));
        assertEquals("Unsupported payment type", ex.getMessage());
    }

    /** Verifies processing before selecting a type throws IllegalStateException. */
    @Test
    void testPaymentWithoutSelectingType() {
        assertThrows(IllegalStateException.class, () -> processor.processPayment(100.0));
    }
}