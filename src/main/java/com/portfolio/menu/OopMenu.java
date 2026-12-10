package com.portfolio.menu;

import com.portfolio.oops.BankAccount;
import com.portfolio.oops.BankTransferPayment;
import com.portfolio.oops.CheckingAccount;
import com.portfolio.oops.CreditCardPayment;
import com.portfolio.oops.InsufficientFundsException;
import com.portfolio.oops.OopDemoService;
import com.portfolio.oops.PaymentProcessor;
import com.portfolio.oops.SavingsAccount;
import com.portfolio.oops.UpiPayment;
import com.portfolio.utilities.ConsolePrinter;
import com.portfolio.utilities.InputReader;

import java.util.List;
import java.util.Map;

/**
 * Interactive menu demonstrating Classes, Encapsulation, Inheritance,
 * Polymorphism, Abstraction, Interfaces, Constructors, Overloading & Overriding.
 */
public class OopMenu implements MenuHandler {

    private final OopDemoService service = new OopDemoService();

    @Override
    public String getTitle() {
        return "OOP Demonstrations";
    }

    @Override
    public void handle(InputReader input) {
        while (true) {
            ConsolePrinter.printMenu(
                    "OBJECT-ORIENTED PROGRAMMING (BANKING & PAYMENTS)",
                    "List All Accounts & Inspect Encapsulation/Audit",
                    "Create Savings or Checking Account (Constructors & Inheritance)",
                    "Deposit Funds (Method Overloading Demo)",
                    "Withdraw Funds (Method Overriding & Custom Exception)",
                    "Apply Interest Polymorphically Across All Accounts",
                    "Process Payment via Polymorphic Interfaces",
                    "View OOP Principle Breakdown"
            );
            int choice = input.readIntInRange("Select an option: ", 0, 7);
            switch (choice) {
                case 0 -> {
                    return;
                }
                case 1 -> listAccounts();
                case 2 -> createAccount(input);
                case 3 -> depositToAccount(input);
                case 4 -> withdrawFromAccount(input);
                case 5 -> applyInterestPolymorphically();
                case 6 -> processPolymorphicPayment(input);
                case 7 -> printOopGuide();
            }
            input.pressEnterToContinue();
        }
    }

    private void listAccounts() {
        ConsolePrinter.printSubHeader("Registered Bank Accounts");
        for (BankAccount acc : service.getAllAccounts()) {
            System.out.println("  * " + acc);
            System.out.println("    " + acc.formatAuditEntry("INSPECT"));
            List<String> history = acc.getTransactionHistory();
            System.out.println("    Latest activity: " + history.get(history.size() - 1));
        }
    }

    private void createAccount(InputReader input) {
        ConsolePrinter.printSubHeader("Create New Account");
        System.out.println("  1. Savings Account (4.5% interest, $100 minimum balance)");
        System.out.println("  2. Checking Account ($500 overdraft limit, 0% interest)");
        int type = input.readIntInRange("Account type (1-2): ", 1, 2);

        String accNum = input.readNonEmptyString("Account number (e.g., SAV-1002): ");
        String holder = input.readNonEmptyString("Account holder name: ");
        double initial = input.readDouble("Initial deposit amount: ");

        try {
            BankAccount account = (type == 1)
                    ? new SavingsAccount(accNum, holder, initial)
                    : new CheckingAccount(accNum, holder, initial);
            service.registerAccount(account);
            ConsolePrinter.printSuccess("Created: " + account);
        } catch (IllegalArgumentException ex) {
            ConsolePrinter.printError(ex.getMessage());
        }
    }

    private void depositToAccount(InputReader input) {
        BankAccount account = promptAccount(input);
        if (account == null) {
            return;
        }
        double amount = input.readPositiveDouble("Deposit amount: ");
        boolean addNote = input.readYesNo("Include custom transaction note (tests overloaded deposit)? (y/n): ");
        try {
            if (addNote) {
                String note = input.readNonEmptyString("Transaction note: ");
                account.deposit(amount, note);
            } else {
                account.deposit(amount);
            }
            ConsolePrinter.printSuccess("Updated: " + account);
        } catch (IllegalArgumentException ex) {
            ConsolePrinter.printError(ex.getMessage());
        }
    }

