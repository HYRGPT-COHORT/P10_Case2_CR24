
package com.deloitte.its.dto;

/**
 * Represents ApiResponseDTO.
 */
public record ApiResponseDTO<T>(
        String message,
        Object data
) {}
