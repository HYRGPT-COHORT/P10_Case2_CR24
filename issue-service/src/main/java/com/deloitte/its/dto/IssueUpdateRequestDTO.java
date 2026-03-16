
package com.deloitte.its.dto;

import java.util.Optional;

/**
 * Represents IssueUpdateRequestDTO.
 */
public record IssueUpdateRequestDTO(
        Optional<String> summary,
        Optional<String> description,
        Optional<String> status,
        Optional<String> priority,
        Optional<String> type,
        Optional<Integer> project,
        Optional<Integer> assignee,
        Optional<String> sprint,
        Optional<Integer> storyPoint,
        Optional<String> tags
) {
    // Constructor to handle null values
    public IssueUpdateRequestDTO {
        summary = summary == null ? Optional.empty() : summary;
        description = description == null ? Optional.empty() : description;
        status = status == null ? Optional.empty() : status;
        priority = priority == null ? Optional.empty() : priority;
        type = type == null ? Optional.empty() : type;
        project = project == null ? Optional.empty() : project;
        assignee = assignee == null ? Optional.empty() : assignee;
        sprint = sprint == null ? Optional.empty() : sprint;
        storyPoint = storyPoint == null ? Optional.empty() : storyPoint;
        tags = tags == null ? Optional.empty() : tags;
    }
}
