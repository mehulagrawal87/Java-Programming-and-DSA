package com.portfolio.menu;

import com.portfolio.algorithms.StringAlgorithms;
import com.portfolio.utilities.ConsolePrinter;
import com.portfolio.utilities.InputReader;

import java.util.Map;
import java.util.Optional;

/**
 * Interactive menu for String Operations and classic string interview algorithms.
 */
public class StringMenu implements MenuHandler {

    @Override
    public String getTitle() {
        return "String Operations";
    }

    @Override
    public void handle(InputReader input) {
        while (true) {
            ConsolePrinter.printMenu(
                    "STRING OPERATIONS",
                    "Reverse String",
                    "Palindrome Check (Exact & Normalized)",
                    "Anagram Check Between Two Strings",
                    "Character Frequency Count & First Non-Repeating Character",
                    "Remove Duplicate Characters & Convert to Title Case",
                    "Full Text Analytics (Vowels, Consonants, Digits, Words)"
            );
            int choice = input.readIntInRange("Select an option: ", 0, 6);
            switch (choice) {
                case 0 -> {
                    return;
                }
                case 1 -> {
                    String text = input.readNonEmptyString("Enter a string to reverse: ");
                    ConsolePrinter.printSuccess("Reversed: " + StringAlgorithms.reverse(text));
                }
                case 2 -> {
                    String text = input.readNonEmptyString("Enter a string/phrase (e.g., A man, a plan, a canal: Panama): ");
                    boolean exact = StringAlgorithms.isPalindrome(text, false);
                    boolean normalized = StringAlgorithms.isPalindrome(text, true);
                    System.out.println("  Exact match palindrome      : " + exact);
                    System.out.println("  Ignoring case & punctuation : " + normalized);
                }
                case 3 -> {
                    String first = input.readNonEmptyString("Enter first string: ");
                    String second = input.readNonEmptyString("Enter second string: ");
                    boolean anagram = StringAlgorithms.areAnagrams(first, second);
                    ConsolePrinter.printInfo(anagram
                            ? "Yes, they are anagrams!"
                            : "No, they are not anagrams.");
                }
                case 4 -> {
                    String text = input.readNonEmptyString("Enter text: ");
                    Map<Character, Integer> freq = StringAlgorithms.characterFrequencies(text);
                    Optional<Character> unique = StringAlgorithms.firstNonRepeatingChar(text);
                    System.out.println("  Frequencies: " + freq);
                    System.out.println("  First non-repeating char: "
                            + unique.map(ch -> "'" + ch + "'").orElse("None"));
                }
                case 5 -> {
                    String text = input.readNonEmptyString("Enter text: ");
                    System.out.println("  Without duplicates: " + StringAlgorithms.removeDuplicates(text));
                    System.out.println("  Title Case        : " + StringAlgorithms.toTitleCase(text));
                }
                case 6 -> {
                    String text = input.readNonEmptyString("Enter a sentence to analyze: ");
                    StringAlgorithms.StringStats stats = StringAlgorithms.analyze(text);
                    System.out.printf("  Length=%d, Words=%d, LongestWord='%s'%n",
                            stats.length(), stats.wordCount(), stats.longestWord());
                    System.out.printf("  Vowels=%d, Consonants=%d, Digits=%d, Whitespace=%d, Other=%d%n",
                            stats.vowels(), stats.consonants(), stats.digits(),
                            stats.whitespace(), stats.otherChars());
                }
            }
            input.pressEnterToContinue();
        }
    }
}
