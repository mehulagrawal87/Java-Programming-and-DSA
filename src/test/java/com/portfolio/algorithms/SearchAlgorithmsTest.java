package com.portfolio.algorithms;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class SearchAlgorithmsTest {

    @Test
    void linearAndBinarySearchFindTargetsAndHandleMissingValues() {
        int[] unsorted = {42, 7, 19, -3, 100};
        assertEquals(2, SearchAlgorithms.linearSearch(unsorted, 19));
        assertEquals(-1, SearchAlgorithms.linearSearch(unsorted, 55));

        int[] sorted = {-10, 0, 4, 12, 25, 38, 99};
        assertEquals(0, SearchAlgorithms.binarySearchIterative(sorted, -10));
        assertEquals(6, SearchAlgorithms.binarySearchIterative(sorted, 99));
        assertEquals(3, SearchAlgorithms.binarySearchRecursive(sorted, 12));
        assertEquals(-1, SearchAlgorithms.binarySearchIterative(sorted, 15));
        assertEquals(-1, SearchAlgorithms.binarySearchRecursive(sorted, 15));
    }

    @Test
    void emptySingleElementAndNullEdgeCases() {
        assertEquals(-1, SearchAlgorithms.linearSearch(new int[]{}, 1));
        assertEquals(-1, SearchAlgorithms.binarySearchIterative(new int[]{}, 1));
        assertEquals(0, SearchAlgorithms.binarySearchRecursive(new int[]{7}, 7));
        assertTrue(SearchAlgorithms.isSortedAscending(new int[]{1, 2, 2, 5}));
        assertFalse(SearchAlgorithms.isSortedAscending(new int[]{1, 5, 2}));

        assertThrows(IllegalArgumentException.class, () -> SearchAlgorithms.linearSearch(null, 1));
        assertThrows(IllegalArgumentException.class, () -> SearchAlgorithms.binarySearchIterative(null, 1));
        assertThrows(IllegalArgumentException.class, () -> SearchAlgorithms.binarySearchRecursive(null, 1));
    }
}
