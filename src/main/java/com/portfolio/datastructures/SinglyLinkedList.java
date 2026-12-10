package com.portfolio.datastructures;

import java.util.ArrayList;
import java.util.List;
import java.util.NoSuchElementException;
import java.util.Objects;

/**
 * Generic Singly Linked List implemented from scratch with head and tail pointers.
 * Supports O(1) head/tail insertions, O(n) positional mutations, in-place reversal,
 * and Floyd's slow/fast middle lookup.
 */
public class SinglyLinkedList<T> {

    private static final class Node<T> {
        private T data;
        private Node<T> next;

        private Node(T data) {
            this.data = data;
        }
    }

    private Node<T> head;
    private Node<T> tail;
    private int size;

    public void insertFirst(T value) {
        Node<T> node = new Node<>(value);
        if (isEmpty()) {
            head = node;
            tail = node;
        } else {
            node.next = head;
            head = node;
        }
        size++;
    }

    public void insertLast(T value) {
        Node<T> node = new Node<>(value);
        if (isEmpty()) {
            head = node;
            tail = node;
        } else {
            tail.next = node;
            tail = node;
        }
        size++;
    }

    public void insertAt(int index, T value) {
        if (index < 0 || index > size) {
            throw new IndexOutOfBoundsException("Index " + index + " out of bounds for size " + size);
        }
        if (index == 0) {
            insertFirst(value);
            return;
        }
        if (index == size) {
            insertLast(value);
            return;
        }
        Node<T> prev = nodeAt(index - 1);
        Node<T> node = new Node<>(value);
        node.next = prev.next;
        prev.next = node;
        size++;
    }

    public T deleteFirst() {
        if (isEmpty()) {
            throw new NoSuchElementException("Cannot delete from an empty SinglyLinkedList.");
        }
        T removed = head.data;
        head = head.next;
        size--;
        if (head == null) {
            tail = null;
        }
        return removed;
    }

    public T deleteLast() {
        if (isEmpty()) {
            throw new NoSuchElementException("Cannot delete from an empty SinglyLinkedList.");
        }
        if (size == 1) {
            return deleteFirst();
        }
        Node<T> prev = nodeAt(size - 2);
        T removed = tail.data;
        prev.next = null;
        tail = prev;
        size--;
        return removed;
    }

    public T deleteAt(int index) {
        if (index < 0 || index >= size) {
            throw new IndexOutOfBoundsException("Index " + index + " out of bounds for size " + size);
        }
        if (index == 0) {
            return deleteFirst();
        }
        if (index == size - 1) {
            return deleteLast();
        }
        Node<T> prev = nodeAt(index - 1);
        T removed = prev.next.data;
        prev.next = prev.next.next;
        size--;
        return removed;
    }

    /**
     * Deletes the first node matching {@code value}.
     *
     * @return {@code true} if a node was removed
     */
    public boolean deleteValue(T value) {
        if (isEmpty()) {
            return false;
        }
        if (Objects.equals(head.data, value)) {
            deleteFirst();
            return true;
        }
        Node<T> current = head;
        while (current.next != null) {
            if (Objects.equals(current.next.data, value)) {
                if (current.next == tail) {
                    tail = current;
                }
                current.next = current.next.next;
                size--;
                return true;
            }
            current = current.next;
        }
        return false;
    }

    public T get(int index) {
        if (index < 0 || index >= size) {
            throw new IndexOutOfBoundsException("Index " + index + " out of bounds for size " + size);
        }
        return nodeAt(index).data;
    }

    public int indexOf(T value) {
        Node<T> current = head;
        int idx = 0;
        while (current != null) {
            if (Objects.equals(current.data, value)) {
                return idx;
            }
            current = current.next;
            idx++;
        }
        return -1;
    }

    public boolean contains(T value) {
        return indexOf(value) != -1;
    }

    /**
     * Reverses the linked list in-place in O(n) time and O(1) auxiliary space.
     */
    public void reverse() {
        if (size <= 1) {
            return;
        }
        Node<T> prev = null;
        Node<T> current = head;
        tail = head;
        while (current != null) {
            Node<T> next = current.next;
            current.next = prev;
            prev = current;
            current = next;
        }
        head = prev;
    }

    /**
     * Finds the middle element using Floyd's slow/fast two-pointer technique.
     * For even-sized lists, returns the second middle element.
     */
    public T findMiddle() {
        if (isEmpty()) {
            throw new NoSuchElementException("List is empty.");
        }
        Node<T> slow = head;
        Node<T> fast = head;
        while (fast != null && fast.next != null) {
            slow = slow.next;
            fast = fast.next.next;
        }
        return slow.data;
    }

    public int size() {
        return size;
    }

    public boolean isEmpty() {
        return size == 0;
    }

    public void clear() {
        head = null;
        tail = null;
        size = 0;
    }

    public List<T> toList() {
        List<T> items = new ArrayList<>(size);
        Node<T> current = head;
        while (current != null) {
            items.add(current.data);
            current = current.next;
        }
        return items;
    }

    private Node<T> nodeAt(int index) {
        Node<T> current = head;
        for (int i = 0; i < index; i++) {
            current = current.next;
        }
        return current;
    }

    @Override
    public String toString() {
        StringBuilder sb = new StringBuilder();
        Node<T> current = head;
        while (current != null) {
            sb.append(current.data).append(" -> ");
            current = current.next;
        }
        sb.append("null");
        return sb.toString();
    }
}
