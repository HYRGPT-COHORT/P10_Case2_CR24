
package com.deloitte.its.dto;

import java.time.LocalDateTime;

/**
 * Represents ErrorResponseDTO.
 */
public record ErrorResponseDTO(
        int status,
        String message,
        LocalDateTime timestamp,
        String path
) {
    /**
     * Creates a new instance.
     * @param status parameter
     * @param message parameter
     * @param path parameter
     */
    public ErrorResponseDTO(int status, String message, String path) {
        this(status, message, LocalDateTime.now(), path);
    }
}
