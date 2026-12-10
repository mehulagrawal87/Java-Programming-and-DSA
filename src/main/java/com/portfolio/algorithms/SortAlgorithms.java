package com.portfolio.algorithms;

import java.util.Arrays;
import java.util.List;

/**
 * Classic sorting algorithms implemented cleanly with optional comparison/swap metrics
 * and asymptotic time/space complexity documentation.
 */
public final class SortAlgorithms {

    public enum SortType {
        BUBBLE("Bubble Sort"),
        SELECTION("Selection Sort"),
        INSERTION("Insertion Sort"),
        MERGE("Merge Sort"),
        QUICK("Quick Sort");

        private final String displayName;

        SortType(String displayName) {
            this.displayName = displayName;
        }

        public String getDisplayName() {
            return displayName;
        }
    }

    /**
     * Result returned when benchmarking or inspecting a sorting algorithm.
     */
    public record SortResult(
            SortType algorithm,
            int[] sortedArray,
            long comparisons,
            long writesOrSwaps,
            double elapsedMillis) {
    }

    private static final class Metrics {
        private long comparisons;
        private long writesOrSwaps;
    }

    private SortAlgorithms() {
        // Utility class
    }

    /**
     * Optimized Bubble Sort (exits early if a pass performs zero swaps).
     * Best: O(n), Average/Worst: O(n^2), Space: O(1), Stable: Yes.
     */
    public static void bubbleSort(int[] array) {
        validateNotNull(array);
        bubbleSortInternal(array, new Metrics());
    }

    /**
     * Selection Sort (selects minimum element per pass and places it at the front).
     * Best/Average/Worst: O(n^2), Space: O(1), Stable: No.
     */
    public static void selectionSort(int[] array) {
        validateNotNull(array);
        selectionSortInternal(array, new Metrics());
    }

    /**
     * Insertion Sort (builds sorted prefix one element at a time).
     * Best: O(n), Average/Worst: O(n^2), Space: O(1), Stable: Yes.
     */
    public static void insertionSort(int[] array) {
        validateNotNull(array);
        insertionSortInternal(array, new Metrics());
    }

    /**
     * Top-down Merge Sort (divide-and-conquer).
     * Best/Average/Worst: O(n log n), Space: O(n), Stable: Yes.
     */
    public static void mergeSort(int[] array) {
        validateNotNull(array);
        mergeSortInternal(array, new Metrics());
    }

    /**
     * Quick Sort using median-of-three pivot selection and Lomuto partitioning.
     * Best/Average: O(n log n), Worst: O(n^2), Space: O(log n) avg stack, Stable: No.
     */
    public static void quickSort(int[] array) {
        validateNotNull(array);
        quickSortInternal(array, 0, array.length - 1, new Metrics());
    }

    /**
     * Sorts a defensive copy of {@code input} using the selected algorithm and
     * records comparisons, writes/swaps, and elapsed time.
     */
    public static SortResult sortWithMetrics(SortType type, int[] input) {
        if (type == null) {
            throw new IllegalArgumentException("SortType must not be null.");
        }
        validateNotNull(input);
        int[] copy = Arrays.copyOf(input, input.length);
        Metrics metrics = new Metrics();

        long start = System.nanoTime();
        switch (type) {
            case BUBBLE -> bubbleSortInternal(copy, metrics);
            case SELECTION -> selectionSortInternal(copy, metrics);
            case INSERTION -> insertionSortInternal(copy, metrics);
            case MERGE -> mergeSortInternal(copy, metrics);
            case QUICK -> quickSortInternal(copy, 0, copy.length - 1, metrics);
        }
        long elapsedNanos = System.nanoTime() - start;
        return new SortResult(type, copy, metrics.comparisons, metrics.writesOrSwaps, elapsedNanos / 1_000_000.0);
    }

    private static void bubbleSortInternal(int[] array, Metrics metrics) {
        int n = array.length;
        for (int i = 0; i < n - 1; i++) {
            boolean swapped = false;
            for (int j = 0; j < n - 1 - i; j++) {
                metrics.comparisons++;
                if (array[j] > array[j + 1]) {
                    swap(array, j, j + 1, metrics);
                    swapped = true;
                }
            }
            if (!swapped) {
                break;
            }
        }
    }

    private static void selectionSortInternal(int[] array, Metrics metrics) {
        int n = array.length;
        for (int i = 0; i < n - 1; i++) {
            int minIndex = i;
            for (int j = i + 1; j < n; j++) {
                metrics.comparisons++;
                if (array[j] < array[minIndex]) {
                    minIndex = j;
                }
            }
            if (minIndex != i) {
                swap(array, i, minIndex, metrics);
            }
        }
    }

