
package com.deloitte.its.dto;

import java.time.LocalDate;
import java.util.Optional;

/**
 * Represents ProjectUpdateRequestDTO.
 */
public record ProjectUpdateRequestDTO(
        Optional<String> projectName,
        Optional<Integer> projectOwnerId,
        Optional<LocalDate> startDate,
        Optional<LocalDate> endDate
) {
    /**
     * Executes validate.
     */
    public void validate() {
        if (startDate.isPresent() && endDate.isPresent()) {
            if (endDate.get().isBefore(startDate.get())) {
                throw new IllegalArgumentException("End date must be on or after start date");
            }
        }
    }
}
