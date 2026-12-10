package com.portfolio.algorithms;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/**
 * Classic recursion demonstrations comparing naive recursion, memoized DP,
 * divide-and-conquer binary exponentiation, and Tower of Hanoi.
 */
public final class RecursionAlgorithms {

    private RecursionAlgorithms() {
        // Utility class
    }

    /**
     * Computes {@code n!} recursively. Guarded at {@code n <= 20} to avoid {@code long} overflow.
     * Time: O(n), Space: O(n).
     */
    public static long factorial(int n) {
        if (n < 0) {
            throw new IllegalArgumentException("Factorial is undefined for negative numbers.");
        }
        if (n > 20) {
            throw new IllegalArgumentException("Input exceeds 20, which would overflow 64-bit long.");
        }
        if (n <= 1) {
            return 1L;
        }
        return n * factorial(n - 1);
    }

    /**
     * Computes the nth Fibonacci number using naive recursion (educational exponential contrast).
     * Guarded at {@code n <= 40} so console runs stay responsive.
     * Time: O(2^n), Space: O(n).
     */
    public static long fibonacciNaive(int n) {
        if (n < 0) {
            throw new IllegalArgumentException("Fibonacci index must be non-negative.");
        }
        if (n > 40) {
            throw new IllegalArgumentException("Naive Fibonacci is capped at n = 40; use fibonacciMemoized for larger n.");
        }
        if (n <= 1) {
            return n;
        }
        return fibonacciNaive(n - 1) + fibonacciNaive(n - 2);
    }

    /**
     * Computes the nth Fibonacci number using top-down memoization.
     * Guarded at {@code n <= 92} (largest Fibonacci fitting in signed 64-bit {@code long}).
     * Time: O(n), Space: O(n).
     */
    public static long fibonacciMemoized(int n) {
        if (n < 0) {
            throw new IllegalArgumentException("Fibonacci index must be non-negative.");
        }
        if (n > 92) {
            throw new IllegalArgumentException("Fibonacci(n) for n > 92 overflows 64-bit long.");
        }
        return fibMemoHelper(n, new HashMap<>());
    }

    private static long fibMemoHelper(int n, Map<Integer, Long> memo) {
        if (n <= 1) {
            return n;
        }
        Long cached = memo.get(n);
        if (cached != null) {
            return cached;
        }
        long computed = fibMemoHelper(n - 1, memo) + fibMemoHelper(n - 2, memo);
        memo.put(n, computed);
        return computed;
    }

    /**
     * Computes {@code base^exponent} using recursive binary exponentiation.
     * Time: O(log |exponent|), Space: O(log |exponent|).
     */
    public static double power(double base, int exponent) {
        if (base == 0.0 && exponent < 0) {
            throw new IllegalArgumentException("0 cannot be raised to a negative exponent.");
        }
        if (exponent < 0) {
            // Handle Integer.MIN_VALUE safely without overflow by using long
            return 1.0 / fastPow(base, -(long) exponent);
        }
        return fastPow(base, exponent);
    }

    private static double fastPow(double base, long exp) {
        if (exp == 0) {
            return 1.0;
        }
        double half = fastPow(base, exp / 2);
        if (exp % 2 == 0) {
            return half * half;
        }
        return half * half * base;
    }

    /**
     * Recursively computes the sum of decimal digits of {@code n}.
     * Time: O(log10 |n|), Space: O(log10 |n|).
     */
    public static int sumOfDigits(int n) {
        long absValue = Math.abs((long) n);
        return sumOfDigitsLong(absValue);
    }

    private static int sumOfDigitsLong(long n) {
        if (n < 10) {
            return (int) n;
        }
        return (int) (n % 10) + sumOfDigitsLong(n / 10);
    }

    /**
     * Generates the ordered sequence of Tower of Hanoi moves for {@code disks} (1..12).
     * Time: O(2^n), Space: O(2^n) output / O(n) call stack.
     */
    public static List<String> towerOfHanoi(int disks, char source, char auxiliary, char destination) {
        if (disks < 1 || disks > 12) {
            throw new IllegalArgumentException("Disk count must be between 1 and 12.");
        }
        List<String> moves = new ArrayList<>((1 << disks) - 1);
        solveHanoi(disks, source, auxiliary, destination, moves);
        return moves;
    }

    private static void solveHanoi(int n, char source, char auxiliary, char destination, List<String> moves) {
        if (n == 1) {
            moves.add(String.format("Move disk 1 from %c -> %c", source, destination));
            return;
        }
        solveHanoi(n - 1, source, destination, auxiliary, moves);
        moves.add(String.format("Move disk %d from %c -> %c", n, source, destination));
        solveHanoi(n - 1, auxiliary, source, destination, moves);
    }

    public static List<AlgorithmMetadata> getMetadataList() {
        return List.of(
                new AlgorithmMetadata("Factorial", "O(n)", "O(n)", "O(n)", "O(n)",
                        "Linear recursion; stack depth equals n."),
                new AlgorithmMetadata("Fibonacci (Naive)", "O(1)", "O(2^n)", "O(2^n)", "O(n)",
                        "Recomputes overlapping subproblems exponentially."),
                new AlgorithmMetadata("Fibonacci (Memo)", "O(1)", "O(n)", "O(n)", "O(n)",
                        "Top-down DP caches subproblems to eliminate redundant calls."),
                new AlgorithmMetadata("Binary Power", "O(1)", "O(log n)", "O(log n)", "O(log n)",
                        "Divide-and-conquer halves exponent on every recursive call."),
                new AlgorithmMetadata("Tower of Hanoi", "O(1)", "O(2^n)", "O(2^n)", "O(n) stack",
                        "Requires exactly (2^n - 1) moves.")
        );
    }
}
