package com.portfolio.menu;

import com.portfolio.algorithms.MathAlgorithms;
import com.portfolio.algorithms.RecursionAlgorithms;
import com.portfolio.utilities.ConsolePrinter;
import com.portfolio.utilities.InputReader;

import java.util.ArrayList;
import java.util.List;

/**
 * Interactive menu for Recursion demos and Mathematical algorithms.
 */
public class RecursionMathMenu implements MenuHandler {

    @Override
    public String getTitle() {
        return "Recursion & Mathematical Problems";
    }

    @Override
    public void handle(InputReader input) {
        while (true) {
            ConsolePrinter.printMenu(
                    "RECURSION & MATHEMATICAL PROBLEMS",
                    "Factorial (Recursive) & Sum of Digits",
                    "Fibonacci Comparison (Naive O(2^n) vs Memoized O(n))",
                    "Binary Exponentiation (Fast Power O(log n))",
                    "Tower of Hanoi Solver",
                    "Prime Check, Prime Factors & Sieve of Eratosthenes",
                    "GCD, LCM, Armstrong & Palindrome Number",
                    "View Recursion & Math Complexity Table"
            );
            int choice = input.readIntInRange("Select an option: ", 0, 7);
            try {
                switch (choice) {
                    case 0 -> {
                        return;
                    }
                    case 1 -> runFactorialAndDigits(input);
                    case 2 -> runFibonacciDemo(input);
                    case 3 -> runPowerDemo(input);
                    case 4 -> runHanoiDemo(input);
                    case 5 -> runPrimesDemo(input);
                    case 6 -> runNumberTheoryDemo(input);
                    case 7 -> {
                        List<com.portfolio.algorithms.AlgorithmMetadata> all = new ArrayList<>();
                        all.addAll(RecursionAlgorithms.getMetadataList());
                        all.addAll(MathAlgorithms.getMetadataList());
                        ConsolePrinter.printComplexityTable(all);
                    }
                }
            } catch (IllegalArgumentException ex) {
                ConsolePrinter.printError(ex.getMessage());
            }
            input.pressEnterToContinue();
        }
    }

    private void runFactorialAndDigits(InputReader input) {
        int n = input.readInt("Enter n for factorial (0..20): ");
        System.out.printf("  %d! = %d%n", n, RecursionAlgorithms.factorial(n));
        int num = input.readInt("Enter any integer for recursive sum of digits: ");
        System.out.printf("  sumOfDigits(%d) = %d%n", num, RecursionAlgorithms.sumOfDigits(num));
    }

    private void runFibonacciDemo(InputReader input) {
        int n = input.readIntInRange("Enter Fibonacci index n (0..40 for comparison, up to 92 memoized): ", 0, 92);
        long startMemo = System.nanoTime();
        long memoResult = RecursionAlgorithms.fibonacciMemoized(n);
        long memoNanos = System.nanoTime() - startMemo;
        System.out.printf("  Memoized O(n) -> F(%d) = %d (%.4f ms)%n", n, memoResult, memoNanos / 1_000_000.0);

        if (n <= 40) {
            long startNaive = System.nanoTime();
            long naiveResult = RecursionAlgorithms.fibonacciNaive(n);
            long naiveNanos = System.nanoTime() - startNaive;
            System.out.printf("  Naive O(2^n)  -> F(%d) = %d (%.4f ms)%n", n, naiveResult, naiveNanos / 1_000_000.0);
        } else {
            ConsolePrinter.printInfo("Skipped naive O(2^n) run for n > 40 to prevent exponential delay.");
        }
    }

    private void runPowerDemo(InputReader input) {
        double base = input.readDouble("Enter base: ");
        int exp = input.readInt("Enter integer exponent (negative allowed): ");
        double result = RecursionAlgorithms.power(base, exp);
        ConsolePrinter.printSuccess(String.format("%.4f ^ %d = %.6f", base, exp, result));
    }

    private void runHanoiDemo(InputReader input) {
        int disks = input.readIntInRange("Enter number of disks (1..6 recommended for printing, max 12): ", 1, 12);
        List<String> moves = RecursionAlgorithms.towerOfHanoi(disks, 'A', 'B', 'C');
        ConsolePrinter.printInfo("Total moves = " + moves.size() + " (2^" + disks + " - 1)");
        int limit = Math.min(moves.size(), 31);
        for (int i = 0; i < limit; i++) {
            System.out.printf("  %2d. %s%n", i + 1, moves.get(i));
        }
        if (moves.size() > limit) {
            ConsolePrinter.printInfo("... truncated display after 31 moves.");
        }
    }

    private void runPrimesDemo(InputReader input) {
        int n = input.readInt("Enter integer to test primality & factorize: ");
        System.out.println("  isPrime(" + n + ") = " + MathAlgorithms.isPrime(n));
        if (n >= 2) {
            System.out.println("  Prime factors = " + MathAlgorithms.primeFactors(n));
        }
        int limit = input.readIntInRange("Enter upper limit for Sieve of Eratosthenes (2..1000): ", 2, 1000);
        List<Integer> primes = MathAlgorithms.sieveOfEratosthenes(limit);
        System.out.println("  Primes <= " + limit + " (" + primes.size() + " found): " + primes);
    }

    private void runNumberTheoryDemo(InputReader input) {
        int a = input.readInt("Enter first integer for GCD & LCM: ");
        int b = input.readInt("Enter second integer for GCD & LCM: ");
        System.out.printf("  GCD(%d, %d) = %d%n", a, b, MathAlgorithms.gcd(a, b));
        System.out.printf("  LCM(%d, %d) = %d%n", a, b, MathAlgorithms.lcm(a, b));

        int candidate = input.readInt("Enter an integer to check Armstrong & Palindrome properties: ");
        System.out.println("  isArmstrong(" + candidate + ")        = " + MathAlgorithms.isArmstrong(candidate));
        System.out.println("  isPalindromeNumber(" + candidate + ") = " + MathAlgorithms.isPalindromeNumber(candidate));
    }
}
