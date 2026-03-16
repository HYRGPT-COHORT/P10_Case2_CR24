
package com.deloitte.its.controller;

import com.deloitte.its.dto.ApiResponseDTO;
import com.deloitte.its.dto.IssueCreationRequestDTO;
import com.deloitte.its.dto.IssueResponseDTO;
import com.deloitte.its.dto.IssueUpdateRequestDTO;
import com.deloitte.its.service.IssueService;

import io.swagger.v3.oas.annotations.Operation;
import jakarta.validation.Valid;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;



/**
 * Represents IssueController.
 */
@RestController
@RequestMapping("/api/issues")
public class IssueController {
    
    private static final Logger logger = LoggerFactory.getLogger(IssueController.class);
    
    @Autowired
    private IssueService issueService;
 
    
    
    /**
     * Executes createIssue.
     * @param request parameter
     * @return result
     */
    @PostMapping
    @Operation(summary = "Create the issue")
    public ResponseEntity<ApiResponseDTO<IssueResponseDTO>> createIssue(
            @Valid @RequestBody IssueCreationRequestDTO request) {
        logger.info("POST /api/issues - Creating new issue");
        IssueResponseDTO issue = issueService.createIssue(request);
        ApiResponseDTO<IssueResponseDTO> response = new ApiResponseDTO<>(
                "Issue created successfully",
                issue
        );
        return ResponseEntity.status(HttpStatus.CREATED).body(response);
    }
    
    
    
    
    /**
     * Executes getAllIssues.
     * @return result
     */
    @GetMapping
    @Operation(summary = "Getting issues")
    public ResponseEntity<ApiResponseDTO<List<IssueResponseDTO>>> getAllIssues() {
        logger.info("GET /api/issues - Fetching all issues");
        List<IssueResponseDTO> issues = issueService.getAllIssues();
        ApiResponseDTO<List<IssueResponseDTO>> response = new ApiResponseDTO<>(
                "Issues retrieved successfully",
                issues
        );
        return ResponseEntity.ok(response);
    }
    
   
    
    /**
     * Executes getIssueById.
     * @param id parameter
     * @return result
     */
    @GetMapping("/{id}")
    @Operation(summary = "Getting Issues by Issue ID")
    public ResponseEntity<ApiResponseDTO<IssueResponseDTO>> getIssueById(@PathVariable Integer id) {
        logger.info("GET /api/issues/{} - Fetching issue by ID", id);
        IssueResponseDTO issue = issueService.getIssueById(id);
        ApiResponseDTO<IssueResponseDTO> response = new ApiResponseDTO<>(
                "Issue retrieved successfully",
                issue
        );
        return ResponseEntity.ok(response);
    }
    
    
    
    /**
     * Executes updateIssue.
     * @param id parameter
     * @param request parameter
     * @return result
     */
    @PutMapping("/{id}")
    @Operation(summary = "Update Issue by Issue ID")
    public ResponseEntity<ApiResponseDTO<IssueResponseDTO>> updateIssue(
            @PathVariable Integer id,
            @RequestBody IssueUpdateRequestDTO request) {
        logger.info("PUT /api/issues/{} - Updating issue", id);
        IssueResponseDTO issue = issueService.updateIssue(id, request);
        ApiResponseDTO<IssueResponseDTO> response = new ApiResponseDTO<>(
                "Issue updated successfully",
                issue
        );
        return ResponseEntity.ok(response);
    }
    
   
    
    /**
     * Executes deleteIssue.
     * @param id parameter
     */
    @DeleteMapping("/{id}")
    @Operation(summary = "Delete the issue by Issue ID")
    public ResponseEntity<ApiResponseDTO<Void>> deleteIssue(@PathVariable Integer id) {
        logger.info("DELETE /api/issues/{} - Deleting issue", id);
        issueService.deleteIssue(id);
        ApiResponseDTO<Void> response = new ApiResponseDTO<>(
                "Issue deleted successfully",
                null
        );
        return ResponseEntity.ok(response);
    }
    
    
    
