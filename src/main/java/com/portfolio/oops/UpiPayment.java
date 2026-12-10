package com.portfolio.oops;

/**
 * UPI instant payment implementation demonstrating interface polymorphism with zero fee.
 */
public class UpiPayment implements PaymentProcessor, Auditable {

    private final String upiId;
    private double lastChargedAmount;

    public UpiPayment(String upiId) {
        if (upiId == null || !upiId.trim().matches("^[\\w.-]+@[\\w.-]+$")) {
            throw new IllegalArgumentException("Invalid UPI ID format (expected format like user@bank).");
        }
        this.upiId = upiId.trim();
    }

    @Override
    public PaymentReceipt processPayment(double amount) {
        if (!PaymentProcessor.isValidAmount(amount)) {
            throw new IllegalArgumentException("Payment amount must be positive.");
        }
        double fee = calculateFee(amount);
        double total = Math.round((amount + fee) * 100.0) / 100.0;
        this.lastChargedAmount = total;
        String summary = String.format("Transferred $%.2f via UPI (%s) [Zero fee]", total, upiId);
        return new PaymentReceipt(getChannelName(), amount, fee, total, summary);
    }

    @Override
    public String getChannelName() {
        return "UPI Instant Pay";
    }

    @Override
    public double calculateFee(double amount) {
        return 0.0;
    }

    @Override
    public String getAuditSummary() {
        return String.format("UpiPayment(%s, lastTotal=$%.2f)", upiId, lastChargedAmount);
    }
}
