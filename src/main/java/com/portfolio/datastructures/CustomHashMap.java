package com.portfolio.datastructures;

import java.util.ArrayList;
import java.util.List;
import java.util.Objects;

/**
 * Generic HashMap implemented from scratch using separate chaining and
 * automatic load-factor rehashing (0.75 threshold). Supports {@code null} keys and values.
 */
public class CustomHashMap<K, V> {

    private static final int DEFAULT_CAPACITY = 16;
    private static final float LOAD_FACTOR = 0.75f;

    /**
     * Immutable view of a key-value entry stored in the map.
     */
    public record Entry<K, V>(K key, V value) {
    }

    private static final class Node<K, V> {
        private final K key;
        private V value;
        private Node<K, V> next;

        private Node(K key, V value, Node<K, V> next) {
            this.key = key;
            this.value = value;
            this.next = next;
        }
    }

    private Node<K, V>[] buckets;
    private int size;

    @SuppressWarnings("unchecked")
    public CustomHashMap() {
        this.buckets = new Node[DEFAULT_CAPACITY];
    }

    @SuppressWarnings("unchecked")
    public CustomHashMap(int initialCapacity) {
        if (initialCapacity < 1) {
            throw new IllegalArgumentException("Initial capacity must be at least 1.");
        }
        this.buckets = new Node[initialCapacity];
    }

    /**
     * Associates {@code value} with {@code key}, returning the previous value or {@code null}.
     */
    public V put(K key, V value) {
        int index = bucketIndex(key, buckets.length);
        Node<K, V> current = buckets[index];
        while (current != null) {
            if (Objects.equals(current.key, key)) {
                V old = current.value;
                current.value = value;
                return old;
            }
            current = current.next;
        }

        buckets[index] = new Node<>(key, value, buckets[index]);
        size++;
        if (size > buckets.length * LOAD_FACTOR) {
            rehash();
        }
        return null;
    }

    /**
     * Returns the value mapped to {@code key}, or {@code null} if not present.
     */
    public V get(K key) {
        Node<K, V> node = findNode(key);
        return node == null ? null : node.value;
    }

    public V getOrDefault(K key, V defaultValue) {
        Node<K, V> node = findNode(key);
        return node == null ? defaultValue : node.value;
    }

    public boolean containsKey(K key) {
        return findNode(key) != null;
    }

    /**
     * Removes the entry for {@code key} if present, returning its previous value or {@code null}.
     */
    public V remove(K key) {
        int index = bucketIndex(key, buckets.length);
        Node<K, V> current = buckets[index];
        Node<K, V> prev = null;
        while (current != null) {
            if (Objects.equals(current.key, key)) {
                if (prev == null) {
                    buckets[index] = current.next;
                } else {
                    prev.next = current.next;
                }
                size--;
                return current.value;
            }
            prev = current;
            current = current.next;
        }
        return null;
    }

    public int size() {
        return size;
    }

    public int capacity() {
        return buckets.length;
    }

    public boolean isEmpty() {
        return size == 0;
    }

    @SuppressWarnings("unchecked")
    public void clear() {
        buckets = new Node[DEFAULT_CAPACITY];
        size = 0;
    }

    public List<K> keys() {
        List<K> result = new ArrayList<>(size);
        for (Node<K, V> bucket : buckets) {
            Node<K, V> current = bucket;
            while (current != null) {
                result.add(current.key);
                current = current.next;
            }
        }
        return result;
    }

    public List<Entry<K, V>> entries() {
        List<Entry<K, V>> result = new ArrayList<>(size);
        for (Node<K, V> bucket : buckets) {
            Node<K, V> current = bucket;
            while (current != null) {
                result.add(new Entry<>(current.key, current.value));
                current = current.next;
            }
        }
        return result;
    }

    /**
     * Formats non-empty hash buckets for inspecting distribution and collisions.
     */
    public String formatBuckets() {
        if (isEmpty()) {
            return "{empty}";
        }
        StringBuilder sb = new StringBuilder();
        for (int i = 0; i < buckets.length; i++) {
            Node<K, V> current = buckets[i];
            if (current != null) {
                sb.append("Bucket[").append(i).append("]: ");
                while (current != null) {
                    sb.append(current.key).append("=").append(current.value);
                    if (current.next != null) {
                        sb.append(" -> ");
                    }
                    current = current.next;
                }
                sb.append(System.lineSeparator());
            }
        }
        return sb.toString().trim();
    }

    private Node<K, V> findNode(K key) {
        int index = bucketIndex(key, buckets.length);
        Node<K, V> current = buckets[index];
        while (current != null) {
            if (Objects.equals(current.key, key)) {
                return current;
            }
            current = current.next;
        }
        return null;
    }

    private int bucketIndex(K key, int capacity) {
        if (key == null) {
            return 0;
        }
        int hash = key.hashCode();
        // Mix high bits down to reduce clustering, then mask sign bit safely
        int mixed = hash ^ (hash >>> 16);
        return (mixed & 0x7fffffff) % capacity;
    }

    @SuppressWarnings("unchecked")
    private void rehash() {
        Node<K, V>[] oldBuckets = buckets;
        int newCapacity = oldBuckets.length * 2;
        buckets = new Node[newCapacity];
        for (Node<K, V> head : oldBuckets) {
            Node<K, V> current = head;
            while (current != null) {
                Node<K, V> next = current.next;
                int newIdx = bucketIndex(current.key, newCapacity);
                current.next = buckets[newIdx];
                buckets[newIdx] = current;
                current = next;
            }
        }
    }

    @Override
    public String toString() {
        List<Entry<K, V>> all = entries();
        StringBuilder sb = new StringBuilder("{");
        for (int i = 0; i < all.size(); i++) {
            Entry<K, V> e = all.get(i);
            sb.append(e.key()).append("=").append(e.value());
            if (i < all.size() - 1) {
                sb.append(", ");
            }
        }
        sb.append("}");
        return sb.toString();
    }
}
