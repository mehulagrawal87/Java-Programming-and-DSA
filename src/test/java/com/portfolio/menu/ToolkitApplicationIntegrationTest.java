package com.portfolio.menu;

import com.portfolio.utilities.InputReader;
import org.junit.jupiter.api.Test;

import java.io.ByteArrayOutputStream;
import java.io.PrintStream;
import java.util.Scanner;

import static org.junit.jupiter.api.Assertions.assertTrue;

/**
 * End-to-end integration test exercising all 7 main menu sections and clean exit
 * using scripted console input.
 */
class ToolkitApplicationIntegrationTest {

    @Test
    void navigatesAllMainSectionsAndExitsCleanly() {
        String scriptedSession = String.join("\n",
                // 1. Core Java -> 1. Variables & Casting -> int -> double -> enter -> 0 back
                "1", "1", "300", "45.78", "", "0",
                // 2. OOP -> 5. Apply interest polymorphically -> enter -> 0 back
                "2", "5", "", "0",
                // 3. Data Structures -> 4. Stack -> 5. Balanced Brackets -> expr -> enter -> 0 back
                "3", "4", "5", "{[()]}", "", "0",
                //    -> 7. BST -> 1. Insert -> values -> enter -> 4. Traversals -> enter -> 0 back -> 0 back
                "7", "1", "50 30 70", "", "4", "", "0", "0",
                // 4. Searching -> 1. Linear Search -> array -> target -> enter -> 0 back
                "4", "1", "10 20 30 40", "30", "", "0",
                // 5. Sorting -> 4. Merge Sort -> array -> enter -> 0 back
                "5", "4", "9 3 7 1", "", "0",
                // 6. String Operations -> 3. Anagram Check -> s1 -> s2 -> enter -> 0 back
                "6", "3", "Listen", "Silent", "", "0",
                // 7. Recursion & Math -> 1. Factorial & Digits -> 5 -> 123 -> enter -> 0 back
                "7", "1", "5", "123", "", "0",
                // 8. Exit Application
                "8"
        ) + "\n";

        ByteArrayOutputStream buffer = new ByteArrayOutputStream();
        PrintStream originalOut = System.out;
        try {
            System.setOut(new PrintStream(buffer));
            InputReader reader = new InputReader(new Scanner(scriptedSession), System.out);
            ToolkitApplication app = new ToolkitApplication(reader);
            app.run();
        } finally {
            System.setOut(originalOut);
        }

        String consoleOutput = buffer.toString();
        assertTrue(consoleOutput.contains("JAVA CORE PROGRAMMING AND DSA TOOLKIT"));
        assertTrue(consoleOutput.contains("45.7800 -> 45"));
        assertTrue(consoleOutput.contains("SAV-1001"));
        assertTrue(consoleOutput.contains("BALANCED brackets"));
        assertTrue(consoleOutput.contains("[30, 50, 70]"));
        assertTrue(consoleOutput.contains("found 30 at index 2"));
        assertTrue(consoleOutput.contains("[1, 3, 7, 9]"));
        assertTrue(consoleOutput.contains("anagrams"));
        assertTrue(consoleOutput.contains("5! = 120"));
        assertTrue(consoleOutput.contains("Goodbye!"));
    }
}
