package com.portfolio.datastructures;

import org.junit.jupiter.api.Test;

import java.util.List;
import java.util.NoSuchElementException;

import static org.junit.jupiter.api.Assertions.*;

class DoublyLinkedListTest {

    @Test
    void bidirectionalInsertionsDeletionsAndTraversals() {
        DoublyLinkedList<String> list = new DoublyLinkedList<>();
        list.insertFirst("B");
        list.insertLast("D");
        list.insertAt(1, "C");
        list.insertFirst("A");

        assertEquals(List.of("A", "B", "C", "D"), list.toListForward());
        assertEquals(List.of("D", "C", "B", "A"), list.toListBackward());
        assertEquals("C", list.get(2));

        assertEquals("A", list.deleteFirst());
        assertEquals("D", list.deleteLast());
        assertEquals(List.of("B", "C"), list.toListForward());
        assertEquals(List.of("C", "B"), list.toListBackward());

        list.insertLast("E");
        assertEquals("C", list.deleteAt(1));
        assertEquals(List.of("B", "E"), list.toListForward());
        assertTrue(list.deleteValue("E"));
        assertEquals(List.of("B"), list.toListBackward());
    }

    @Test
    void invalidOperationsThrow() {
        DoublyLinkedList<Integer> list = new DoublyLinkedList<>();
        assertThrows(NoSuchElementException.class, list::deleteFirst);
        assertThrows(NoSuchElementException.class, list::deleteLast);
        assertThrows(IndexOutOfBoundsException.class, () -> list.deleteAt(0));
        assertThrows(IndexOutOfBoundsException.class, () -> list.insertAt(-1, 5));
    }
}
