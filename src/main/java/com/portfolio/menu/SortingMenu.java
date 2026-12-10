package com.portfolio.menu;

import com.portfolio.algorithms.AlgorithmMetadata;
import com.portfolio.algorithms.SortAlgorithms;
import com.portfolio.utilities.ConsolePrinter;
import com.portfolio.utilities.InputReader;

import java.util.Arrays;
import java.util.List;

/**
 * Interactive menu for Sorting Algorithms, single-run inspection,
 * side-by-side benchmarking, and complexity table display.
 */
public class SortingMenu implements MenuHandler {

    @Override
    public String getTitle() {
        return "Sorting Algorithms";
    }

    @Override
    public void handle(InputReader input) {
        while (true) {
            ConsolePrinter.printMenu(
                    "SORTING ALGORITHMS",
                    "Bubble Sort",
                    "Selection Sort",
                    "Insertion Sort",
                    "Merge Sort",
                    "Quick Sort",
                    "Benchmark All 5 Algorithms on Your Input Array",
                    "View Sorting Time & Space Complexity Table"
            );
            int choice = input.readIntInRange("Select an option: ", 0, 7);
            if (choice == 0) {
                return;
            }
            if (choice >= 1 && choice <= 5) {
                SortAlgorithms.SortType type = SortAlgorithms.SortType.values()[choice - 1];
                runSingleSort(input, type, SortAlgorithms.getMetadataList().get(choice - 1));
            } else if (choice == 6) {
                benchmarkAll(input);
            } else {
                ConsolePrinter.printComplexityTable(SortAlgorithms.getMetadataList());
            }
            input.pressEnterToContinue();
        }
    }

    private void runSingleSort(InputReader input, SortAlgorithms.SortType type, AlgorithmMetadata meta) {
        int[] numbers = input.readIntArray("Enter integers to sort (e.g., 64 34 25 12 22 11 90): ");
        SortAlgorithms.SortResult result = SortAlgorithms.sortWithMetrics(type, numbers);

        System.out.println("\n  Original : " + Arrays.toString(numbers));
        System.out.println("  Sorted   : " + Arrays.toString(result.sortedArray()));
        System.out.printf("  Metrics  : comparisons=%d, writes/swaps=%d, time=%.4f ms%n",
                result.comparisons(), result.writesOrSwaps(), result.elapsedMillis());
        ConsolePrinter.printAlgorithmComplexity(meta);
    }

    private void benchmarkAll(InputReader input) {
        int[] numbers = input.readIntArray("Enter integers to benchmark all 5 sorts: ");
        System.out.println("\n  Input array: " + Arrays.toString(numbers));
        System.out.println();
        System.out.printf("  %-18s %-14s %-15s %-12s%n",
                "Algorithm", "Comparisons", "Writes/Swaps", "Time (ms)");
        System.out.println("  " + "-".repeat(62));

        List<SortAlgorithms.SortType> types = List.of(SortAlgorithms.SortType.values());
        int[] verifiedSorted = null;
        for (SortAlgorithms.SortType type : types) {
            SortAlgorithms.SortResult res = SortAlgorithms.sortWithMetrics(type, numbers);
            verifiedSorted = res.sortedArray();
            System.out.printf("  %-18s %-14d %-15d %-12.4f%n",
                    type.getDisplayName(), res.comparisons(), res.writesOrSwaps(), res.elapsedMillis());
        }
        System.out.println("\n  Sorted Output: " + Arrays.toString(verifiedSorted));
    }
}
