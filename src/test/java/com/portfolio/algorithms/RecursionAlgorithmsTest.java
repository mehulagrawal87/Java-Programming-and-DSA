package com.portfolio.algorithms;

import org.junit.jupiter.api.Test;

import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

class RecursionAlgorithmsTest {

    @Test
    void factorialFibonacciPowerDigitsAndHanoi() {
        assertEquals(1L, RecursionAlgorithms.factorial(0));
        assertEquals(120L, RecursionAlgorithms.factorial(5));
        assertEquals(2432902008176640000L, RecursionAlgorithms.factorial(20));

        assertEquals(0L, RecursionAlgorithms.fibonacciNaive(0));
        assertEquals(55L, RecursionAlgorithms.fibonacciNaive(10));
        assertEquals(12586269025L, RecursionAlgorithms.fibonacciMemoized(50));

        assertEquals(1024.0, RecursionAlgorithms.power(2.0, 10), 1e-9);
        assertEquals(0.25, RecursionAlgorithms.power(2.0, -2), 1e-9);
        assertEquals(1.0, RecursionAlgorithms.power(99.0, 0), 1e-9);

        assertEquals(15, RecursionAlgorithms.sumOfDigits(-456));
        assertEquals(0, RecursionAlgorithms.sumOfDigits(0));

        List<String> moves = RecursionAlgorithms.towerOfHanoi(3, 'A', 'B', 'C');
        assertEquals(7, moves.size());
    }

    @Test
    void invalidInputsThrowExceptions() {
        assertThrows(IllegalArgumentException.class, () -> RecursionAlgorithms.factorial(-1));
        assertThrows(IllegalArgumentException.class, () -> RecursionAlgorithms.factorial(21));
        assertThrows(IllegalArgumentException.class, () -> RecursionAlgorithms.fibonacciNaive(-1));
        assertThrows(IllegalArgumentException.class, () -> RecursionAlgorithms.fibonacciMemoized(93));
        assertThrows(IllegalArgumentException.class, () -> RecursionAlgorithms.power(0.0, -1));
        assertThrows(IllegalArgumentException.class, () -> RecursionAlgorithms.towerOfHanoi(0, 'A', 'B', 'C'));
    }
}
