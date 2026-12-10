package com.portfolio.oops;

/**
 * Concrete subclass demonstrating Inheritance and Method Overriding with
 * configurable overdraft protection.
 */
public class CheckingAccount extends BankAccount {

    public static final double DEFAULT_OVERDRAFT_LIMIT = 500.0;

    private final double overdraftLimit;

    public CheckingAccount(String accountNumber, String accountHolder) {
        this(accountNumber, accountHolder, 0.0, DEFAULT_OVERDRAFT_LIMIT);
    }

    public CheckingAccount(String accountNumber, String accountHolder, double initialBalance) {
        this(accountNumber, accountHolder, initialBalance, DEFAULT_OVERDRAFT_LIMIT);
    }

    public CheckingAccount(
            String accountNumber,
            String accountHolder,
            double initialBalance,
            double overdraftLimit) {
        super(accountNumber, accountHolder, initialBalance);
        if (overdraftLimit < 0) {
            throw new IllegalArgumentException("Overdraft limit cannot be negative.");
        }
        this.overdraftLimit = overdraftLimit;
    }

    @Override
    public void withdraw(double amount) throws InsufficientFundsException {
        if (amount <= 0) {
            throw new IllegalArgumentException("Withdrawal amount must be positive.");
        }
        double available = getBalance() + overdraftLimit;
        if (amount > available) {
            throw new InsufficientFundsException(
                    String.format("Withdrawal of $%.2f exceeds balance + overdraft limit ($%.2f).",
                            amount, available),
                    amount,
                    available);
        }
        debit(amount, "Checking withdrawal");
    }

    @Override
    public double calculateInterest() {
        return 0.0;
    }

    @Override
    public String getAccountType() {
        return "Checking Account";
    }

    public double getOverdraftLimit() {
        return overdraftLimit;
    }
}
