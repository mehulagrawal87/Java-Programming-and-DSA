package com.portfolio.core;

/**
 * Pure, testable demonstrations of Core Java fundamentals:
 * data types, type casting, conditionals, loops, method overloading,
 * varargs, matrices, String vs StringBuilder, and custom exception handling.
 */
public class CoreJavaDemos {

    /**
     * Immutable grade evaluation result produced using enhanced switch expressions.
     */
    public record GradeEvaluation(int score, String letterGrade, double gpaPoints, String remark) {
    }

    /**
     * Immutable 1D array statistical summary.
     */
    public record ArrayStats(int min, int max, long sum, double average) {
    }

    /**
     * Demonstrates Java 17 enhanced switch expression and conditional validation.
     *
     * @param score exam score from 0 to 100
     * @return evaluated grade record
     * @throws InvalidToolkitInputException when score is outside [0, 100]
     */
    public GradeEvaluation evaluateGrade(int score) throws InvalidToolkitInputException {
        if (score < 0 || score > 100) {
            throw new InvalidToolkitInputException("Score must be between 0 and 100, received: " + score);
        }

        int bucket = score / 10;
        String letter = switch (bucket) {
            case 10, 9 -> "A";
            case 8 -> "B";
            case 7 -> "C";
            case 6 -> "D";
            default -> "F";
        };

        double gpa = switch (letter) {
            case "A" -> 4.0;
            case "B" -> 3.0;
            case "C" -> 2.0;
            case "D" -> 1.0;
            default -> 0.0;
        };

        String remark = score >= 90 ? "Excellent mastery"
                : score >= 75 ? "Strong performance"
                : score >= 60 ? "Satisfactory pass"
                : "Needs review";

        return new GradeEvaluation(score, letter, gpa, remark);
    }

    /**
     * Demonstrates loops ({@code for}) and {@code continue} by returning numbers
     * in {@code [1, limit]} that are not multiples of {@code skipFactor}.
     */
    public int[] filterMultiplesOut(int limit, int skipFactor) throws InvalidToolkitInputException {
        if (limit < 1) {
            throw new InvalidToolkitInputException("Limit must be >= 1.");
        }
        if (skipFactor <= 0) {
            throw new InvalidToolkitInputException("Skip factor must be > 0.");
        }

        int count = 0;
        for (int i = 1; i <= limit; i++) {
            if (i % skipFactor == 0) {
                continue;
            }
            count++;
        }

        int[] result = new int[count];
        int idx = 0;
        for (int i = 1; i <= limit; i++) {
            if (i % skipFactor == 0) {
                continue;
            }
            result[idx++] = i;
        }
        return result;
    }

    /**
     * Demonstrates method overloading: circle area.
     */
    public double calculateArea(double radius) throws InvalidToolkitInputException {
        if (radius <= 0) {
            throw new InvalidToolkitInputException("Radius must be positive.");
        }
        return Math.PI * radius * radius;
    }

    /**
     * Demonstrates method overloading: rectangle area.
     */
    public double calculateArea(double length, double width) throws InvalidToolkitInputException {
        if (length <= 0 || width <= 0) {
            throw new InvalidToolkitInputException("Length and width must be positive.");
        }
        return length * width;
    }

    /**
     * Demonstrates method overloading: triangle area.
     */
    public double calculateArea(double base, double height, boolean isTriangle) throws InvalidToolkitInputException {
        if (base <= 0 || height <= 0) {
            throw new InvalidToolkitInputException("Base and height must be positive.");
        }
        return isTriangle ? 0.5 * base * height : base * height;
    }

    /**
     * Demonstrates Java varargs by computing the average of arbitrary double arguments.
     */
    public double calculateVarargsAverage(double... values) throws InvalidToolkitInputException {
        if (values == null || values.length == 0) {
            throw new InvalidToolkitInputException("At least one value is required to compute an average.");
        }
        double sum = 0.0;
        for (double val : values) {
            sum += val;
        }
        return sum / values.length;
    }

    /**
     * Demonstrates enhanced for-each loop and 1D array aggregation.
     */
    public ArrayStats computeArrayStats(int[] numbers) {
        if (numbers == null || numbers.length == 0) {
            throw new IllegalArgumentException("Array must not be null or empty.");
        }
        int min = numbers[0];
        int max = numbers[0];
        long sum = 0;
        for (int n : numbers) {
            if (n < min) {
                min = n;
            }
            if (n > max) {
                max = n;
            }
            sum += n;
        }
        return new ArrayStats(min, max, sum, (double) sum / numbers.length);
    }

    /**
     * Demonstrates 2D array traversal by computing the transpose of a matrix.
     */
    public int[][] transposeMatrix(int[][] matrix) {
        if (matrix == null || matrix.length == 0 || matrix[0].length == 0) {
            throw new IllegalArgumentException("Matrix must be non-empty.");
        }
        int rows = matrix.length;
        int cols = matrix[0].length;
        for (int[] row : matrix) {
            if (row == null || row.length != cols) {
                throw new IllegalArgumentException("Matrix must be rectangular.");
            }
        }
        int[][] transposed = new int[cols][rows];
        for (int r = 0; r < rows; r++) {
            for (int c = 0; c < cols; c++) {
                transposed[c][r] = matrix[r][c];
            }
        }
        return transposed;
    }

    /**
     * Safe integer division demonstrating checked/unchecked exception translation.
     */
    public int safeDivide(int dividend, int divisor) throws InvalidToolkitInputException {
        try {
            return dividend / divisor;
        } catch (ArithmeticException ex) {
            throw new InvalidToolkitInputException("Cannot divide " + dividend + " by zero.", ex);
        }
    }

    /**
     * Builds a formatted multiplication sequence using {@link StringBuilder}
     * instead of repeated {@link String} concatenation in a loop.
     */
    public String buildMultiplicationTable(int number, int upTo) throws InvalidToolkitInputException {
        if (upTo < 1 || upTo > 20) {
            throw new InvalidToolkitInputException("Multiplier upper bound must be between 1 and 20.");
        }
        StringBuilder sb = new StringBuilder();
        for (int i = 1; i <= upTo; i++) {
            sb.append(String.format("%d x %2d = %d", number, i, number * i));
            if (i < upTo) {
                sb.append(System.lineSeparator());
            }
        }
        return sb.toString();
    }
}
