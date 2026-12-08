# Question 1 – Answers

## Part C – Design Explanation and Justification

### A. Pattern Identification
The refactored implementation uses the **Strategy pattern**.

- **Strategy interface:** `PaymentStrategy` declares `pay(double amount)`.
- **Concrete strategies:** `CreditCardPayment`, `PayPalPayment`, and `BankTransferPayment` each implement `PaymentStrategy` and encapsulate one payment method's behavior.
- **Context:** `PaymentProcessor` holds a `currentStrategy` field. `setPaymentType()` chooses the strategy and `processPayment()` delegates to it with `currentStrategy.pay(amount)`.

### B. Design Justification
The original `processPayment(String, double)` used an if/else chain to choose behavior, so every new payment method meant editing that method. Strategy fits because the behavior varies by payment method while the surrounding workflow stays the same, and the client must be able to change behavior at runtime.

Improvements over the original:
- **No conditional logic in `processPayment()`:** it only checks that a strategy is selected and then calls `currentStrategy.pay(amount)`.
- **Independent encapsulation:** each payment method lives in its own class, so changing PayPal cannot break Credit Card or Bank Transfer.
- **Runtime switching:** `setPaymentType()` replaces `currentStrategy` on the same `PaymentProcessor` instance, so no new processor is created.
- **Behavior preserved:** each strategy returns the exact original message, and no amount validation was added, so zero and negative amounts behave as before.
- **Open/Closed Principle:** `PaymentProcessor` depends on the `PaymentStrategy` abstraction, not on concrete payment classes' logic.

## Part D – Requirements Evolution (Apple Pay and Google Pay)

**Classes to add (no existing strategy changes):**
- `ApplePayPayment implements PaymentStrategy`, whose `pay(double amount)` returns `"Apple Pay payment: $" + amount`.
- `GooglePayPayment implements PaymentStrategy`, whose `pay(double amount)` returns `"Google Pay payment: $" + amount`.

**Class to modify:**
- `PaymentProcessor`: in the constructor, register the new strategies in the `strategies` map, e.g. `strategies.put("APPLEPAY", new ApplePayPayment());` and `strategies.put("GOOGLEPAY", new GooglePayPayment());`. This is the only place the type-name-to-strategy mapping is defined.

**Unchanged:**
- The `PaymentStrategy` interface, `CreditCardPayment`, `PayPalPayment`, `BankTransferPayment`, and the `processPayment()` and `setPaymentType()` method bodies. `setPaymentType()` looks names up in the map, so it supports the new types automatically, and `processPayment()` still just delegates.

**Tests:** add test methods for the two new types to `PaymentProcessorTest`.