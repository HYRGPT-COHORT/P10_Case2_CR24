
package com.deloitte.its.dto;

/**
 * Represents ApiResponseDTO.
 */
public record ApiResponseDTO<T>(
        String message,
        T data
) {
    // Helper methods for cleaner code
    /**
     * Executes success.
     * @param message parameter
     * @param data parameter
     * @return result
     */
    public static <T> ApiResponseDTO<T> success(String message, T data) {
        return new ApiResponseDTO<>(message, data);
    }
    
    /**
     * Executes success.
     * @param data parameter
     * @return result
     */
    public static <T> ApiResponseDTO<T> success(T data) {
        return new ApiResponseDTO<>("Success", data);
    }
    
    /**
     * Executes created.
     * @param message parameter
     * @param data parameter
     * @return result
     */
    public static <T> ApiResponseDTO<T> created(String message, T data) {
        return new ApiResponseDTO<>(message, data);
    }
}
