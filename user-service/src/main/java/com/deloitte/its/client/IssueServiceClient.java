
package com.deloitte.its.client;

import com.deloitte.its.dto.ApiResponseDTO;
import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;

@FeignClient(
    name = "issue-service",
    url = "${issue.service.url}"
)
/**
 * Represents IssueServiceClient.
 */
public interface IssueServiceClient {
    
    @GetMapping("/api/issues/assignee/{assigneeId}")
    ApiResponseDTO getIssuesByAssignee(@PathVariable Integer assigneeId);  
    
    @GetMapping("/api/issues/owner/{ownerId}")
    ApiResponseDTO getIssuesByOwner(@PathVariable Integer ownerId);  
}
