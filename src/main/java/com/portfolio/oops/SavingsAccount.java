package com.portfolio.oops;

/**
 * Concrete subclass demonstrating Inheritance, {@code super()} constructor chaining,
 * and Method Overriding for interest calculation and minimum-balance withdrawals.
 */
public class SavingsAccount extends BankAccount {

    public static final double DEFAULT_INTEREST_RATE = 0.045; // 4.5%
    public static final double DEFAULT_MINIMUM_BALANCE = 100.0;

    private final double interestRate;
    private final double minimumBalance;

    public SavingsAccount(String accountNumber, String accountHolder, double initialBalance) {
        this(accountNumber, accountHolder, initialBalance, DEFAULT_INTEREST_RATE, DEFAULT_MINIMUM_BALANCE);
    }

    public SavingsAccount(
            String accountNumber,
            String accountHolder,
            double initialBalance,
            double interestRate,
            double minimumBalance) {
        super(accountNumber, accountHolder, initialBalance);
        if (interestRate < 0 || minimumBalance < 0) {
            throw new IllegalArgumentException("Interest rate and minimum balance must be non-negative.");
        }
        if (initialBalance < minimumBalance) {
            throw new IllegalArgumentException(
                    String.format("Initial balance ($%.2f) must meet minimum balance ($%.2f).",
                            initialBalance, minimumBalance));
        }
        this.interestRate = interestRate;
        this.minimumBalance = minimumBalance;
    }

    @Override
    public void withdraw(double amount) throws InsufficientFundsException {
        if (amount <= 0) {
            throw new IllegalArgumentException("Withdrawal amount must be positive.");
        }
        double maxWithdrawable = getBalance() - minimumBalance;
        if (amount > maxWithdrawable) {
            throw new InsufficientFundsException(
                    String.format("Withdrawal of $%.2f violates minimum balance of $%.2f (max withdrawable: $%.2f).",
                            amount, minimumBalance, Math.max(0.0, maxWithdrawable)),
                    amount,
                    Math.max(0.0, maxWithdrawable));
        }
        debit(amount, "Savings withdrawal");
    }

    @Override
    public double calculateInterest() {
        return Math.round(getBalance() * interestRate * 100.0) / 100.0;
    }

    @Override
    public String getAccountType() {
        return "Savings Account";
    }

    public double getInterestRate() {
        return interestRate;
    }

    public double getMinimumBalance() {
        return minimumBalance;
    }
}
