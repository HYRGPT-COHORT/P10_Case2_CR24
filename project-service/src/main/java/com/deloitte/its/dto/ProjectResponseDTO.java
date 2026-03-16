
package com.deloitte.its.dto;

import java.time.LocalDate;
import java.time.LocalDateTime;

/**
 * Represents ProjectResponseDTO.
 */
public record ProjectResponseDTO(
        Integer projectId,
        String projectName,
        Integer projectOwnerId,
        LocalDate startDate,
        LocalDate endDate,
        LocalDateTime createdAt,
        LocalDateTime updatedAt
) {}
