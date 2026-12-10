package com.portfolio.datastructures;

import org.junit.jupiter.api.Test;

import java.util.List;
import java.util.NoSuchElementException;

import static org.junit.jupiter.api.Assertions.*;

class CustomQueueTest {

    @Test
    void circularWrapAroundAndDynamicResizeWorkCorrectly() {
        CustomQueue<Integer> queue = new CustomQueue<>(3);
        queue.enqueue(1);
        queue.enqueue(2);
        assertEquals(1, queue.dequeue());
        queue.enqueue(3);
        queue.enqueue(4); // wraps around circular buffer
        assertEquals(List.of(2, 3, 4), queue.toList());

        // Triggers resize while maintaining FIFO order across wrapped boundary
        queue.enqueue(5);
        queue.enqueue(6);
        assertEquals(5, queue.size());
        assertEquals(List.of(2, 3, 4, 5, 6), queue.toList());
        assertTrue(queue.contains(5));
        assertFalse(queue.contains(99));

        assertEquals(2, queue.peek());
        assertEquals(2, queue.dequeue());
        assertEquals(3, queue.dequeue());
        queue.clear();
        assertTrue(queue.isEmpty());
    }

    @Test
    void underflowAndBadCapacityThrow() {
        CustomQueue<String> queue = new CustomQueue<>();
        assertThrows(NoSuchElementException.class, queue::dequeue);
        assertThrows(NoSuchElementException.class, queue::peek);
        assertThrows(IllegalArgumentException.class, () -> new CustomQueue<>(0));
    }
}
