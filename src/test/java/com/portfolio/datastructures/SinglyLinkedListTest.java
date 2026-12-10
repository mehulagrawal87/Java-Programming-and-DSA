package com.portfolio.datastructures;

import org.junit.jupiter.api.Test;

import java.util.List;
import java.util.NoSuchElementException;

import static org.junit.jupiter.api.Assertions.*;

class SinglyLinkedListTest {

    @Test
    void insertionsDeletionsAndSearchWorkCorrectly() {
        SinglyLinkedList<Integer> list = new SinglyLinkedList<>();
        assertTrue(list.isEmpty());

        list.insertFirst(20);
        list.insertLast(40);
        list.insertAt(1, 30);
        list.insertFirst(10);
        assertEquals(List.of(10, 20, 30, 40), list.toList());
        assertEquals(4, list.size());

        assertTrue(list.contains(30));
        assertEquals(2, list.indexOf(30));
        assertEquals(-1, list.indexOf(99));

        assertEquals(10, list.deleteFirst());
        assertEquals(40, list.deleteLast());
        assertTrue(list.deleteValue(20));
        assertFalse(list.deleteValue(999));
        assertEquals(List.of(30), list.toList());
        assertEquals(30, list.deleteAt(0));
        assertTrue(list.isEmpty());
    }

    @Test
    void reverseAndFindMiddleWorkOnOddAndSingleLists() {
        SinglyLinkedList<Integer> list = new SinglyLinkedList<>();
        list.insertLast(1);
        list.insertLast(2);
        list.insertLast(3);
        list.insertLast(4);
        list.insertLast(5);

        assertEquals(3, list.findMiddle());
        list.reverse();
        assertEquals(List.of(5, 4, 3, 2, 1), list.toList());
        assertEquals(5, list.get(0));
        assertEquals(1, list.get(4));

        // Tail pointer remains valid after reverse
        list.insertLast(0);
        assertEquals(List.of(5, 4, 3, 2, 1, 0), list.toList());
    }

    @Test
    void emptyAndOutOfBoundsOperationsThrow() {
        SinglyLinkedList<String> list = new SinglyLinkedList<>();
        assertThrows(NoSuchElementException.class, list::deleteFirst);
        assertThrows(NoSuchElementException.class, list::deleteLast);
        assertThrows(NoSuchElementException.class, list::findMiddle);
        assertThrows(IndexOutOfBoundsException.class, () -> list.insertAt(1, "x"));
        assertThrows(IndexOutOfBoundsException.class, () -> list.get(0));
    }
}
