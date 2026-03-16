
package com.deloitte.its.exception;

/**
 * Represents DuplicateIssueException.
 */
public class DuplicateIssueException extends RuntimeException {
    
    /**
     * Creates a new instance.
     * @param message parameter
     */
    public DuplicateIssueException(String message) {
        super(message);
    }
    
    /**
     * Creates a new instance.
     * @param summary parameter
     * @param projectId parameter
     */
    public DuplicateIssueException(String summary, Integer projectId) {
        super(String.format("Issue with summary '%s' already exists in project ID: %d", summary, projectId));
    }
}
