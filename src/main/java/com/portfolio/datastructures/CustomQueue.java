package com.portfolio.datastructures;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.NoSuchElementException;
import java.util.Objects;

/**
 * Generic FIFO Queue implemented from scratch using a dynamically resizing
 * circular array buffer for amortized O(1) enqueue and O(1) dequeue.
 */
public class CustomQueue<T> {

    private static final int DEFAULT_CAPACITY = 8;

    private Object[] elements;
    private int front;
    private int rear;
    private int size;

    public CustomQueue() {
        this(DEFAULT_CAPACITY);
    }

    public CustomQueue(int initialCapacity) {
        if (initialCapacity < 1) {
            throw new IllegalArgumentException("Initial capacity must be at least 1.");
        }
        this.elements = new Object[initialCapacity];
    }

    public void enqueue(T value) {
        if (size == elements.length) {
            grow();
        }
        elements[rear] = value;
        rear = (rear + 1) % elements.length;
        size++;
    }

    @SuppressWarnings("unchecked")
    public T dequeue() {
        if (isEmpty()) {
            throw new NoSuchElementException("Queue underflow: cannot dequeue from an empty queue.");
        }
        T value = (T) elements[front];
        elements[front] = null; // Avoid loitering
        front = (front + 1) % elements.length;
        size--;
        return value;
    }

    @SuppressWarnings("unchecked")
    public T peek() {
        if (isEmpty()) {
            throw new NoSuchElementException("Queue is empty: nothing to peek.");
        }
        return (T) elements[front];
    }

    @SuppressWarnings("unchecked")
    public boolean contains(T value) {
        for (int i = 0; i < size; i++) {
            int idx = (front + i) % elements.length;
            if (Objects.equals(elements[idx], value)) {
                return true;
            }
        }
        return false;
    }

    public int size() {
        return size;
    }

    public boolean isEmpty() {
        return size == 0;
    }

    public void clear() {
        Arrays.fill(elements, null);
        front = 0;
        rear = 0;
        size = 0;
    }

    @SuppressWarnings("unchecked")
    public List<T> toList() {
        List<T> items = new ArrayList<>(size);
        for (int i = 0; i < size; i++) {
            int idx = (front + i) % elements.length;
            items.add((T) elements[idx]);
        }
        return items;
    }

    private void grow() {
        int newCapacity = elements.length * 2;
        Object[] resized = new Object[newCapacity];
        for (int i = 0; i < size; i++) {
            resized[i] = elements[(front + i) % elements.length];
        }
        elements = resized;
        front = 0;
        rear = size;
    }

    @Override
    public String toString() {
        return "Front -> " + toList() + " <- Rear";
    }
}