    /**
     * Executes getIssuesByProject.
     * @param projectId parameter
     * @return result
     */
    @GetMapping("/project/{projectId}")
    @Operation(summary = "Getting issues associated with the project using ProjectID - Interservice")
    public ResponseEntity<ApiResponseDTO<List<IssueResponseDTO>>> getIssuesByProject(
            @PathVariable Integer projectId) {
        logger.info("GET /api/issues/project/{} - Fetching issues by project", projectId);
        List<IssueResponseDTO> issues = issueService.getIssuesByProject(projectId);
        ApiResponseDTO<List<IssueResponseDTO>> response = new ApiResponseDTO<>(
                "Issues retrieved successfully for project",
                issues
        );
        return ResponseEntity.ok(response);
    }
    
    
    
    /**
     * Executes getIssuesByAssignee.
     * @param assignee parameter
     * @return result
     */
    @GetMapping("/assignee/{assignee}")
    @Operation(summary = "Getting issues by Assignee ID - Interservice")
    public ResponseEntity<ApiResponseDTO<List<IssueResponseDTO>>> getIssuesByAssignee(
            @PathVariable Integer assignee) {
        logger.info("GET /api/issues/assignee/{} - Fetching issues by assignee", assignee);
        List<IssueResponseDTO> issues = issueService.getIssuesByAssignee(assignee);
        ApiResponseDTO<List<IssueResponseDTO>> response = new ApiResponseDTO<>(
                "Issues retrieved successfully for assignee",
                issues
        );
        return ResponseEntity.ok(response);
    }
    
    
    
    /**
     * Executes getIssuesByCreatedBy.
     * @param createdBy parameter
     * @return result
     */
    @GetMapping("/created-by/{createdBy}")
    @Operation(summary = "Getting issues by Creater ID")
    public ResponseEntity<ApiResponseDTO<List<IssueResponseDTO>>> getIssuesByCreatedBy(
            @PathVariable Integer createdBy) {
        logger.info("GET /api/issues/created-by/{} - Fetching issues by creator", createdBy);
        List<IssueResponseDTO> issues = issueService.getIssuesByCreatedBy(createdBy);
        ApiResponseDTO<List<IssueResponseDTO>> response = new ApiResponseDTO<>(
                "Issues retrieved successfully for creator",
                issues
        );
        return ResponseEntity.ok(response);
    }
    
    
    
    /**
     * Executes getIssuesBySprint.
     * @param sprint parameter
     * @return result
     */
    @GetMapping("/sprint/{sprint}")
    @Operation(summary = "Getting issues by Sprint")
    public ResponseEntity<ApiResponseDTO<List<IssueResponseDTO>>> getIssuesBySprint(
            @PathVariable String sprint) {
        logger.info("GET /api/issues/sprint/{} - Fetching issues by sprint", sprint);
        List<IssueResponseDTO> issues = issueService.getIssuesBySprint(sprint);
        ApiResponseDTO<List<IssueResponseDTO>> response = new ApiResponseDTO<>(
                "Issues retrieved successfully for sprint",
                issues
        );
        return ResponseEntity.ok(response);
    }
    
    
    
    /**
     * Executes getIssuesByOwner.
     * @param ownerId parameter
     * @return result
     */
    @GetMapping("/owner/{ownerId}")
    @Operation(summary = "Getting issues by Project Owner ID- Interservice")
    public ResponseEntity<ApiResponseDTO<List<IssueResponseDTO>>> getIssuesByOwner(
            @PathVariable Integer ownerId) {
        logger.info("GET /api/issues/owner/{} - Fetching issues by owner", ownerId);
        List<IssueResponseDTO> issues = issueService.getIssuesByOwner(ownerId);
        ApiResponseDTO<List<IssueResponseDTO>> response = new ApiResponseDTO<>(
                "Issues retrieved successfully for owner",
                issues
        );
        return ResponseEntity.ok(response);
    }
    
    
    
    /**
     * Executes deleteIssuesByProject.
     * @param projectId parameter
     */
    @DeleteMapping("/project/{projectId}")
    @Operation(summary = "Delete all the issues related to the project by Project ID - Interservice")
    public ResponseEntity<ApiResponseDTO<Void>> deleteIssuesByProject(@PathVariable Integer projectId) {
        logger.info("DELETE /api/issues/project/{} - Deleting all issues for project", projectId);
        issueService.deleteIssuesByProject(projectId);
        ApiResponseDTO<Void> response = new ApiResponseDTO<>(
                "All issues deleted successfully for project",
                null
        );
        return ResponseEntity.ok(response);
    }
}
