package com.portfolio.datastructures;

import java.util.ArrayList;
import java.util.List;
import java.util.NoSuchElementException;
import java.util.Objects;

/**
 * Generic Doubly Linked List implemented from scratch with O(1) insertion/deletion
 * at both ends, bidirectional indexed lookup, and forward/backward traversal.
 */
public class DoublyLinkedList<T> {

    private static final class Node<T> {
        private T data;
        private Node<T> prev;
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
            head.prev = node;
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
            node.prev = tail;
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
        Node<T> target = nodeAt(index);
        Node<T> node = new Node<>(value);
        node.prev = target.prev;
        node.next = target;
        target.prev.next = node;
        target.prev = node;
        size++;
    }

    public T deleteFirst() {
        if (isEmpty()) {
            throw new NoSuchElementException("Cannot delete from an empty DoublyLinkedList.");
        }
        T removed = head.data;
        head = head.next;
        size--;
        if (head == null) {
            tail = null;
        } else {
            head.prev = null;
        }
        return removed;
    }

    public T deleteLast() {
        if (isEmpty()) {
            throw new NoSuchElementException("Cannot delete from an empty DoublyLinkedList.");
        }
        T removed = tail.data;
        tail = tail.prev;
        size--;
        if (tail == null) {
            head = null;
        } else {
            tail.next = null;
        }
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
        Node<T> target = nodeAt(index);
        target.prev.next = target.next;
        target.next.prev = target.prev;
        size--;
        return target.data;
    }

    public boolean deleteValue(T value) {
        Node<T> current = head;
        while (current != null) {
            if (Objects.equals(current.data, value)) {
                if (current == head) {
                    deleteFirst();
                } else if (current == tail) {
                    deleteLast();
                } else {
                    current.prev.next = current.next;
                    current.next.prev = current.prev;
                    size--;
                }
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

    public List<T> toListForward() {
        List<T> items = new ArrayList<>(size);
        Node<T> current = head;
        while (current != null) {
            items.add(current.data);
            current = current.next;
        }
        return items;
    }

    public List<T> toListBackward() {
        List<T> items = new ArrayList<>(size);
        Node<T> current = tail;
        while (current != null) {
            items.add(current.data);
            current = current.prev;
        }
        return items;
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

    private Node<T> nodeAt(int index) {
        if (index < size / 2) {
            Node<T> current = head;
            for (int i = 0; i < index; i++) {
                current = current.next;
            }
            return current;
        }
        Node<T> current = tail;
        for (int i = size - 1; i > index; i--) {
            current = current.prev;
        }
        return current;
    }

    @Override
    public String toString() {
        StringBuilder sb = new StringBuilder("null <-> ");
        Node<T> current = head;
        while (current != null) {
            sb.append(current.data).append(" <-> ");
            current = current.next;
        }
        sb.append("null");
        return sb.toString();
    }
}
