
package com.deloitte.its.service;

import com.deloitte.its.dto.IssueResponseDTO;
import com.deloitte.its.dto.ProjectCreationRequestDTO;
import com.deloitte.its.dto.ProjectResponseDTO;
import com.deloitte.its.dto.ProjectUpdateRequestDTO;

import java.util.List;

/**
 * Represents ProjectService.
 */
public interface ProjectService {
    
    /**
     * Create a new project
     * @param request Project creation details
     * @return Created project response
     * @throws DuplicateProjectException if project name already exists for owner
     * @throws InvalidDateRangeException if end date is before start date
     */
    ProjectResponseDTO createProject(ProjectCreationRequestDTO request);
    
    /**
     * Retrieve all projects in the system
     * @return List of all projects
     */
    List<ProjectResponseDTO> getAllProjects();
    
    /**
     * Get project by ID
     * @param projectId Project ID
     * @return Project details
     * @throws ProjectNotFoundException if project not found
     */
    ProjectResponseDTO getProjectById(Integer projectId);
    
    /**
     * Get all projects for a specific product owner
     * @param productOwnerId Product owner ID
     * @return List of projects owned by the product owner
     */
    List<ProjectResponseDTO> getProjectsByProjectOwner(Integer projectOwnerId);
    
    /**
     * Update an existing project
     * @param projectId Project ID to update
     * @param request Update request with optional fields
     * @return Updated project response
     * @throws ProjectNotFoundException if project not found
     * @throws InvalidDateRangeException if updated dates are invalid
     */
    ProjectResponseDTO updateProject(Integer projectId, ProjectUpdateRequestDTO request);
    
    
    /**
     * Delete a project by ID
     * @param projectId Project ID to delete
     * @throws ProjectNotFoundException if project not found
     */
    void deleteProject(Integer projectId);
    
    
    /**
     * Getting Issues by Project ID
     * @param projectId Project ID to get Issues of that project
     * @throws IssueNotFoundException if issue not found
     */
    List<IssueResponseDTO> getProjectIssues(Integer projectId);
    
    
    /**
     * Getting Issues by Project Name
     * @param projectName Project Name to get Issues of that project
     * @throws IssueNotFoundException if issue not found
     */
    List<IssueResponseDTO> getProjectIssuesByName(String projectName);
}
