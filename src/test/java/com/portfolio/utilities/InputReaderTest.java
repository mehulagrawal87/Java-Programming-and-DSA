package com.portfolio.utilities;

import org.junit.jupiter.api.Test;

import java.io.ByteArrayOutputStream;
import java.io.PrintStream;
import java.util.Scanner;

import static org.junit.jupiter.api.Assertions.*;

class InputReaderTest {

    @Test
    void recoversGracefullyFromInvalidInputs() {
        String scriptedInput = String.join("\n",
                "abc",       // invalid integer
                "99",        // out of range [1, 10]
                "5",         // valid integer in range
                "bad,10",    // invalid array token
                "10 20 30",  // valid array
                "maybe",     // invalid yes/no
                "yes"        // valid yes/no
        ) + "\n";

        ByteArrayOutputStream output = new ByteArrayOutputStream();
        InputReader reader = new InputReader(new Scanner(scriptedInput), new PrintStream(output));

        assertEquals(5, reader.readIntInRange("Choice: ", 1, 10));
        assertArrayEquals(new int[]{10, 20, 30}, reader.readIntArray("Array: "));
        assertTrue(reader.readYesNo("Confirm: "));
        assertTrue(output.toString().contains("Invalid integer"));
    }

    @Test
    void throwsEndOfInputWhenStreamExhausted() {
        InputReader reader = new InputReader(new Scanner(""), new PrintStream(new ByteArrayOutputStream()));
        assertThrows(InputReader.EndOfInputException.class, () -> reader.readLine("Prompt: "));
    }
}
