package com.portfolio.algorithms;

import org.junit.jupiter.api.Test;

import java.util.Optional;

import static org.junit.jupiter.api.Assertions.*;

class StringAlgorithmsTest {

    @Test
    void reversePalindromeAnagramAndFrequencyOperations() {
        assertEquals("avaj", StringAlgorithms.reverse("java"));
        assertEquals("", StringAlgorithms.reverse(""));

        assertTrue(StringAlgorithms.isPalindrome("madam", false));
        assertFalse(StringAlgorithms.isPalindrome("Madam", false));
        assertTrue(StringAlgorithms.isPalindrome("A man, a plan, a canal: Panama", true));

        assertTrue(StringAlgorithms.areAnagrams("Listen", "Silent"));
        assertTrue(StringAlgorithms.areAnagrams("Astronomer", "Moon starer"));
        assertFalse(StringAlgorithms.areAnagrams("hello", "world"));

        assertEquals(Optional.of('w'), StringAlgorithms.firstNonRepeatingChar("swiss"));
        assertEquals(Optional.empty(), StringAlgorithms.firstNonRepeatingChar("aabb"));
        assertEquals("progamin", StringAlgorithms.removeDuplicates("programming"));
        assertEquals("Java Core Toolkit", StringAlgorithms.toTitleCase("jAVA cORE toolKIT"));

        StringAlgorithms.StringStats stats = StringAlgorithms.analyze("Java 17 Toolkit!");
        assertEquals(16, stats.length());
        assertEquals(5, stats.vowels());
        assertEquals(6, stats.consonants());
        assertEquals(2, stats.digits());
        assertEquals(2, stats.whitespace());
        assertEquals(1, stats.otherChars());
        assertEquals(3, stats.wordCount());
        assertEquals("Toolkit!", stats.longestWord());
    }

    @Test
    void nullInputsThrow() {
        assertThrows(IllegalArgumentException.class, () -> StringAlgorithms.reverse(null));
        assertThrows(IllegalArgumentException.class, () -> StringAlgorithms.areAnagrams(null, "abc"));
        assertThrows(IllegalArgumentException.class, () -> StringAlgorithms.analyze(null));
    }
}
