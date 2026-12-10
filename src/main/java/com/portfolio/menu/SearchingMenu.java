package com.portfolio.menu;

import com.portfolio.algorithms.SearchAlgorithms;
import com.portfolio.algorithms.SortAlgorithms;
import com.portfolio.utilities.ConsolePrinter;
import com.portfolio.utilities.InputReader;

import java.util.Arrays;

/**
 * Interactive menu for Searching Algorithms and time/space complexity inspection.
 */
public class SearchingMenu implements MenuHandler {

    @Override
    public String getTitle() {
        return "Searching Algorithms";
    }

    @Override
    public void handle(InputReader input) {
        while (true) {
            ConsolePrinter.printMenu(
                    "SEARCHING ALGORITHMS",
                    "Linear Search (Unsorted or Sorted Arrays)",
                    "Binary Search (Iterative)",
                    "Binary Search (Recursive)",
                    "Compare Linear vs Binary Search Comparisons",
                    "View Searching Time & Space Complexity Table"
            );
            int choice = input.readIntInRange("Select an option: ", 0, 5);
            switch (choice) {
                case 0 -> {
                    return;
                }
                case 1 -> runLinearSearch(input);
                case 2 -> runBinarySearch(input, false);
                case 3 -> runBinarySearch(input, true);
                case 4 -> compareSearches(input);
                case 5 -> ConsolePrinter.printComplexityTable(SearchAlgorithms.getMetadataList());
            }
            input.pressEnterToContinue();
        }
    }

    private void runLinearSearch(InputReader input) {
        int[] array = input.readIntArray("Enter integer array (e.g., 25 10 42 7 18): ");
        int target = input.readInt("Enter target integer to search: ");
        SearchAlgorithms.SearchResult res = SearchAlgorithms.linearSearchDetailed(array, target);
        printSearchResult("Linear Search", array, target, res);
        ConsolePrinter.printAlgorithmComplexity(SearchAlgorithms.getMetadataList().get(0));
    }

    private void runBinarySearch(InputReader input, boolean recursive) {
        int[] array = input.readIntArray("Enter sorted integers (or any integers to auto-sort): ");
        if (!SearchAlgorithms.isSortedAscending(array)) {
            boolean shouldSort = input.readYesNo("Array is not sorted ascending. Sort first with Merge Sort? (y/n): ");
            if (!shouldSort) {
                ConsolePrinter.printError("Binary Search requires an ascending-sorted array.");
                return;
            }
            SortAlgorithms.mergeSort(array);
            ConsolePrinter.printInfo("Sorted array: " + Arrays.toString(array));
        }

        int target = input.readInt("Enter target integer to search: ");
        if (recursive) {
            int idx = SearchAlgorithms.binarySearchRecursive(array, target);
            if (idx >= 0) {
                ConsolePrinter.printSuccess("Found " + target + " at index " + idx);
            } else {
                ConsolePrinter.printInfo("Target " + target + " was not found (returned -1).");
            }
            ConsolePrinter.printAlgorithmComplexity(SearchAlgorithms.getMetadataList().get(2));
        } else {
            SearchAlgorithms.SearchResult res = SearchAlgorithms.binarySearchIterativeDetailed(array, target);
            printSearchResult("Binary Search (Iterative)", array, target, res);
            ConsolePrinter.printAlgorithmComplexity(SearchAlgorithms.getMetadataList().get(1));
        }
    }

    private void compareSearches(InputReader input) {
        int[] array = input.readIntArray("Enter integers (e.g., 3 8 15 23 42 57 68 91): ");
        if (!SearchAlgorithms.isSortedAscending(array)) {
            SortAlgorithms.mergeSort(array);
            ConsolePrinter.printInfo("Sorted array for fair comparison: " + Arrays.toString(array));
        }
        int target = input.readInt("Enter target value: ");

        SearchAlgorithms.SearchResult linear = SearchAlgorithms.linearSearchDetailed(array, target);
        SearchAlgorithms.SearchResult binary = SearchAlgorithms.binarySearchIterativeDetailed(array, target);

        System.out.println();
        System.out.printf("  Linear Search -> index=%d, comparisons=%d%n", linear.index(), linear.comparisons());
        System.out.printf("  Binary Search -> index=%d, comparisons=%d%n", binary.index(), binary.comparisons());
    }

    private void printSearchResult(String name, int[] array, int target, SearchAlgorithms.SearchResult res) {
        System.out.println("\n  Array: " + Arrays.toString(array));
        if (res.index() >= 0) {
            ConsolePrinter.printSuccess(String.format("%s found %d at index %d (%d comparisons).",
                    name, target, res.index(), res.comparisons()));
        } else {
            ConsolePrinter.printInfo(String.format("%s did not find %d (%d comparisons).",
                    name, target, res.comparisons()));
        }
    }
}
