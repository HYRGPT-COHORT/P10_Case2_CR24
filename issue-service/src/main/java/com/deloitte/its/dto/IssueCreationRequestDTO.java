
package com.deloitte.its.dto;

import com.deloitte.its.exception.InvalidIssueException;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;

/**
 * Represents IssueCreationRequestDTO.
 */
public record IssueCreationRequestDTO(
        @NotBlank(message = "Summary is required")
        String summary,
        
        String description,
        
        @NotBlank(message = "Status is required")
        String status,
        
        @NotBlank(message = "Priority is required")
        String priority,
        
        @NotBlank(message = "Type is required")
        String type,
        
        @NotNull(message = "Project ID is required")
        Integer project,
        
        Integer assignee,
        
        @NotNull(message = "Created by is required")
        Integer createdBy,
        
        String sprint,
        
        Integer storyPoint,
        
        String tags
) {
    /**
     * Executes validate.
     */
    public void validate() {
        if (summary == null || summary.trim().isEmpty()) {
            throw new InvalidIssueException("Summary cannot be empty");
        }
        if (status == null || status.trim().isEmpty()) {
            throw new InvalidIssueException("Status cannot be empty");
        }
        if (priority == null || priority.trim().isEmpty()) {
            throw new InvalidIssueException("Priority cannot be empty");
        }
        if (type == null || type.trim().isEmpty()) {
            throw new InvalidIssueException("Type cannot be empty");
        }
        if (project == null) {
            throw new InvalidIssueException("Project ID is required");
        }
        if (createdBy == null) {
            throw new InvalidIssueException("Created by is required");
        }
        if (storyPoint != null && storyPoint < 0) {
            throw new InvalidIssueException("Story point cannot be negative");
        }
    }
}
