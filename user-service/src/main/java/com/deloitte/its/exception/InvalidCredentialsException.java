
package com.deloitte.its.exception;

/**
 * Represents InvalidCredentialsException.
 */
public class InvalidCredentialsException extends RuntimeException {
    /**
     * Creates a new instance.
     * @param message parameter
     */
    public InvalidCredentialsException(String message) {
        super(message);
    }
}
