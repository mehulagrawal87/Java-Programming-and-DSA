package com.portfolio.datastructures;

import java.util.Arrays;

/**
 * Pure utility operations on primitive {@code int[]} arrays demonstrating
 * insertion, deletion, searching, reversal, rotation, and sorted merging.
 */
public final class ArrayToolkit {

    private ArrayToolkit() {
        // Utility class
    }

    /**
     * Returns a new array with {@code value} inserted at {@code index}.
     * Time: O(n), Space: O(n).
     */
    public static int[] insertAt(int[] array, int index, int value) {
        validateNotNull(array);
        if (index < 0 || index > array.length) {
            throw new IndexOutOfBoundsException("Index " + index + " out of bounds for length " + array.length);
        }
        int[] result = new int[array.length + 1];
        System.arraycopy(array, 0, result, 0, index);
        result[index] = value;
        System.arraycopy(array, index, result, index + 1, array.length - index);
        return result;
    }

    /**
     * Returns a new array with the element at {@code index} removed.
     * Time: O(n), Space: O(n).
     */
    public static int[] deleteAt(int[] array, int index) {
        validateNotEmpty(array);
        if (index < 0 || index >= array.length) {
            throw new IndexOutOfBoundsException("Index " + index + " out of bounds for length " + array.length);
        }
        int[] result = new int[array.length - 1];
        System.arraycopy(array, 0, result, 0, index);
        System.arraycopy(array, index + 1, result, index, array.length - index - 1);
        return result;
    }

    /**
     * Deletes the first occurrence of {@code value}, or throws if not found.
     * Time: O(n), Space: O(n).
     */
    public static int[] deleteValue(int[] array, int value) {
        int idx = indexOf(array, value);
        if (idx == -1) {
            throw new IllegalArgumentException("Value " + value + " not found in array.");
        }
        return deleteAt(array, idx);
    }

    /**
     * Returns the index of the first occurrence of {@code target}, or {@code -1}.
     * Time: O(n), Space: O(1).
     */
    public static int indexOf(int[] array, int target) {
        validateNotNull(array);
        for (int i = 0; i < array.length; i++) {
            if (array[i] == target) {
                return i;
            }
        }
        return -1;
    }

    /**
     * Returns a new array with elements in reverse order.
     * Time: O(n), Space: O(n).
     */
    public static int[] reverse(int[] array) {
        validateNotNull(array);
        int[] result = Arrays.copyOf(array, array.length);
        reverseRange(result, 0, result.length - 1);
        return result;
    }

    /**
     * Rotates the array left by {@code positions} steps using the three-reversal algorithm.
     * Time: O(n), Space: O(n) for returned copy.
     */
    public static int[] rotateLeft(int[] array, int positions) {
        validateNotNull(array);
        if (array.length <= 1) {
            return Arrays.copyOf(array, array.length);
        }
        int k = Math.floorMod(positions, array.length);
        int[] result = Arrays.copyOf(array, array.length);
        if (k == 0) {
            return result;
        }
        reverseRange(result, 0, k - 1);
        reverseRange(result, k, result.length - 1);
        reverseRange(result, 0, result.length - 1);
        return result;
    }

    /**
     * Rotates the array right by {@code positions} steps.
     * Time: O(n), Space: O(n).
     */
    public static int[] rotateRight(int[] array, int positions) {
        validateNotNull(array);
        if (array.length <= 1) {
            return Arrays.copyOf(array, array.length);
        }
        int k = Math.floorMod(positions, array.length);
        return rotateLeft(array, array.length - k);
    }

    /**
     * Finds the minimum element in a non-empty array.
     * Time: O(n), Space: O(1).
     */
    public static int findMin(int[] array) {
        validateNotEmpty(array);
        int min = array[0];
        for (int i = 1; i < array.length; i++) {
            if (array[i] < min) {
                min = array[i];
            }
        }
        return min;
    }

    /**
     * Finds the maximum element in a non-empty array.
     * Time: O(n), Space: O(1).
     */
    public static int findMax(int[] array) {
        validateNotEmpty(array);
        int max = array[0];
        for (int i = 1; i < array.length; i++) {
            if (array[i] > max) {
                max = array[i];
            }
        }
        return max;
    }

    /**
     * Finds the second-largest distinct element in a single pass.
     * Time: O(n), Space: O(1).
     */
    public static int findSecondLargest(int[] array) {
        validateNotNull(array);
        if (array.length < 2) {
            throw new IllegalArgumentException("Array must contain at least 2 elements.");
        }
        Integer largest = null;
        Integer second = null;
        for (int value : array) {
            if (largest == null || value > largest) {
                second = largest;
                largest = value;
            } else if (value < largest && (second == null || value > second)) {
                second = value;
            }
        }
        if (second == null) {
            throw new IllegalArgumentException("Array does not have a second distinct largest value.");
        }
        return second;
    }

    /**
     * Merges two ascending-sorted arrays into a single sorted array.
     * Time: O(n + m), Space: O(n + m).
     */
    public static int[] mergeSorted(int[] first, int[] second) {
        validateNotNull(first);
        validateNotNull(second);
        int[] merged = new int[first.length + second.length];
        int i = 0;
        int j = 0;
        int k = 0;
        while (i < first.length && j < second.length) {
            if (first[i] <= second[j]) {
                merged[k++] = first[i++];
            } else {
                merged[k++] = second[j++];
            }
        }
        while (i < first.length) {
            merged[k++] = first[i++];
        }
        while (j < second.length) {
            merged[k++] = second[j++];
        }
        return merged;
    }

    private static void reverseRange(int[] arr, int left, int right) {
        while (left < right) {
            int tmp = arr[left];
            arr[left] = arr[right];
            arr[right] = tmp;
            left++;
            right--;
        }
    }

    private static void validateNotNull(int[] array) {
        if (array == null) {
            throw new IllegalArgumentException("Array must not be null.");
        }
    }

    private static void validateNotEmpty(int[] array) {
        validateNotNull(array);
        if (array.length == 0) {
            throw new IllegalArgumentException("Array must not be empty.");
        }
    }
}
