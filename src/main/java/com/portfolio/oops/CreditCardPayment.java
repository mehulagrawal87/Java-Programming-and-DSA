package com.portfolio.oops;

/**
 * Credit card payment implementation demonstrating multiple interface implementation
 * ({@link PaymentProcessor} and {@link Auditable}).
 */
public class CreditCardPayment implements PaymentProcessor, Auditable {

    private static final double FEE_RATE = 0.025; // 2.5%

    private final String maskedCardNumber;
    private final String cardHolder;
    private double lastChargedAmount;

    public CreditCardPayment(String cardNumber, String cardHolder) {
        if (cardNumber == null) {
            throw new IllegalArgumentException("Card number must not be null.");
        }
        String digits = cardNumber.replaceAll("[\\s-]+", "");
        if (digits.length() < 12 || digits.length() > 19 || !digits.matches("\\d+")) {
            throw new IllegalArgumentException("Card number must contain 12 to 19 digits.");
        }
        if (cardHolder == null || cardHolder.isBlank()) {
            throw new IllegalArgumentException("Card holder name must not be blank.");
        }
        this.maskedCardNumber = "****-****-****-" + digits.substring(digits.length() - 4);
        this.cardHolder = cardHolder.trim();
    }

    @Override
    public PaymentReceipt processPayment(double amount) {
        if (!PaymentProcessor.isValidAmount(amount)) {
            throw new IllegalArgumentException("Payment amount must be positive.");
        }
        double fee = calculateFee(amount);
        double total = Math.round((amount + fee) * 100.0) / 100.0;
        this.lastChargedAmount = total;
        String summary = String.format("Charged $%.2f to %s (%s) [Fee: $%.2f]",
                total, maskedCardNumber, cardHolder, fee);
        return new PaymentReceipt(getChannelName(), amount, fee, total, summary);
    }

    @Override
    public String getChannelName() {
        return "Credit Card";
    }

    @Override
    public double calculateFee(double amount) {
        return Math.round(amount * FEE_RATE * 100.0) / 100.0;
    }

    @Override
    public String getAuditSummary() {
        return String.format("CreditCardPayment(%s, lastTotal=$%.2f)", maskedCardNumber, lastChargedAmount);
    }
}
