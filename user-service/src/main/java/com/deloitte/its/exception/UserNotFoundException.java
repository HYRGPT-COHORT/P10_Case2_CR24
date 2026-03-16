
package com.deloitte.its.exception;

/**
 * Represents UserNotFoundException.
 */
public class UserNotFoundException extends RuntimeException {
    /**
     * Creates a new instance.
     * @param message parameter
     */
    public UserNotFoundException(String message) {
        super(message);
    }
}
