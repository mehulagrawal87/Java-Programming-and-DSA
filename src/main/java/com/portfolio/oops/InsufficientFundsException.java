package com.portfolio.oops;

/**
 * Custom checked exception thrown when a withdrawal exceeds an account's permitted balance.
 */
public class InsufficientFundsException extends Exception {

    private final double requestedAmount;
    private final double availableLimit;

    public InsufficientFundsException(String message, double requestedAmount, double availableLimit) {
        super(message);
        this.requestedAmount = requestedAmount;
        this.availableLimit = availableLimit;
    }

    public double getRequestedAmount() {
        return requestedAmount;
    }

    public double getAvailableLimit() {
        return availableLimit;
    }
}
