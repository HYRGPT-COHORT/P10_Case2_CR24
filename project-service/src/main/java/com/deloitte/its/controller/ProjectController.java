
package com.deloitte.its.controller;

import com.deloitte.its.dto.ApiResponseDTO;
import com.deloitte.its.dto.IssueResponseDTO;
import com.deloitte.its.dto.ProjectCreationRequestDTO;
import com.deloitte.its.dto.ProjectResponseDTO;
import com.deloitte.its.dto.ProjectUpdateRequestDTO;
import com.deloitte.its.service.ProjectService;

import io.swagger.v3.oas.annotations.Operation;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;


/**
 * Represents ProjectController.
 */
@RestController
@RequestMapping("/api/projects")
public class ProjectController {
    
    private static final Logger logger = LoggerFactory.getLogger(ProjectController.class);
    
    @Autowired
    private ProjectService projectService;
    
    
    /**
     * Executes createProject.
     * @param request parameter
     * @return result
     */
    @PostMapping
    @Operation(summary = "Creating the project")
    public ResponseEntity<ApiResponseDTO<ProjectResponseDTO>> createProject(@RequestBody ProjectCreationRequestDTO request) {
        logger.info("Received request to create project: {}", request.projectName());
        ProjectResponseDTO project = projectService.createProject(request);
        return ResponseEntity.status(HttpStatus.CREATED)
                .body(new ApiResponseDTO<>("Project created successfully", project));
    }
    
   
    /**
     * Executes getAllProjects.
     * @return result
     */
    @GetMapping
    @Operation(summary = "Getting all the projects")
    public ResponseEntity<ApiResponseDTO<List<ProjectResponseDTO>>> getAllProjects() {
        logger.info("Fetching all projects");
        List<ProjectResponseDTO> projects = projectService.getAllProjects();
        return ResponseEntity.ok(new ApiResponseDTO<>("Projects retrieved successfully", projects));
    }
    
   
    /**
     * Executes getProjectById.
     * @param projectId parameter
     * @return result
     */
    @GetMapping("/{projectId}")
    @Operation(summary = "Getting Projects using Project ID")
    public ResponseEntity<ApiResponseDTO<ProjectResponseDTO>> getProjectById(@PathVariable Integer projectId) {
        logger.info("Fetching project with ID: {}", projectId);
        ProjectResponseDTO project = projectService.getProjectById(projectId);
        return ResponseEntity.ok(new ApiResponseDTO<>("Project retrieved successfully", project));
    }
    
   
    /**
     * Executes updateProject.
     * @param projectId parameter
     * @param request parameter
     * @return result
     */
    @PutMapping("/{projectId}")
    @Operation(summary = "Update the Project using Project ID ")
    public ResponseEntity<ApiResponseDTO<ProjectResponseDTO>> updateProject(
            @PathVariable Integer projectId,
            @RequestBody ProjectUpdateRequestDTO request) {
        logger.info("Updating project with ID: {}", projectId);
        ProjectResponseDTO project = projectService.updateProject(projectId, request);
        return ResponseEntity.ok(new ApiResponseDTO<>("Project updated successfully", project));
    }
    
   
    /**
     * Executes deleteProject.
     * @param projectId parameter
     */
    @DeleteMapping("/{projectId}")
    @Operation(summary = "Deleting the Project using Project ID")
    public ResponseEntity<ApiResponseDTO<Void>> deleteProject(@PathVariable Integer projectId) {
        logger.info("Deleting project with ID: {}", projectId);
        projectService.deleteProject(projectId);
        return ResponseEntity.ok(new ApiResponseDTO<>("Project deleted successfully", null));
    }
    
   
    /**
     * Executes getProjectIssues.
     * @param projectId parameter
     * @return result
     */
    // NEW ENDPOINT: Get issues by projectId
    @GetMapping("/{projectId}/issues")
    @Operation(summary = "Getting issues related to that project using Project ID - Interservice")
    public ResponseEntity<ApiResponseDTO<List<IssueResponseDTO>>> getProjectIssues(@PathVariable Integer projectId) {
        logger.info("Fetching issues for project ID: {}", projectId);
        List<IssueResponseDTO> issues = projectService.getProjectIssues(projectId);
        return ResponseEntity.ok(new ApiResponseDTO<>("Project issues retrieved successfully", issues));
    }
    
    
    /**
     * Executes getProjectIssuesByName.
     * @param projectName parameter
     * @return result
     */
 // NEW ENDPOINT: Get issues by projectName
    @GetMapping("/projectName/{projectName}/issues")
    @Operation(summary = "Getting issues related to that project using Project Name - Interservice")
    public ResponseEntity<ApiResponseDTO<List<IssueResponseDTO>>> getProjectIssuesByName(@PathVariable String projectName) {
        logger.info("Fetching issues for project name: {}", projectName);
        List<IssueResponseDTO> issues = projectService.getProjectIssuesByName(projectName);
        return ResponseEntity.ok(new ApiResponseDTO<>("Project issues retrieved successfully", issues));
    }
    
    
    /**
     * Executes getProjectsByOwner.
     * @param ownerId parameter
     * @return result
     */
    @GetMapping("/owner/{ownerId}")
    @Operation(summary = "Getting Projects by Owner ID - Interservice")
    public ResponseEntity<ApiResponseDTO<List<ProjectResponseDTO>>> getProjectsByOwner(
            @PathVariable Integer ownerId) {
        logger.info("GET /api/projects/owner/{} - Fetching projects by owner", ownerId);
        List<ProjectResponseDTO> projects = projectService.getProjectsByProjectOwner(ownerId);
        ApiResponseDTO<List<ProjectResponseDTO>> response = new ApiResponseDTO<>(
                "Projects retrieved successfully for owner",
                projects
        );
        return ResponseEntity.ok(response);
    }
}
