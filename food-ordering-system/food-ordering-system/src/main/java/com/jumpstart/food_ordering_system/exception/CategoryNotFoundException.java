package com.jumpstart.food_ordering_system.exception;

/**
 * CategoryNotFoundException class.
 *
 * This is a custom exception class that extends RuntimeException.
 * Custom exceptions are used to handle specific error scenarios
 * in a meaningful way rather than using generic exceptions.
 *
 * For example, if a category is not found in the database,
 * we throw this exception with a clear message explaining what went wrong.
 *
 * Benefits of custom exceptions:
 * - Makes error handling more readable and specific
 * - Allows us to return meaningful error messages to the API consumer
 * - Keeps the code clean and professional
 */
public class CategoryNotFoundException extends RuntimeException {

    /**
     * Constructor that accepts a custom error message.
     * The message is passed to the parent RuntimeException class.
     * @param message the error message describing what was not found
     */
    public CategoryNotFoundException(String message) {
        super(message);
    }
}