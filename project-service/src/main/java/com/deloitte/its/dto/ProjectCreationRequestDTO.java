
package com.deloitte.its.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import java.time.LocalDate;

/**
 * Represents ProjectCreationRequestDTO.
 */
public record ProjectCreationRequestDTO(
        @NotBlank(message = "Project name is required")
        String projectName,
        
        @NotNull(message = "Project owner ID is required")
        Integer projectOwnerId,
        
        @NotNull(message = "Start date is required")
        LocalDate startDate,
        
        @NotNull(message = "End date is required")
        LocalDate endDate
) {
    /**
     * Executes validate.
     */
    public void validate() {
        if (endDate.isBefore(startDate)) {
            throw new IllegalArgumentException("End date must be on or after start date");
        }
    }
}
