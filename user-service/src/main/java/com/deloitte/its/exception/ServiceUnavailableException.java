
package com.deloitte.its.exception;

/**
 * Represents ServiceUnavailableException.
 */
public class ServiceUnavailableException extends RuntimeException {
    /**
     * Creates a new instance.
     * @param message parameter
     */
    public ServiceUnavailableException(String message) {
        super(message);
    }
}
