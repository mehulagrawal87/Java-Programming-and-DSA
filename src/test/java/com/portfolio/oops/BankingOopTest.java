package com.portfolio.oops;

import org.junit.jupiter.api.Test;

import java.util.List;
import java.util.Map;

import static org.junit.jupiter.api.Assertions.*;

class BankingOopTest {

    @Test
    void savingsAndCheckingAccountsDemonstrateInheritanceOverridingAndExceptions() throws InsufficientFundsException {
        SavingsAccount savings = new SavingsAccount("SAV-1", "Alice", 1000.0);
        savings.deposit(250.0);
        savings.deposit(50.0, "Bonus");
        assertEquals(1300.0, savings.getBalance(), 0.001);

        // Violates $100 minimum balance -> must throw InsufficientFundsException
        assertThrows(InsufficientFundsException.class, () -> savings.withdraw(1250.0));
        savings.withdraw(1200.0);
        assertEquals(100.0, savings.getBalance(), 0.001);

        CheckingAccount checking = new CheckingAccount("CHK-1", "Bob", 200.0, 500.0);
        checking.withdraw(600.0); // Uses overdraft
        assertEquals(-400.0, checking.getBalance(), 0.001);
        assertThrows(InsufficientFundsException.class, () -> checking.withdraw(150.0));
    }

    @Test
    void polymorphicInterestAndPaymentProcessorsWorkCorrectly() {
        OopDemoService service = new OopDemoService();
        Map<String, Double> interestMap = service.applyInterestToAllAccounts();
        assertTrue(interestMap.get("SAV-1001") > 0.0);
        assertEquals(0.0, interestMap.get("CHK-2001"));

        List<PaymentProcessor> processors = List.of(
                new CreditCardPayment("4111111111114242", "Alice"),
                new UpiPayment("alice@okbank"),
                new BankTransferPayment("IBAN-001")
        );
        List<PaymentProcessor.PaymentReceipt> receipts = service.simulatePolymorphicPayments(processors, 100.0);
        assertEquals(3, receipts.size());
        assertEquals(102.50, receipts.get(0).totalCharged(), 0.001);
        assertEquals(100.00, receipts.get(1).totalCharged(), 0.001);
        assertEquals(102.00, receipts.get(2).totalCharged(), 0.001);
    }

    @Test
    void invalidAccountAndPaymentInputsThrow() {
        assertThrows(IllegalArgumentException.class, () -> new SavingsAccount("S-1", "User", 50.0));
        assertThrows(IllegalArgumentException.class, () -> new CreditCardPayment("1234", "User"));
        assertThrows(IllegalArgumentException.class, () -> new UpiPayment("invalid-upi"));
    }
}