    private void withdrawFromAccount(InputReader input) {
        BankAccount account = promptAccount(input);
        if (account == null) {
            return;
        }
        double amount = input.readPositiveDouble("Withdrawal amount: ");
        try {
            account.withdraw(amount);
            ConsolePrinter.printSuccess("Withdrawal approved. Updated: " + account);
        } catch (InsufficientFundsException ex) {
            ConsolePrinter.printError(ex.getMessage());
            ConsolePrinter.printInfo(String.format("Requested: $%.2f, Available limit: $%.2f",
                    ex.getRequestedAmount(), ex.getAvailableLimit()));
        } catch (IllegalArgumentException ex) {
            ConsolePrinter.printError(ex.getMessage());
        }
    }

    private void applyInterestPolymorphically() {
        ConsolePrinter.printSubHeader("Runtime Polymorphism: BankAccount.applyInterest()");
        Map<String, Double> results = service.applyInterestToAllAccounts();
        for (Map.Entry<String, Double> entry : results.entrySet()) {
            BankAccount acc = service.findAccount(entry.getKey());
            System.out.printf("  %-10s (%-16s) -> Interest credited: $%.2f | New balance: $%.2f%n",
                    acc.getAccountNumber(), acc.getAccountType(), entry.getValue(), acc.getBalance());
        }
    }

    private void processPolymorphicPayment(InputReader input) {
        ConsolePrinter.printSubHeader("Interface Polymorphism: PaymentProcessor");
        double amount = input.readPositiveDouble("Enter payment amount to compare across channels: ");
        String cardNum = input.readNonEmptyString("Enter 16-digit test card number (e.g., 4111111111114242): ");
        String holder = input.readNonEmptyString("Card holder name: ");
        String upiId = input.readNonEmptyString("Enter UPI ID (e.g., alex@okbank): ");
        String bankRef = input.readNonEmptyString("Enter bank transfer reference (e.g., IBAN-8890): ");

        try {
            List<PaymentProcessor> processors = List.of(
                    new CreditCardPayment(cardNum, holder),
                    new UpiPayment(upiId),
                    new BankTransferPayment(bankRef)
            );
            List<PaymentProcessor.PaymentReceipt> receipts = service.simulatePolymorphicPayments(processors, amount);
            System.out.println("\n  Processed Receipts:");
            for (PaymentProcessor.PaymentReceipt receipt : receipts) {
                System.out.println("    -> " + receipt.summary());
            }
        } catch (IllegalArgumentException ex) {
            ConsolePrinter.printError(ex.getMessage());
        }
    }

    private void printOopGuide() {
        ConsolePrinter.printSubHeader("How This Module Demonstrates Every OOP Pillar");
        System.out.println("  1. Encapsulation     : BankAccount hides 'balance' & returns unmodifiable transaction history.");
        System.out.println("  2. Abstraction       : BankAccount is abstract; PaymentProcessor & Auditable define contracts.");
        System.out.println("  3. Inheritance       : SavingsAccount and CheckingAccount extend BankAccount via super().");
        System.out.println("  4. Polymorphism      : BankAccount references dispatch withdraw()/calculateInterest() dynamically.");
        System.out.println("  5. Interfaces        : Payment classes implement both PaymentProcessor and Auditable.");
        System.out.println("  6. Constructors      : Overloaded constructors chain with this(...) and super(...).");
        System.out.println("  7. Overloading       : deposit(amount) vs deposit(amount, note).");
        System.out.println("  8. Overriding        : SavingsAccount enforces min balance; CheckingAccount allows overdraft.");
    }

    private BankAccount promptAccount(InputReader input) {
        listAccounts();
        String accNum = input.readNonEmptyString("\nEnter account number: ");
        BankAccount account = service.findAccount(accNum);
        if (account == null) {
            ConsolePrinter.printError("Account not found: " + accNum);
        }
        return account;
    }
}
