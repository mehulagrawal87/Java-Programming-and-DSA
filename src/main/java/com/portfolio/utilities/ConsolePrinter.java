package com.portfolio.utilities;

import com.portfolio.algorithms.AlgorithmMetadata;

import java.util.List;

/**
 * Formatting helpers for clean, readable console menus, headers, status messages,
 * and algorithm complexity tables.
 */
public final class ConsolePrinter {

    private static final int LINE_WIDTH = 74;

    private ConsolePrinter() {
        // Utility class
    }

    public static void printBanner(String title, String subtitle) {
        String border = "=".repeat(LINE_WIDTH);
        System.out.println();
        System.out.println(border);
        System.out.println("  " + title);
        if (subtitle != null && !subtitle.isBlank()) {
            System.out.println("  " + subtitle);
        }
        System.out.println(border);
    }

    public static void printSectionHeader(String title) {
        String border = "-".repeat(LINE_WIDTH);
        System.out.println();
        System.out.println(border);
        System.out.println("  " + title);
        System.out.println(border);
    }

    public static void printSubHeader(String title) {
        System.out.println("\n>> " + title);
    }

    public static void printDivider() {
        System.out.println("-".repeat(LINE_WIDTH));
    }

    public static void printSuccess(String message) {
        System.out.println("  [OK] " + message);
    }

    public static void printError(String message) {
        System.out.println("  [ERROR] " + message);
    }

    public static void printInfo(String message) {
        System.out.println("  [INFO] " + message);
    }

    public static void printMenu(String title, String... options) {
        printSectionHeader(title);
        for (int i = 0; i < options.length; i++) {
            System.out.printf("  %2d. %s%n", i + 1, options[i]);
        }
        System.out.println("   0. Back / Return");
        printDivider();
    }

    /**
     * Prints a formatted summary box for a single algorithm's complexity profile.
     */
    public static void printAlgorithmComplexity(AlgorithmMetadata meta) {
        System.out.println();
        System.out.println("  Complexity Analysis: " + meta.name());
        System.out.printf("    - Best Time    : %s%n", meta.bestTime());
        System.out.printf("    - Average Time : %s%n", meta.averageTime());
        System.out.printf("    - Worst Time   : %s%n", meta.worstTime());
        System.out.printf("    - Space        : %s%n", meta.spaceComplexity());
        System.out.printf("    - Notes        : %s%n", meta.notes());
    }

    /**
     * Prints a comparison table of algorithm time and space complexities.
     */
    public static void printComplexityTable(List<AlgorithmMetadata> items) {
        System.out.println();
        System.out.printf("  %-18s %-11s %-12s %-12s %-10s%n",
                "Algorithm", "Best", "Average", "Worst", "Space");
        System.out.println("  " + "-".repeat(66));
        for (AlgorithmMetadata item : items) {
            System.out.printf("  %-18s %-11s %-12s %-12s %-10s%n",
                    item.name(),
                    item.bestTime(),
                    item.averageTime(),
                    item.worstTime(),
                    item.spaceComplexity());
        }
    }
}
