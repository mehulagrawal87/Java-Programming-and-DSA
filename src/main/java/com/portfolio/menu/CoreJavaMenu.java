package com.portfolio.menu;

import com.portfolio.core.CoreJavaDemos;
import com.portfolio.core.FileHandlingService;
import com.portfolio.core.InvalidToolkitInputException;
import com.portfolio.utilities.ConsolePrinter;
import com.portfolio.utilities.InputReader;

import java.io.IOException;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.util.Arrays;
import java.util.List;

/**
 * Interactive console handler for Core Java fundamentals:
 * data types, type casting, conditionals, loops, method overloading,
 * arrays/matrices, StringBuilder, exception handling, and file I/O.
 */
public class CoreJavaMenu implements MenuHandler {

    private static final Path DEFAULT_NOTES_PATH = Paths.get("toolkit-data", "toolkit-notes.txt");

    private final CoreJavaDemos demos = new CoreJavaDemos();
    private final FileHandlingService fileService = new FileHandlingService();

    @Override
    public String getTitle() {
        return "Core Java Examples";
    }

    @Override
    public void handle(InputReader input) {
        while (true) {
            ConsolePrinter.printMenu(
                    "CORE JAVA EXAMPLES",
                    "Variables, Primitive Types & Type Casting",
                    "Conditionals (Enhanced Switch) & Loops Demo",
                    "Methods Overloading, Varargs & Basic Recursion",
                    "1D Array Stats, 2D Matrix Transpose & StringBuilder",
                    "Exception Handling & Custom Checked Exception",
                    "File Handling (Write, Append, Read & File Stats)"
            );
            int choice = input.readIntInRange("Select an option: ", 0, 6);
            switch (choice) {
                case 0 -> {
                    return;
                }
                case 1 -> demonstrateTypesAndCasting(input);
                case 2 -> demonstrateConditionalsAndLoops(input);
                case 3 -> demonstrateMethodsAndVarargs(input);
                case 4 -> demonstrateArraysAndStringBuilder(input);
                case 5 -> demonstrateExceptions(input);
                case 6 -> demonstrateFileHandling(input);
            }
            input.pressEnterToContinue();
        }
    }

    private void demonstrateTypesAndCasting(InputReader input) {
        ConsolePrinter.printSubHeader("Variables, Data Types, Wrappers & Casting");
        int intValue = input.readInt("Enter an integer value (e.g., 300): ");
        double doubleValue = input.readDouble("Enter a decimal value (e.g., 45.78): ");

        final double taxRate = 0.18; // Constant using final
        var computedTotal = doubleValue * (1 + taxRate); // Local type inference (var)
        long widened = intValue; // Implicit widening: int -> long
        int narrowedInt = (int) doubleValue; // Explicit narrowing: truncates decimal
        byte overflowByte = (byte) intValue; // Explicit narrowing with potential wrap-around
        char sampleChar = 'J';
        boolean isPositive = intValue > 0;

        System.out.println("\n  Primitive & Wrapper Inspection:");
        System.out.printf("    byte/short/int/long : %d (as byte=%d), widened long=%d%n",
                intValue, overflowByte, widened);
        System.out.printf("    double -> int cast  : %.4f -> %d (fractional part truncated)%n",
                doubleValue, narrowedInt);
        System.out.printf("    final + var         : taxRate=%.2f, total=%.2f%n", taxRate, computedTotal);
        System.out.printf("    char & boolean      : '%c' (ASCII %d), isPositive=%b%n",
                sampleChar, (int) sampleChar, isPositive);
        System.out.printf("    Integer binary/hex  : bin=%s, hex=0x%s%n",
                Integer.toBinaryString(intValue), Integer.toHexString(intValue).toUpperCase());
        System.out.printf("    Integer limits      : MIN=%d, MAX=%d%n",
                Integer.MIN_VALUE, Integer.MAX_VALUE);
    }

