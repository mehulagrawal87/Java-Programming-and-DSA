package com.portfolio.oops;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/**
 * Abstract base class representing a real-world bank account.
 * Demonstrates Encapsulation (private fields and controlled state mutation),
 * Abstraction (abstract methods), Constructor Chaining ({@code this(...)}),
 * and Method Overloading ({@code deposit}).
 */
public abstract class BankAccount implements Auditable {

    private final String accountNumber;
    private String accountHolder;
    private double balance;
    private final List<String> transactionHistory;

    /**
     * Convenience constructor demonstrating constructor chaining with zero initial balance.
     */
    protected BankAccount(String accountNumber, String accountHolder) {
        this(accountNumber, accountHolder, 0.0);
    }

    /**
     * Primary constructor initializing and validating account attributes.
     */
    protected BankAccount(String accountNumber, String accountHolder, double initialBalance) {
        if (accountNumber == null || accountNumber.isBlank()) {
            throw new IllegalArgumentException("Account number must not be blank.");
        }
        if (accountHolder == null || accountHolder.isBlank()) {
            throw new IllegalArgumentException("Account holder name must not be blank.");
        }
        if (initialBalance < 0) {
            throw new IllegalArgumentException("Initial balance cannot be negative.");
        }
        this.accountNumber = accountNumber.trim();
        this.accountHolder = accountHolder.trim();
        this.balance = initialBalance;
        this.transactionHistory = new ArrayList<>();
        recordTransaction(String.format("Account opened with initial balance $%.2f", initialBalance));
    }

    /**
     * Deposits money into the account.
     */
    public void deposit(double amount) {
        deposit(amount, "Standard deposit");
    }

    /**
     * Overloaded deposit method accepting an explicit transaction note.
     */
    public void deposit(double amount, String note) {
        if (amount <= 0) {
            throw new IllegalArgumentException("Deposit amount must be positive.");
        }
        balance += amount;
        String label = (note == null || note.isBlank()) ? "Deposit" : note.trim();
        recordTransaction(String.format("+ $%.2f (%s) | New balance: $%.2f", amount, label, balance));
    }

    /**
     * Withdraws funds from the account; subclasses override this to enforce
     * account-specific rules (minimum balance vs overdraft).
     */
    public abstract void withdraw(double amount) throws InsufficientFundsException;

    /**
     * Calculates periodic interest according to the concrete account type.
     */
    public abstract double calculateInterest();

    /**
     * Returns the human-readable account type name.
     */
    public abstract String getAccountType();

    /**
     * Applies calculated interest as a credit if positive.
     *
     * @return interest credited
     */
    public double applyInterest() {
        double interest = calculateInterest();
        if (interest > 0) {
            balance += interest;
            recordTransaction(String.format("+ $%.2f (Interest credited) | New balance: $%.2f", interest, balance));
        }
        return interest;
    }

    protected void debit(double amount, String note) {
        balance -= amount;
        recordTransaction(String.format("- $%.2f (%s) | New balance: $%.2f", amount, note, balance));
    }

    protected void recordTransaction(String entry) {
        transactionHistory.add(entry);
    }

    public String getAccountNumber() {
        return accountNumber;
    }

    public String getAccountHolder() {
        return accountHolder;
    }

    public void setAccountHolder(String accountHolder) {
        if (accountHolder == null || accountHolder.isBlank()) {
            throw new IllegalArgumentException("Account holder name must not be blank.");
        }
        this.accountHolder = accountHolder.trim();
    }

    public double getBalance() {
        return balance;
    }

    /**
     * Returns an unmodifiable view to preserve encapsulation of internal history.
     */
    public List<String> getTransactionHistory() {
        return Collections.unmodifiableList(transactionHistory);
    }

    @Override
    public String getAuditSummary() {
        return String.format("%s [%s] Holder=%s Balance=$%.2f",
                getAccountType(), accountNumber, accountHolder, balance);
    }

    @Override
    public String toString() {
        return String.format("%s #%s (%s) - Balance: $%.2f",
                getAccountType(), accountNumber, accountHolder, balance);
    }
}
