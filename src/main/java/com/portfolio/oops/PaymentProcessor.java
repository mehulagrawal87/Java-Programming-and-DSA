package com.portfolio.oops;

/**
 * Interface defining a contract for polymorphic payment processing channels.
 * Includes a Java {@code record} return type, {@code static} validation method,
 * and {@code default} helper method.
 */
public interface PaymentProcessor {

    /**
     * Immutable payment transaction receipt.
     */
    record PaymentReceipt(String channel, double amount, double fee, double totalCharged, String summary) {
    }

    PaymentReceipt processPayment(double amount);

    String getChannelName();

    double calculateFee(double amount);

    static boolean isValidAmount(double amount) {
        return Double.isFinite(amount) && amount > 0;
    }

    default String describeChannel() {
        return getChannelName() + " (Ready for polymorphic dispatch)";
    }
}
