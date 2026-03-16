
package com.deloitte.its.dto;

import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;

/**
 * Represents UserRegistrationRequestDTO.
 */
public record UserRegistrationRequestDTO(
        @NotBlank(message = "Name is required")
        String name,
        
        @NotBlank(message = "Email is required")
        @Email(message = "Email should be valid")
        String email,
        
        @NotBlank(message = "Password is required")
        String password,
        
        String profile,
        
        @NotBlank(message = "Role is required")
        String role  // Changed to String: "PROJECT_OWNER" or "ASSIGNEE"
) {}
