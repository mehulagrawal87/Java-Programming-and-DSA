package com.portfolio.oops;

/**
 * Bank transfer payment implementation demonstrating flat-fee calculation and polymorphism.
 */
public class BankTransferPayment implements PaymentProcessor, Auditable {

    private static final double FLAT_FEE = 2.00;

    private final String ibanOrAccountRef;
    private double lastChargedAmount;

    public BankTransferPayment(String ibanOrAccountRef) {
        if (ibanOrAccountRef == null || ibanOrAccountRef.isBlank()) {
            throw new IllegalArgumentException("Bank transfer reference must not be blank.");
        }
        this.ibanOrAccountRef = ibanOrAccountRef.trim();
    }

    @Override
    public PaymentReceipt processPayment(double amount) {
        if (!PaymentProcessor.isValidAmount(amount)) {
            throw new IllegalArgumentException("Payment amount must be positive.");
        }
        double fee = calculateFee(amount);
        double total = Math.round((amount + fee) * 100.0) / 100.0;
        this.lastChargedAmount = total;
        String summary = String.format("Settled $%.2f via Bank Transfer (%s) [Flat fee: $%.2f]",
                total, ibanOrAccountRef, fee);
        return new PaymentReceipt(getChannelName(), amount, fee, total, summary);
    }

    @Override
    public String getChannelName() {
        return "Bank Transfer";
    }

    @Override
    public double calculateFee(double amount) {
        return FLAT_FEE;
    }

    @Override
    public String getAuditSummary() {
        return String.format("BankTransferPayment(%s, lastTotal=$%.2f)", ibanOrAccountRef, lastChargedAmount);
    }
}
