
package com.deloitte.its.dto;

/**
 * Represents LoginResponseDTO.
 */
public record LoginResponseDTO(
        String message,
        UserResponseDTO user
) {}