    private static void insertionSortInternal(int[] array, Metrics metrics) {
        for (int i = 1; i < array.length; i++) {
            int key = array[i];
            int j = i - 1;
            while (j >= 0) {
                metrics.comparisons++;
                if (array[j] > key) {
                    array[j + 1] = array[j];
                    metrics.writesOrSwaps++;
                    j--;
                } else {
                    break;
                }
            }
            array[j + 1] = key;
            metrics.writesOrSwaps++;
        }
    }

    private static void mergeSortInternal(int[] array, Metrics metrics) {
        if (array.length <= 1) {
            return;
        }
        int[] temp = new int[array.length];
        mergeSortDivide(array, temp, 0, array.length - 1, metrics);
    }

    private static void mergeSortDivide(int[] array, int[] temp, int left, int right, Metrics metrics) {
        if (left >= right) {
            return;
        }
        int mid = left + (right - left) / 2;
        mergeSortDivide(array, temp, left, mid, metrics);
        mergeSortDivide(array, temp, mid + 1, right, metrics);
        merge(array, temp, left, mid, right, metrics);
    }

    private static void merge(int[] array, int[] temp, int left, int mid, int right, Metrics metrics) {
        System.arraycopy(array, left, temp, left, right - left + 1);
        int i = left;
        int j = mid + 1;
        int k = left;

        while (i <= mid && j <= right) {
            metrics.comparisons++;
            if (temp[i] <= temp[j]) {
                array[k++] = temp[i++];
            } else {
                array[k++] = temp[j++];
            }
            metrics.writesOrSwaps++;
        }
        while (i <= mid) {
            array[k++] = temp[i++];
            metrics.writesOrSwaps++;
        }
        while (j <= right) {
            array[k++] = temp[j++];
            metrics.writesOrSwaps++;
        }
    }

    private static void quickSortInternal(int[] array, int low, int high, Metrics metrics) {
        if (low >= high) {
            return;
        }
        int pivotIndex = partitionMedianOfThree(array, low, high, metrics);
        quickSortInternal(array, low, pivotIndex - 1, metrics);
        quickSortInternal(array, pivotIndex + 1, high, metrics);
    }

    private static int partitionMedianOfThree(int[] array, int low, int high, Metrics metrics) {
        int mid = low + (high - low) / 2;
        if (array[mid] < array[low]) {
            swap(array, low, mid, metrics);
        }
        if (array[high] < array[low]) {
            swap(array, low, high, metrics);
        }
        if (array[mid] < array[high]) {
            swap(array, mid, high, metrics);
        }
        int pivot = array[high];
        int i = low - 1;
        for (int j = low; j < high; j++) {
            metrics.comparisons++;
            if (array[j] <= pivot) {
                i++;
                if (i != j) {
                    swap(array, i, j, metrics);
                }
            }
        }
        if (i + 1 != high) {
            swap(array, i + 1, high, metrics);
        }
        return i + 1;
    }

    private static void swap(int[] array, int i, int j, Metrics metrics) {
        int temp = array[i];
        array[i] = array[j];
        array[j] = temp;
        metrics.writesOrSwaps++;
    }

    public static List<AlgorithmMetadata> getMetadataList() {
        return List.of(
                new AlgorithmMetadata("Bubble Sort", "O(n)", "O(n^2)", "O(n^2)", "O(1)",
                        "Stable; early-exit optimization reaches O(n) on sorted input."),
                new AlgorithmMetadata("Selection Sort", "O(n^2)", "O(n^2)", "O(n^2)", "O(1)",
                        "Unstable; minimizes swaps (at most n-1 swaps)."),
                new AlgorithmMetadata("Insertion Sort", "O(n)", "O(n^2)", "O(n^2)", "O(1)",
                        "Stable; adaptive and very fast on nearly-sorted or small arrays."),
                new AlgorithmMetadata("Merge Sort", "O(n log n)", "O(n log n)", "O(n log n)", "O(n)",
                        "Stable divide-and-conquer with guaranteed O(n log n) time."),
                new AlgorithmMetadata("Quick Sort", "O(n log n)", "O(n log n)", "O(n^2)", "O(log n)",
                        "Unstable in-place; median-of-three pivot guards sorted inputs.")
        );
    }

    private static void validateNotNull(int[] array) {
        if (array == null) {
            throw new IllegalArgumentException("Array to sort must not be null.");
        }
    }
}