    private void demonstrateConditionalsAndLoops(InputReader input) {
        ConsolePrinter.printSubHeader("Conditionals (Enhanced Switch) & Loops");
        int score = input.readInt("Enter an exam score (0-100): ");
        try {
            CoreJavaDemos.GradeEvaluation eval = demos.evaluateGrade(score);
            ConsolePrinter.printSuccess(String.format(
                    "Score %d -> Grade %s (GPA %.1f) - %s",
                    eval.score(), eval.letterGrade(), eval.gpaPoints(), eval.remark()));
        } catch (InvalidToolkitInputException ex) {
            ConsolePrinter.printError(ex.getMessage());
        }

        int tableNum = input.readInt("Enter a number for multiplication table: ");
        int upTo = input.readIntInRange("Multiply up to (1-20): ", 1, 20);
        try {
            System.out.println("\n" + demos.buildMultiplicationTable(tableNum, upTo));
        } catch (InvalidToolkitInputException ex) {
            ConsolePrinter.printError(ex.getMessage());
        }

        int limit = input.readIntInRange("Enter loop limit (1-30) to demo 'continue' skipping multiples: ", 1, 30);
        int skip = input.readIntInRange("Skip multiples of (1-10): ", 1, 10);
        try {
            int[] filtered = demos.filterMultiplesOut(limit, skip);
            System.out.println("  Numbers 1.." + limit + " skipping multiples of " + skip + ": " + Arrays.toString(filtered));
        } catch (InvalidToolkitInputException ex) {
            ConsolePrinter.printError(ex.getMessage());
        }
    }

    private void demonstrateMethodsAndVarargs(InputReader input) {
        ConsolePrinter.printSubHeader("Method Overloading & Varargs");
        try {
            double radius = input.readPositiveDouble("Circle radius: ");
            System.out.printf("  calculateArea(radius)             = %.4f%n", demos.calculateArea(radius));

            double length = input.readPositiveDouble("Rectangle length: ");
            double width = input.readPositiveDouble("Rectangle width: ");
            System.out.printf("  calculateArea(length, width)      = %.4f%n", demos.calculateArea(length, width));

            double base = input.readPositiveDouble("Triangle base: ");
            double height = input.readPositiveDouble("Triangle height: ");
            System.out.printf("  calculateArea(base, height, true) = %.4f%n",
                    demos.calculateArea(base, height, true));

            int[] nums = input.readIntArray("Enter integers to average via varargs (e.g., 10 20 35): ");
            double[] asDoubles = Arrays.stream(nums).asDoubleStream().toArray();
            System.out.printf("  calculateVarargsAverage(...)      = %.2f%n",
                    demos.calculateVarargsAverage(asDoubles));
        } catch (InvalidToolkitInputException ex) {
            ConsolePrinter.printError(ex.getMessage());
        }
    }

    private void demonstrateArraysAndStringBuilder(InputReader input) {
        ConsolePrinter.printSubHeader("1D Array Stats, 2D Matrix Transpose & StringBuilder");
        int[] numbers = input.readIntArray("Enter integers for 1D array stats (e.g., 5 12 -3 9 21): ");
        CoreJavaDemos.ArrayStats stats = demos.computeArrayStats(numbers);
        System.out.printf("  Min=%d, Max=%d, Sum=%d, Average=%.2f%n",
                stats.min(), stats.max(), stats.sum(), stats.average());

        int rows = input.readIntInRange("Matrix rows (1-5): ", 1, 5);
        int cols = input.readIntInRange("Matrix cols (1-5): ", 1, 5);
        int[][] matrix = new int[rows][cols];
        for (int r = 0; r < rows; r++) {
            for (int c = 0; c < cols; c++) {
                matrix[r][c] = input.readInt(String.format("  Element [%d][%d]: ", r, c));
            }
        }
        int[][] transposed = demos.transposeMatrix(matrix);
        System.out.println("\n  Original Matrix:");
        printMatrix(matrix);
        System.out.println("  Transposed Matrix:");
        printMatrix(transposed);

        String base = input.readNonEmptyString("\nEnter a word to compare String vs StringBuilder identity hashes: ");
        String strRef1 = base;
        String strRef2 = strRef1 + "!";
        StringBuilder sb = new StringBuilder(base);
        int sbHashBefore = System.identityHashCode(sb);
        sb.append("!");
        int sbHashAfter = System.identityHashCode(sb);
        System.out.printf("  String identityHash before='%s' (%d), after='%s' (%d) -> NEW object created!%n",
                strRef1, System.identityHashCode(strRef1), strRef2, System.identityHashCode(strRef2));
        System.out.printf("  StringBuilder identityHash before (%d), after (%d) -> SAME mutable buffer!%n",
                sbHashBefore, sbHashAfter);
    }

