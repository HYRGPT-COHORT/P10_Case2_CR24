
package com.deloitte.its.exception;

/**
 * Represents InvalidIssueException.
 */
public class InvalidIssueException extends RuntimeException {
    
    /**
     * Creates a new instance.
     * @param message parameter
     */
    public InvalidIssueException(String message) {
        super(message);
    }
}
