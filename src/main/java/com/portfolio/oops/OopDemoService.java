package com.portfolio.oops;

import java.util.ArrayList;
import java.util.Collections;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

/**
 * Coordinates interactive OOP demonstrations using polymorphism across
 * {@link BankAccount} subclasses and {@link PaymentProcessor} implementations.
 */
public class OopDemoService {

    private final Map<String, BankAccount> accounts = new LinkedHashMap<>();

    public OopDemoService() {
        // Seed sample accounts so users can test immediately or add their own
        registerAccount(new SavingsAccount("SAV-1001", "Alice Johnson", 1500.00));
        registerAccount(new CheckingAccount("CHK-2001", "Bob Smith", 800.00));
    }

    public void registerAccount(BankAccount account) {
        if (account == null) {
            throw new IllegalArgumentException("Account must not be null.");
        }
        if (accounts.containsKey(account.getAccountNumber())) {
            throw new IllegalArgumentException("Account number already exists: " + account.getAccountNumber());
        }
        accounts.put(account.getAccountNumber(), account);
    }

    public BankAccount findAccount(String accountNumber) {
        if (accountNumber == null) {
            return null;
        }
        return accounts.get(accountNumber.trim());
    }

    public List<BankAccount> getAllAccounts() {
        return Collections.unmodifiableList(new ArrayList<>(accounts.values()));
    }

    /**
     * Demonstrates runtime polymorphism by applying interest across mixed
     * {@link BankAccount} subtype instances via their shared base reference.
     *
     * @return map of account number to interest credited
     */
    public Map<String, Double> applyInterestToAllAccounts() {
        Map<String, Double> credited = new LinkedHashMap<>();
        for (BankAccount account : accounts.values()) {
            credited.put(account.getAccountNumber(), account.applyInterest());
        }
        return credited;
    }

    /**
     * Demonstrates interface polymorphism by processing the same payment amount
     * through multiple {@link PaymentProcessor} implementations.
     */
    public List<PaymentProcessor.PaymentReceipt> simulatePolymorphicPayments(
            List<PaymentProcessor> processors, double amount) {
        if (processors == null || processors.isEmpty()) {
            throw new IllegalArgumentException("Processors list must not be empty.");
        }
        List<PaymentProcessor.PaymentReceipt> receipts = new ArrayList<>();
        for (PaymentProcessor processor : processors) {
            receipts.add(processor.processPayment(amount));
        }
        return receipts;
    }
}
