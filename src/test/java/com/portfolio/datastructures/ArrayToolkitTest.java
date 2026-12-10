package com.portfolio.datastructures;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class ArrayToolkitTest {

    @Test
    void insertAndDeleteAtValidIndices() {
        int[] base = {10, 20, 30};
        int[] inserted = ArrayToolkit.insertAt(base, 1, 15);
        assertArrayEquals(new int[]{10, 15, 20, 30}, inserted);

        int[] deleted = ArrayToolkit.deleteAt(inserted, 2);
        assertArrayEquals(new int[]{10, 15, 30}, deleted);

        int[] deletedByVal = ArrayToolkit.deleteValue(deleted, 15);
        assertArrayEquals(new int[]{10, 30}, deletedByVal);
    }

    @Test
    void reverseAndRotationsHandleEdgeCases() {
        assertArrayEquals(new int[]{4, 3, 2, 1}, ArrayToolkit.reverse(new int[]{1, 2, 3, 4}));
        assertArrayEquals(new int[]{3, 4, 5, 1, 2}, ArrayToolkit.rotateLeft(new int[]{1, 2, 3, 4, 5}, 2));
        assertArrayEquals(new int[]{4, 5, 1, 2, 3}, ArrayToolkit.rotateRight(new int[]{1, 2, 3, 4, 5}, 2));
        // Rotation larger than array length & negative rotation
        assertArrayEquals(new int[]{2, 3, 1}, ArrayToolkit.rotateLeft(new int[]{1, 2, 3}, 4));
        assertArrayEquals(new int[]{3, 1, 2}, ArrayToolkit.rotateLeft(new int[]{1, 2, 3}, -1));
        assertArrayEquals(new int[]{}, ArrayToolkit.rotateLeft(new int[]{}, 3));
    }

    @Test
    void minMaxSecondLargestAndMergeSorted() {
        int[] arr = {42, 7, 42, -5, 19};
        assertEquals(-5, ArrayToolkit.findMin(arr));
        assertEquals(42, ArrayToolkit.findMax(arr));
        assertEquals(19, ArrayToolkit.findSecondLargest(arr));
        assertEquals(1, ArrayToolkit.indexOf(arr, 7));
        assertEquals(-1, ArrayToolkit.indexOf(arr, 999));

        int[] merged = ArrayToolkit.mergeSorted(new int[]{1, 4, 9}, new int[]{2, 4, 10, 12});
        assertArrayEquals(new int[]{1, 2, 4, 4, 9, 10, 12}, merged);
    }

    @Test
    void invalidInputsThrowAppropriateExceptions() {
        assertThrows(IllegalArgumentException.class, () -> ArrayToolkit.insertAt(null, 0, 1));
        assertThrows(IndexOutOfBoundsException.class, () -> ArrayToolkit.insertAt(new int[]{1, 2}, 3, 9));
        assertThrows(IllegalArgumentException.class, () -> ArrayToolkit.deleteAt(new int[]{}, 0));
        assertThrows(IndexOutOfBoundsException.class, () -> ArrayToolkit.deleteAt(new int[]{1}, 1));
        assertThrows(IllegalArgumentException.class, () -> ArrayToolkit.deleteValue(new int[]{1, 2}, 99));
        assertThrows(IllegalArgumentException.class, () -> ArrayToolkit.findSecondLargest(new int[]{5, 5, 5}));
    }
}
