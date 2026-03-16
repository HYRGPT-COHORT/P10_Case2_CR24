
package com.deloitte.its.client;

import com.deloitte.its.dto.ApiResponseDTO;
import com.deloitte.its.dto.IssueResponseDTO;

import java.util.List;

import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;

@FeignClient(name = "issue-service", url = "${issue.service.url}")
/**
 * Represents IssueServiceClient.
 */
public interface IssueServiceClient {
    
    @GetMapping("/api/issues/project/{projectId}")
    ApiResponseDTO<List<IssueResponseDTO>> getIssuesByProject(@PathVariable("projectId") Integer projectId);
    @DeleteMapping("/api/issues/project/{projectId}")
    ApiResponseDTO<Void> deleteIssuesByProject(@PathVariable("projectId") Integer projectId);
}
