package com.portfolio.datastructures;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class CustomHashMapTest {

    @Test
    void putGetUpdateRemoveAndNullSupport() {
        CustomHashMap<String, Integer> map = new CustomHashMap<>();
        assertTrue(map.isEmpty());

        assertNull(map.put("alpha", 1));
        assertNull(map.put("beta", 2));
        assertNull(map.put(null, 99));
        assertEquals(1, map.put("alpha", 10));

        assertEquals(3, map.size());
        assertEquals(10, map.get("alpha"));
        assertEquals(99, map.get(null));
        assertEquals(42, map.getOrDefault("missing", 42));
        assertTrue(map.containsKey("beta"));

        assertEquals(2, map.remove("beta"));
        assertNull(map.remove("beta"));
        assertFalse(map.containsKey("beta"));
        assertEquals(2, map.size());
    }

    @Test
    void rehashingPreservesAllEntriesWhenLoadFactorExceeded() {
        CustomHashMap<Integer, String> map = new CustomHashMap<>(4);
        for (int i = 0; i < 30; i++) {
            map.put(i, "val-" + i);
        }
        assertTrue(map.capacity() > 4);
        assertEquals(30, map.size());
        for (int i = 0; i < 30; i++) {
            assertEquals("val-" + i, map.get(i));
        }
    }

    @Test
    void invalidCapacityThrows() {
        assertThrows(IllegalArgumentException.class, () -> new CustomHashMap<>(0));
    }
}
