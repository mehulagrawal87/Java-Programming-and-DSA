package com.portfolio.utilities;

import java.io.PrintStream;
import java.util.NoSuchElementException;
import java.util.Scanner;

/**
 * Safe console input wrapper around {@link Scanner} that validates user input,
 * prevents {@code nextInt()}/{@code nextLine()} newline issues by consistently
 * reading full lines, and handles EOF gracefully.
 */
public class InputReader {

    private final Scanner scanner;
    private final PrintStream out;

    /**
     * Constructs an InputReader backed by standard input and output streams.
     */
    public InputReader() {
        this(new Scanner(System.in), System.out);
    }

    /**
     * Constructs an InputReader with custom streams (useful for unit testing).
     *
     * @param scanner input scanner
     * @param out     output stream for prompts and validation errors
     */
    public InputReader(Scanner scanner, PrintStream out) {
        if (scanner == null || out == null) {
            throw new IllegalArgumentException("Scanner and PrintStream must not be null.");
        }
        this.scanner = scanner;
        this.out = out;
    }

    /**
     * Reads a trimmed line from input.
     *
     * @param prompt message printed before reading
     * @return trimmed line entered by the user
     * @throws EndOfInputException if the input stream reaches EOF
     */
    public String readLine(String prompt) {
        out.print(prompt);
        if (!scanner.hasNextLine()) {
            throw new EndOfInputException("No more input available.");
        }
        return scanner.nextLine().trim();
    }

    /**
     * Reads a non-empty string, re-prompting on blank input.
     *
     * @param prompt message printed before reading
     * @return non-empty trimmed string
     */
    public String readNonEmptyString(String prompt) {
        while (true) {
            String value = readLine(prompt);
            if (!value.isEmpty()) {
                return value;
            }
            out.println("  [!] Input cannot be empty. Please try again.");
        }
    }

    /**
     * Reads a valid integer, re-prompting on malformed numbers.
     *
     * @param prompt message printed before reading
     * @return parsed integer
     */
    public int readInt(String prompt) {
        while (true) {
            String raw = readLine(prompt);
            try {
                return Integer.parseInt(raw);
            } catch (NumberFormatException ex) {
                out.println("  [!] Invalid integer '" + raw + "'. Please enter a whole number.");
            }
        }
    }

    /**
     * Reads an integer constrained within {@code [min, max]} inclusive.
     *
     * @param prompt message printed before reading
     * @param min    minimum allowed value
     * @param max    maximum allowed value
     * @return validated integer within range
     */
    public int readIntInRange(String prompt, int min, int max) {
        if (min > max) {
            throw new IllegalArgumentException("min must not exceed max.");
        }
        while (true) {
            int value = readInt(prompt);
            if (value >= min && value <= max) {
                return value;
            }
            out.printf("  [!] Please enter a number between %d and %d.%n", min, max);
        }
    }

    /**
     * Reads a valid finite double, re-prompting on malformed numbers.
     *
     * @param prompt message printed before reading
     * @return parsed finite double
     */
    public double readDouble(String prompt) {
        while (true) {
            String raw = readLine(prompt);
            try {
                double value = Double.parseDouble(raw);
                if (Double.isNaN(value) || Double.isInfinite(value)) {
                    out.println("  [!] Number must be finite. Please try again.");
                    continue;
                }
                return value;
            } catch (NumberFormatException ex) {
                out.println("  [!] Invalid decimal number '" + raw + "'. Please try again.");
            }
        }
    }

    /**
     * Reads a strictly positive double ({@code > 0}).
     *
     * @param prompt message printed before reading
     * @return positive double
     */
    public double readPositiveDouble(String prompt) {
        while (true) {
            double value = readDouble(prompt);
            if (value > 0) {
                return value;
            }
            out.println("  [!] Value must be greater than zero.");
        }
    }

    /**
     * Reads a yes/no confirmation from the user.
     *
     * @param prompt message printed before reading
     * @return {@code true} for yes, {@code false} for no
     */
    public boolean readYesNo(String prompt) {
        while (true) {
            String raw = readLine(prompt).toLowerCase();
            if (raw.equals("y") || raw.equals("yes")) {
                return true;
            }
            if (raw.equals("n") || raw.equals("no")) {
                return false;
            }
            out.println("  [!] Please answer 'y' (yes) or 'n' (no).");
        }
    }

    /**
     * Parses a line of space-separated or comma-separated integers into an array.
     *
     * @param prompt message printed before reading
     * @return non-empty array of integers
     */
    public int[] readIntArray(String prompt) {
        while (true) {
            String raw = readLine(prompt);
            if (raw.isEmpty()) {
                out.println("  [!] Please enter at least one integer (e.g., 10 5 30 2).");
                continue;
            }
            String[] tokens = raw.split("[,\\s]+");
            int[] result = new int[tokens.length];
            boolean valid = true;
            for (int i = 0; i < tokens.length; i++) {
                try {
                    result[i] = Integer.parseInt(tokens[i]);
                } catch (NumberFormatException ex) {
                    out.println("  [!] Invalid integer token '" + tokens[i] + "'. Please re-enter the array.");
                    valid = false;
                    break;
                }
            }
            if (valid) {
                return result;
            }
        }
    }

    /**
     * Pauses until the user presses Enter (or silently returns on EOF).
     */
    public void pressEnterToContinue() {
        out.print("\nPress Enter to continue...");
        if (scanner.hasNextLine()) {
            scanner.nextLine();
        }
    }

    /**
     * Unchecked signal thrown when the underlying input stream is exhausted.
     */
    public static class EndOfInputException extends NoSuchElementException {
        public EndOfInputException(String message) {
            super(message);
        }
    }
}
