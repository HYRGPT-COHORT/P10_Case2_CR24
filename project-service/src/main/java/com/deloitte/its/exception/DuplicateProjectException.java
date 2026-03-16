
package com.deloitte.its.exception;

/**
 * Represents DuplicateProjectException.
 */
public class DuplicateProjectException extends RuntimeException {
    /**
     * Creates a new instance.
     * @param message parameter
     */
    public DuplicateProjectException(String message) {
        super(message);
    }
}
