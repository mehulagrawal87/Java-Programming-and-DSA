package com.portfolio.datastructures;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.NoSuchElementException;
import java.util.Objects;

/**
 * Generic LIFO Stack backed by a dynamically resizing array.
 * Also includes a classic Stack application: balanced bracket validation.
 */
public class CustomStack<T> {

    private static final int DEFAULT_CAPACITY = 8;

    private Object[] elements;
    private int size;

    public CustomStack() {
        this(DEFAULT_CAPACITY);
    }

    public CustomStack(int initialCapacity) {
        if (initialCapacity < 1) {
            throw new IllegalArgumentException("Initial capacity must be at least 1.");
        }
        this.elements = new Object[initialCapacity];
    }

    public void push(T value) {
        ensureCapacity(size + 1);
        elements[size++] = value;
    }

    @SuppressWarnings("unchecked")
    public T pop() {
        if (isEmpty()) {
            throw new NoSuchElementException("Stack underflow: cannot pop from an empty stack.");
        }
        T value = (T) elements[--size];
        elements[size] = null; // Avoid loitering for garbage collection
        return value;
    }

    @SuppressWarnings("unchecked")
    public T peek() {
        if (isEmpty()) {
            throw new NoSuchElementException("Stack is empty: nothing to peek.");
        }
        return (T) elements[size - 1];
    }

    /**
     * Returns 1-based position from the top of the stack, or {@code -1} if absent.
     */
    public int search(T value) {
        for (int i = size - 1, dist = 1; i >= 0; i--, dist++) {
            if (Objects.equals(elements[i], value)) {
                return dist;
            }
        }
        return -1;
    }

    public int size() {
        return size;
    }

    public boolean isEmpty() {
        return size == 0;
    }

    public void clear() {
        Arrays.fill(elements, 0, size, null);
        size = 0;
    }

    @SuppressWarnings("unchecked")
    public List<T> toListTopToBottom() {
        List<T> items = new ArrayList<>(size);
        for (int i = size - 1; i >= 0; i--) {
            items.add((T) elements[i]);
        }
        return items;
    }

    /**
     * Practical stack application: checks whether parentheses/brackets/braces
     * in {@code expression} are properly balanced.
     */
    public static boolean isBalancedBrackets(String expression) {
        if (expression == null) {
            throw new IllegalArgumentException("Expression must not be null.");
        }
        CustomStack<Character> stack = new CustomStack<>();
        for (int i = 0; i < expression.length(); i++) {
            char ch = expression.charAt(i);
            if (ch == '(' || ch == '[' || ch == '{') {
                stack.push(ch);
            } else if (ch == ')' || ch == ']' || ch == '}') {
                if (stack.isEmpty()) {
                    return false;
                }
                char open = stack.pop();
                if (!matches(open, ch)) {
                    return false;
                }
            }
        }
        return stack.isEmpty();
    }

    private static boolean matches(char open, char close) {
        return (open == '(' && close == ')')
                || (open == '[' && close == ']')
                || (open == '{' && close == '}');
    }

    private void ensureCapacity(int minCapacity) {
        if (minCapacity > elements.length) {
            int newCapacity = Math.max(elements.length * 2, minCapacity);
            elements = Arrays.copyOf(elements, newCapacity);
        }
    }

    @Override
    public String toString() {
        return "Top -> " + toListTopToBottom();
    }
}
