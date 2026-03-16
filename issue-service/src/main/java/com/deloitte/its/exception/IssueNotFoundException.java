
package com.deloitte.its.exception;

/**
 * Represents IssueNotFoundException.
 */
public class IssueNotFoundException extends RuntimeException {
    
    /**
     * Creates a new instance.
     * @param message parameter
     */
    public IssueNotFoundException(String message) {
        super(message);
    }
    
    /**
     * Creates a new instance.
     * @param id parameter
     */
    public IssueNotFoundException(Integer id) {
        super("Issue not found with ID: " + id);
    }
}