    private void demonstrateExceptions(InputReader input) {
        ConsolePrinter.printSubHeader("Exception Handling (try-catch-finally & Custom Exception)");
        int a = input.readInt("Enter dividend (numerator): ");
        int b = input.readInt("Enter divisor (try 0 to trigger checked custom exception): ");
        try {
            int quotient = demos.safeDivide(a, b);
            ConsolePrinter.printSuccess("Result: " + a + " / " + b + " = " + quotient);
        } catch (InvalidToolkitInputException ex) {
            ConsolePrinter.printError("Caught custom checked exception: " + ex.getMessage());
            if (ex.getCause() != null) {
                ConsolePrinter.printInfo("Root cause: " + ex.getCause().getClass().getSimpleName()
                        + " (" + ex.getCause().getMessage() + ")");
            }
        } finally {
            ConsolePrinter.printInfo("finally block always executes (cleanup / resource release).");
        }
    }

    private void demonstrateFileHandling(InputReader input) {
        ConsolePrinter.printSubHeader("File Handling (Path: " + DEFAULT_NOTES_PATH + ")");
        System.out.println("  1. Overwrite file with new text");
        System.out.println("  2. Append a line to file");
        System.out.println("  3. Read file contents & statistics");
        System.out.println("  4. Delete sample file");
        int op = input.readIntInRange("Choose file operation (1-4): ", 1, 4);

        try {
            switch (op) {
                case 1 -> {
                    String content = input.readNonEmptyString("Enter text to write: ");
                    fileService.writeText(DEFAULT_NOTES_PATH, content + System.lineSeparator());
                    ConsolePrinter.printSuccess("Wrote content to " + DEFAULT_NOTES_PATH);
                }
                case 2 -> {
                    String line = input.readNonEmptyString("Enter line to append: ");
                    fileService.appendLine(DEFAULT_NOTES_PATH, line);
                    ConsolePrinter.printSuccess("Appended line to " + DEFAULT_NOTES_PATH);
                }
                case 3 -> {
                    List<String> lines = fileService.readAllLines(DEFAULT_NOTES_PATH);
                    FileHandlingService.FileStats stats = fileService.getFileStats(DEFAULT_NOTES_PATH);
                    System.out.println("\n  --- File Contents ---");
                    for (int i = 0; i < lines.size(); i++) {
                        System.out.printf("  %2d | %s%n", i + 1, lines.get(i));
                    }
                    ConsolePrinter.printInfo(String.format(
                            "Stats -> Lines: %d, Words: %d, Chars: %d, Bytes: %d",
                            stats.lineCount(), stats.wordCount(), stats.characterCount(), stats.byteSize()));
                }
                case 4 -> {
                    boolean deleted = fileService.deleteIfExists(DEFAULT_NOTES_PATH);
                    if (deleted) {
                        ConsolePrinter.printSuccess("Deleted " + DEFAULT_NOTES_PATH);
                    } else {
                        ConsolePrinter.printInfo("File did not exist: " + DEFAULT_NOTES_PATH);
                    }
                }
            }
        } catch (IOException ex) {
            ConsolePrinter.printError("I/O operation failed: " + ex.getMessage());
        }
    }

    private void printMatrix(int[][] matrix) {
        for (int[] row : matrix) {
            System.out.println("    " + Arrays.toString(row));
        }
    }
}
