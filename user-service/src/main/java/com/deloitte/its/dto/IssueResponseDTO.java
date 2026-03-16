
package com.deloitte.its.dto;

import java.time.LocalDate;

/**
 * Represents IssueResponseDTO.
 */
public record IssueResponseDTO(
        Integer id,
        String summary,
        String description,
        String status,
        String priority,
        String type,
        Integer project,
        Integer assignee,
        Integer createdBy,
        String sprint,
        Integer storyPoint,
        String tags,
        LocalDate createdOn,
        LocalDate lastUpdated
) {}
