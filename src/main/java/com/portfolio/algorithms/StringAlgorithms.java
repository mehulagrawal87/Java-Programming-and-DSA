package com.portfolio.algorithms;

import java.util.HashMap;
import java.util.HashSet;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.Optional;
import java.util.Set;

/**
 * Pure string manipulation and algorithmic problems (reversal, palindrome,
 * anagram verification, character frequency, deduplication, and text metrics).
 */
public final class StringAlgorithms {

    /**
     * Immutable summary of text characteristics.
     */
    public record StringStats(
            int length,
            int vowels,
            int consonants,
            int digits,
            int whitespace,
            int otherChars,
            int wordCount,
            String longestWord) {
    }

    private StringAlgorithms() {
        // Utility class
    }

    /**
     * Reverses a string using an in-place char array two-pointer swap.
     * Time: O(n), Space: O(n).
     */
    public static String reverse(String input) {
        validateNotNull(input);
        char[] chars = input.toCharArray();
        int left = 0;
        int right = chars.length - 1;
        while (left < right) {
            char tmp = chars[left];
            chars[left] = chars[right];
            chars[right] = tmp;
            left++;
            right--;
        }
        return new String(chars);
    }

    /**
     * Checks if {@code input} is a palindrome.
     *
     * @param input                     input string
     * @param ignoreCaseAndNonAlnum     when {@code true}, ignores punctuation/whitespace and letter case
     * @return {@code true} if palindrome
     */
    public static boolean isPalindrome(String input, boolean ignoreCaseAndNonAlnum) {
        validateNotNull(input);
        int left = 0;
        int right = input.length() - 1;
        while (left < right) {
            char l = input.charAt(left);
            char r = input.charAt(right);
            if (ignoreCaseAndNonAlnum) {
                if (!Character.isLetterOrDigit(l)) {
                    left++;
                    continue;
                }
                if (!Character.isLetterOrDigit(r)) {
                    right--;
                    continue;
                }
                l = Character.toLowerCase(l);
                r = Character.toLowerCase(r);
            }
            if (l != r) {
                return false;
            }
            left++;
            right--;
        }
        return true;
    }

    /**
     * Checks whether two strings are anagrams (ignoring whitespace and letter case).
     * Time: O(n), Space: O(k) where k is distinct character count.
     */
    public static boolean areAnagrams(String first, String second) {
        if (first == null || second == null) {
            throw new IllegalArgumentException("Strings must not be null.");
        }
        Map<Character, Integer> counts = new HashMap<>();
        for (int i = 0; i < first.length(); i++) {
            char ch = first.charAt(i);
            if (!Character.isWhitespace(ch)) {
                char normalized = Character.toLowerCase(ch);
                counts.merge(normalized, 1, Integer::sum);
            }
        }
        for (int i = 0; i < second.length(); i++) {
            char ch = second.charAt(i);
            if (!Character.isWhitespace(ch)) {
                char normalized = Character.toLowerCase(ch);
                Integer current = counts.get(normalized);
                if (current == null) {
                    return false;
                }
                if (current == 1) {
                    counts.remove(normalized);
                } else {
                    counts.put(normalized, current - 1);
                }
            }
        }
        return counts.isEmpty();
    }

    /**
     * Computes character frequencies preserving first-appearance order.
     * Time: O(n), Space: O(k).
     */
    public static Map<Character, Integer> characterFrequencies(String input) {
        validateNotNull(input);
        Map<Character, Integer> map = new LinkedHashMap<>();
        for (int i = 0; i < input.length(); i++) {
            map.merge(input.charAt(i), 1, Integer::sum);
        }
        return map;
    }

    /**
     * Finds the first character with frequency 1 in {@code input}.
     * Time: O(n), Space: O(k).
     */
    public static Optional<Character> firstNonRepeatingChar(String input) {
        validateNotNull(input);
        Map<Character, Integer> counts = characterFrequencies(input);
        for (Map.Entry<Character, Integer> entry : counts.entrySet()) {
            if (entry.getValue() == 1) {
                return Optional.of(entry.getKey());
            }
        }
        return Optional.empty();
    }

    /**
     * Removes duplicate characters while preserving first-seen order.
     * Time: O(n), Space: O(n).
     */
    public static String removeDuplicates(String input) {
        validateNotNull(input);
        Set<Character> seen = new HashSet<>();
        StringBuilder sb = new StringBuilder(input.length());
        for (int i = 0; i < input.length(); i++) {
            char ch = input.charAt(i);
            if (seen.add(ch)) {
                sb.append(ch);
            }
        }
        return sb.toString();
    }

    /**
     * Converts whitespace-delimited words to Title Case.
     * Time: O(n), Space: O(n).
     */
    public static String toTitleCase(String input) {
        validateNotNull(input);
        StringBuilder sb = new StringBuilder(input.length());
        boolean capitalizeNext = true;
        for (int i = 0; i < input.length(); i++) {
            char ch = input.charAt(i);
            if (Character.isWhitespace(ch)) {
                sb.append(ch);
                capitalizeNext = true;
            } else if (capitalizeNext) {
                sb.append(Character.toTitleCase(ch));
                capitalizeNext = false;
            } else {
                sb.append(Character.toLowerCase(ch));
            }
        }
        return sb.toString();
    }

    /**
     * Analyzes character classes, word count, and longest word in {@code input}.
     * Time: O(n), Space: O(n).
     */
    public static StringStats analyze(String input) {
        validateNotNull(input);
        int vowels = 0;
        int consonants = 0;
        int digits = 0;
        int whitespace = 0;
        int other = 0;

        for (int i = 0; i < input.length(); i++) {
            char ch = input.charAt(i);
            if (Character.isWhitespace(ch)) {
                whitespace++;
            } else if (Character.isDigit(ch)) {
                digits++;
            } else if (Character.isLetter(ch)) {
                char lower = Character.toLowerCase(ch);
                if (lower == 'a' || lower == 'e' || lower == 'i' || lower == 'o' || lower == 'u') {
                    vowels++;
                } else {
                    consonants++;
                }
            } else {
                other++;
            }
        }

        String trimmed = input.trim();
        int wordCount = 0;
        String longestWord = "";
        if (!trimmed.isEmpty()) {
            String[] words = trimmed.split("\\s+");
            wordCount = words.length;
            for (String word : words) {
                if (word.length() > longestWord.length()) {
                    longestWord = word;
                }
            }
        }
        return new StringStats(input.length(), vowels, consonants, digits, whitespace, other, wordCount, longestWord);
    }

    private static void validateNotNull(String input) {
        if (input == null) {
            throw new IllegalArgumentException("Input string must not be null.");
        }
    }
}
