package com.portfolio.datastructures;

import org.junit.jupiter.api.Test;

import java.util.List;
import java.util.NoSuchElementException;

import static org.junit.jupiter.api.Assertions.*;

class CustomStackTest {

    @Test
    void pushPopPeekResizeAndSearch() {
        CustomStack<Integer> stack = new CustomStack<>(2);
        assertTrue(stack.isEmpty());

        for (int i = 1; i <= 10; i++) {
            stack.push(i);
        }
        assertEquals(10, stack.size());
        assertEquals(10, stack.peek());
        assertEquals(1, stack.search(10));
        assertEquals(10, stack.search(1));
        assertEquals(-1, stack.search(999));
        assertEquals(List.of(10, 9, 8, 7, 6, 5, 4, 3, 2, 1), stack.toListTopToBottom());

        assertEquals(10, stack.pop());
        assertEquals(9, stack.peek());
        stack.clear();
        assertTrue(stack.isEmpty());
    }

    @Test
    void balancedBracketsValidation() {
        assertTrue(CustomStack.isBalancedBrackets("{[()]}"));
        assertTrue(CustomStack.isBalancedBrackets("((a + b) * [c - d])"));
        assertTrue(CustomStack.isBalancedBrackets(""));
        assertFalse(CustomStack.isBalancedBrackets("([)]"));
        assertFalse(CustomStack.isBalancedBrackets("((()"));
        assertFalse(CustomStack.isBalancedBrackets("}"));
        assertThrows(IllegalArgumentException.class, () -> CustomStack.isBalancedBrackets(null));
    }

    @Test
    void underflowAndBadCapacityThrow() {
        CustomStack<String> stack = new CustomStack<>();
        assertThrows(NoSuchElementException.class, stack::pop);
        assertThrows(NoSuchElementException.class, stack::peek);
        assertThrows(IllegalArgumentException.class, () -> new CustomStack<>(0));
    }
}
