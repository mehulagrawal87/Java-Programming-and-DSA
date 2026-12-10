package com.portfolio.algorithms;

import java.util.ArrayList;
import java.util.List;

/**
 * Fundamental mathematical and number-theory algorithms with complexity documentation.
 */
public final class MathAlgorithms {

    private MathAlgorithms() {
        // Utility class
    }

    /**
     * Checks primality using 6k +/- 1 trial division.
     * Time: O(sqrt(n)), Space: O(1).
     */
    public static boolean isPrime(long n) {
        if (n <= 1) {
            return false;
        }
        if (n <= 3) {
            return true;
        }
        if (n % 2 == 0 || n % 3 == 0) {
            return false;
        }
        for (long i = 5; i <= n / i; i += 6) {
            if (n % i == 0 || n % (i + 2) == 0) {
                return false;
            }
        }
        return true;
    }

    /**
     * Generates all primes up to {@code limit} using the Sieve of Eratosthenes.
     * Time: O(n log log n), Space: O(n).
     */
    public static List<Integer> sieveOfEratosthenes(int limit) {
        if (limit < 0) {
            throw new IllegalArgumentException("Limit must be non-negative.");
        }
        if (limit > 10_000_000) {
            throw new IllegalArgumentException("Limit exceeds 10,000,000 safety cap.");
        }
        List<Integer> primes = new ArrayList<>();
        if (limit < 2) {
            return primes;
        }
        boolean[] isComposite = new boolean[limit + 1];
        for (int p = 2; p <= limit / p; p++) {
            if (!isComposite[p]) {
                for (int multiple = p * p; multiple <= limit; multiple += p) {
                    isComposite[multiple] = true;
                }
            }
        }
        for (int i = 2; i <= limit; i++) {
            if (!isComposite[i]) {
                primes.add(i);
            }
        }
        return primes;
    }

    /**
     * Computes Greatest Common Divisor using the Euclidean algorithm.
     * Time: O(log(min(a, b))), Space: O(1).
     */
    public static long gcd(long a, long b) {
        if (a == Long.MIN_VALUE || b == Long.MIN_VALUE) {
            throw new IllegalArgumentException("Long.MIN_VALUE cannot be safely negated.");
        }
        long x = Math.abs(a);
        long y = Math.abs(b);
        while (y != 0) {
            long rem = x % y;
            x = y;
            y = rem;
        }
        return x;
    }

    /**
     * Computes Least Common Multiple using {@code gcd}.
     * Time: O(log(min(a, b))), Space: O(1).
     */
    public static long lcm(long a, long b) {
        if (a == 0 || b == 0) {
            return 0;
        }
        long divisor = gcd(a, b);
        return Math.abs((a / divisor) * b);
    }

    /**
     * Checks whether {@code n} is an Armstrong (narcissistic) number.
     * Time: O(d) where d is digit count, Space: O(1).
     */
    public static boolean isArmstrong(int n) {
        if (n < 0) {
            return false;
        }
        if (n == 0) {
            return true;
        }
        int digits = (int) Math.floor(Math.log10(n)) + 1;
        int temp = n;
        long sum = 0;
        while (temp > 0) {
            int digit = temp % 10;
            long power = 1;
            for (int i = 0; i < digits; i++) {
                power *= digit;
            }
            sum += power;
            temp /= 10;
        }
        return sum == n;
    }

    /**
     * Checks whether an integer reads the same forward and backward without String allocation.
     * Time: O(log10 n), Space: O(1).
     */
    public static boolean isPalindromeNumber(int n) {
        if (n < 0 || (n % 10 == 0 && n != 0)) {
            return false;
        }
        int reversedHalf = 0;
        int remaining = n;
        while (remaining > reversedHalf) {
            reversedHalf = reversedHalf * 10 + (remaining % 10);
            remaining /= 10;
        }
        return remaining == reversedHalf || remaining == reversedHalf / 10;
    }

    /**
     * Returns the ascending prime factorization of {@code n > 1}.
     * Time: O(sqrt(n)), Space: O(log n) for stored factors.
     */
    public static List<Long> primeFactors(long n) {
        if (n < 2) {
            throw new IllegalArgumentException("Prime factorization requires an integer >= 2.");
        }
        List<Long> factors = new ArrayList<>();
        long remaining = n;
        while (remaining % 2 == 0) {
            factors.add(2L);
            remaining /= 2;
        }
        for (long d = 3; d <= remaining / d; d += 2) {
            while (remaining % d == 0) {
                factors.add(d);
                remaining /= d;
            }
        }
        if (remaining > 1) {
            factors.add(remaining);
        }
        return factors;
    }

    public static List<AlgorithmMetadata> getMetadataList() {
        return List.of(
                new AlgorithmMetadata("Prime Check", "O(1)", "O(sqrt(n))", "O(sqrt(n))", "O(1)",
                        "6k +/- 1 trial division checks divisors up to sqrt(n)."),
                new AlgorithmMetadata("Sieve Eratosthenes", "O(n log log n)", "O(n log log n)", "O(n log log n)", "O(n)",
                        "Marks multiples of each prime up to sqrt(n)."),
                new AlgorithmMetadata("Euclidean GCD/LCM", "O(1)", "O(log min(a,b))", "O(log min(a,b))", "O(1)",
                        "Iterative remainder reduction."),
                new AlgorithmMetadata("Armstrong Check", "O(d)", "O(d)", "O(d)", "O(1)",
                        "d = number of decimal digits.")
        );
    }
}
