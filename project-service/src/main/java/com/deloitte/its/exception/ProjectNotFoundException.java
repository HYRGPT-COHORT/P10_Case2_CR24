
package com.deloitte.its.exception;

/**
 * Represents ProjectNotFoundException.
 */
public class ProjectNotFoundException extends RuntimeException {
    /**
     * Creates a new instance.
     * @param message parameter
     */
    public ProjectNotFoundException(String message) {
        super(message);
    }
}
