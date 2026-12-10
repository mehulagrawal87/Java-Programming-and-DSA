package com.portfolio.algorithms;

import org.junit.jupiter.api.Test;

import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

class MathAlgorithmsTest {

    @Test
    void primesSieveGcdLcmArmstrongAndPalindrome() {
        assertFalse(MathAlgorithms.isPrime(1));
        assertTrue(MathAlgorithms.isPrime(2));
        assertTrue(MathAlgorithms.isPrime(97));
        assertFalse(MathAlgorithms.isPrime(100));

        assertEquals(List.of(2, 3, 5, 7, 11, 13, 17, 19), MathAlgorithms.sieveOfEratosthenes(20));
        assertEquals(List.of(), MathAlgorithms.sieveOfEratosthenes(1));

        assertEquals(6L, MathAlgorithms.gcd(-48, 18));
        assertEquals(144L, MathAlgorithms.lcm(48, 18));
        assertEquals(0L, MathAlgorithms.lcm(0, 15));

        assertTrue(MathAlgorithms.isArmstrong(153));
        assertTrue(MathAlgorithms.isArmstrong(9474));
        assertFalse(MathAlgorithms.isArmstrong(154));
        assertFalse(MathAlgorithms.isArmstrong(-153));

        assertTrue(MathAlgorithms.isPalindromeNumber(12321));
        assertFalse(MathAlgorithms.isPalindromeNumber(120));
        assertFalse(MathAlgorithms.isPalindromeNumber(-121));

        assertEquals(List.of(2L, 2L, 3L, 5L), MathAlgorithms.primeFactors(60));
    }

    @Test
    void invalidMathInputsThrow() {
        assertThrows(IllegalArgumentException.class, () -> MathAlgorithms.sieveOfEratosthenes(-5));
        assertThrows(IllegalArgumentException.class, () -> MathAlgorithms.primeFactors(1));
    }
}
