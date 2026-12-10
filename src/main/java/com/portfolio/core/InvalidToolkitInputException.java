package com.portfolio.core;

/**
 * Custom checked exception demonstrating user-defined exception classes
 * in Java exception handling.
 */
public class InvalidToolkitInputException extends Exception {

    /**
     * Constructs an exception with a descriptive validation error message.
     *
     * @param message explanation of the invalid input
     */
    public InvalidToolkitInputException(String message) {
        super(message);
    }

    /**
     * Constructs an exception with a descriptive message and underlying cause.
     *
     * @param message explanation of the invalid input
     * @param cause   original cause
     */
    public InvalidToolkitInputException(String message, Throwable cause) {
        super(message, cause);
    }
}
