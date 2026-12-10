package com.portfolio.algorithms;

import org.junit.jupiter.api.Test;

import java.util.Arrays;

import static org.junit.jupiter.api.Assertions.*;

class SortAlgorithmsTest {

    @Test
    void allSortingAlgorithmsSortNormalReverseDuplicatesAndEdgeArrays() {
        int[][] testInputs = {
                {64, 34, 25, 12, 22, 11, 90},
                {5, 4, 3, 2, 1},
                {1, 2, 3, 4, 5},
                {3, -1, 3, 0, -5, -1, 2},
                {42},
                {}
        };

        for (int[] input : testInputs) {
            int[] expected = Arrays.copyOf(input, input.length);
            Arrays.sort(expected);

            for (SortAlgorithms.SortType type : SortAlgorithms.SortType.values()) {
                SortAlgorithms.SortResult result = SortAlgorithms.sortWithMetrics(type, input);
                assertArrayEquals(expected, result.sortedArray(),
                        "Failed for " + type + " on input " + Arrays.toString(input));
            }
        }
    }

    @Test
    void inPlaceSortingMethodsAndNullGuards() {
        int[] arr = {9, 1, 5, 2};
        SortAlgorithms.quickSort(arr);
        assertArrayEquals(new int[]{1, 2, 5, 9}, arr);

        assertThrows(IllegalArgumentException.class, () -> SortAlgorithms.bubbleSort(null));
        assertThrows(IllegalArgumentException.class, () -> SortAlgorithms.selectionSort(null));
        assertThrows(IllegalArgumentException.class, () -> SortAlgorithms.insertionSort(null));
        assertThrows(IllegalArgumentException.class, () -> SortAlgorithms.mergeSort(null));
        assertThrows(IllegalArgumentException.class, () -> SortAlgorithms.quickSort(null));
        assertThrows(IllegalArgumentException.class, () -> SortAlgorithms.sortWithMetrics(null, new int[]{1}));
    }
}
