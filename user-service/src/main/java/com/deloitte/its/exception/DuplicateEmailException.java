
package com.deloitte.its.exception;

/**
 * Represents DuplicateEmailException.
 */
public class DuplicateEmailException extends RuntimeException {
    /**
     * Creates a new instance.
     * @param message parameter
     */
    public DuplicateEmailException(String message) {
        super(message);
    }
}
