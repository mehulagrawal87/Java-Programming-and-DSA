package com.portfolio.algorithms;

/**
 * Immutable metadata describing an algorithm's asymptotic time and space complexity.
 */
public record AlgorithmMetadata(
        String name,
        String bestTime,
        String averageTime,
        String worstTime,
        String spaceComplexity,
        String notes) {
}
