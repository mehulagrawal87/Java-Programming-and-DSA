package com.portfolio.algorithms;

import java.util.List;

/**
 * Searching algorithms with comparison tracking and asymptotic complexity metadata.
 */
public final class SearchAlgorithms {

    /**
     * Outcome of a search operation including index ({@code -1} if absent)
     * and number of element comparisons executed.
     */
    public record SearchResult(int index, int comparisons) {
    }

    private SearchAlgorithms() {
        // Utility class
    }

    /**
     * Sequential Linear Search over any integer array.
     * Best: O(1), Average/Worst: O(n), Space: O(1).
     */
    public static int linearSearch(int[] array, int target) {
        return linearSearchDetailed(array, target).index();
    }

    public static SearchResult linearSearchDetailed(int[] array, int target) {
        validateNotNull(array);
        int comparisons = 0;
        for (int i = 0; i < array.length; i++) {
            comparisons++;
            if (array[i] == target) {
                return new SearchResult(i, comparisons);
            }
        }
        return new SearchResult(-1, comparisons);
    }

    /**
     * Iterative Binary Search on an ascending-sorted integer array.
     * Precondition: {@code sortedArray} must be sorted in non-decreasing order.
     * Best: O(1), Average/Worst: O(log n), Space: O(1).
     */
    public static int binarySearchIterative(int[] sortedArray, int target) {
        return binarySearchIterativeDetailed(sortedArray, target).index();
    }

    public static SearchResult binarySearchIterativeDetailed(int[] sortedArray, int target) {
        validateNotNull(sortedArray);
        int low = 0;
        int high = sortedArray.length - 1;
        int comparisons = 0;

        while (low <= high) {
            int mid = low + (high - low) / 2; // Prevents integer overflow vs (low + high) / 2
            comparisons++;
            if (sortedArray[mid] == target) {
                return new SearchResult(mid, comparisons);
            } else if (sortedArray[mid] < target) {
                low = mid + 1;
            } else {
                high = mid - 1;
            }
        }
        return new SearchResult(-1, comparisons);
    }

    /**
     * Recursive Binary Search on an ascending-sorted integer array.
     * Best: O(1), Average/Worst: O(log n), Space: O(log n) call stack.
     */
    public static int binarySearchRecursive(int[] sortedArray, int target) {
        validateNotNull(sortedArray);
        return binarySearchRecursiveHelper(sortedArray, target, 0, sortedArray.length - 1);
    }

    private static int binarySearchRecursiveHelper(int[] array, int target, int low, int high) {
        if (low > high) {
            return -1;
        }
        int mid = low + (high - low) / 2;
        if (array[mid] == target) {
            return mid;
        }
        if (array[mid] < target) {
            return binarySearchRecursiveHelper(array, target, mid + 1, high);
        }
        return binarySearchRecursiveHelper(array, target, low, mid - 1);
    }

    /**
     * Checks whether {@code array} is sorted in non-decreasing order.
     */
    public static boolean isSortedAscending(int[] array) {
        validateNotNull(array);
        for (int i = 1; i < array.length; i++) {
            if (array[i] < array[i - 1]) {
                return false;
            }
        }
        return true;
    }

    public static List<AlgorithmMetadata> getMetadataList() {
        return List.of(
                new AlgorithmMetadata(
                        "Linear Search",
                        "O(1)",
                        "O(n)",
                        "O(n)",
                        "O(1)",
                        "Works on unsorted arrays; inspects elements sequentially."),
                new AlgorithmMetadata(
                        "Binary Search (Iter)",
                        "O(1)",
                        "O(log n)",
                        "O(log n)",
                        "O(1)",
                        "Requires sorted array; halves search space each step."),
                new AlgorithmMetadata(
                        "Binary Search (Rec)",
                        "O(1)",
                        "O(log n)",
                        "O(log n)",
                        "O(log n)",
                        "Requires sorted array; uses recursive call stack.")
        );
    }

    private static void validateNotNull(int[] array) {
        if (array == null) {
            throw new IllegalArgumentException("Input array must not be null.");
        }
    }
}
