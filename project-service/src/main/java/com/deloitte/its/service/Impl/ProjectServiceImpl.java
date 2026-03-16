package com.deloitte.its.service.Impl;

import com.deloitte.its.client.IssueServiceClient;
import com.deloitte.its.dto.ApiResponseDTO;
import com.deloitte.its.dto.IssueResponseDTO;
import com.deloitte.its.dto.ProjectCreationRequestDTO;
import com.deloitte.its.dto.ProjectResponseDTO;
import com.deloitte.its.dto.ProjectUpdateRequestDTO;
import com.deloitte.its.entity.Project;
import com.deloitte.its.exception.DuplicateProjectException;
import com.deloitte.its.exception.InvalidDateRangeException;
import com.deloitte.its.exception.ProjectNotFoundException;
import com.deloitte.its.repository.ProjectRepository;
import com.deloitte.its.service.ProjectService;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

/**
 * Represents ProjectServiceImpl.
 */
@Service
public class ProjectServiceImpl implements ProjectService {
    
    private static final Logger logger = LoggerFactory.getLogger(ProjectServiceImpl.class);
    
    @Autowired
    private ProjectRepository projectRepository;
    
    @Autowired
    private IssueServiceClient issueServiceClient;
    
    /**
     * Executes createProject.
     * @param request parameter
     * @return result
     */
    @Override
    @Transactional
    public ProjectResponseDTO createProject(ProjectCreationRequestDTO request) {
        logger.info("Creating new project: {}", request.projectName());
        
        // Validate dates
        request.validate();
        
        // Check for duplicate project name for the same owner
        if (projectRepository.existsByProjectNameAndProjectOwnerId(
                request.projectName(), request.projectOwnerId())) {
            logger.warn("Duplicate project name '{}' for owner ID: {}", 
                    request.projectName(), request.projectOwnerId());
            throw new DuplicateProjectException(
                    "Project with name '" + request.projectName() + "' already exists for this owner");
        }
        
        // Manual mapping - Required because ProjectCreationRequestDTO is a record
        Project project = new Project();
        project.setProjectName(request.projectName());
        project.setProjectOwnerId(request.projectOwnerId());
        project.setStartDate(request.startDate());
        project.setEndDate(request.endDate());
        
        Project savedProject = projectRepository.save(project);
        logger.info("Project created successfully with ID: {}", savedProject.getProjectId());
        
        return mapToProjectResponse(savedProject);
    }
    
    /**
     * Executes getAllProjects.
     * @return result
     */
    @Override
    public List<ProjectResponseDTO> getAllProjects() {
        logger.info("Fetching all projects");
        List<ProjectResponseDTO> projects = projectRepository.findAll()
                .stream()
                .map(this::mapToProjectResponse)
                .toList();
        logger.info("Retrieved {} projects", projects.size());
        return projects;
    }
    
    /**
     * Executes getProjectById.
     * @param projectId parameter
     * @return result
     */
    @Override
    public ProjectResponseDTO getProjectById(Integer projectId) {
        logger.info("Fetching project with ID: {}", projectId);
        return projectRepository.findById(projectId)
                .map(this::mapToProjectResponse)
                .orElseThrow(() -> {
                    logger.error("Project not found with ID: {}", projectId);
                    return new ProjectNotFoundException("Project not found with ID: " + projectId);
                });
    }
    
    /**
     * Executes getProjectsByProductOwner.
     * @param projectOwnerId parameter
     * @return result
     */
    @Override
    public List<ProjectResponseDTO> getProjectsByProjectOwner(Integer projectOwnerId) {
        logger.info("Fetching projects for product owner ID: {}", projectOwnerId);
        List<ProjectResponseDTO> projects = projectRepository.findByProjectOwnerId(projectOwnerId)
                .stream()
                .map(this::mapToProjectResponse)
                .toList();
        logger.info("Retrieved {} projects for owner ID: {}", projects.size(), projectOwnerId);
        return projects;
    }
    
    /**
     * Executes updateProject.
     * @param projectId parameter
     * @param request parameter
     * @return result
     */
    @Override
    @Transactional
    public ProjectResponseDTO updateProject(Integer projectId, ProjectUpdateRequestDTO request) {
        logger.info("Updating project with ID: {}", projectId);
        
        Project project = projectRepository.findById(projectId)
                .orElseThrow(() -> {
                    logger.error("Project not found with ID: {}", projectId);
                    return new ProjectNotFoundException("Project not found with ID: " + projectId);
                });
        
        // Update fields if present
        request.projectName().ifPresent(name -> {
            logger.debug("Updating project name to: {}", name);
            project.setProjectName(name);
        });
        
        request.projectOwnerId().ifPresent(ownerId -> {
            logger.debug("Updating product owner ID to: {}", ownerId);
            project.setProjectOwnerId(ownerId);
        });
        
        request.startDate().ifPresent(startDate -> {
            logger.debug("Updating start date to: {}", startDate);
            project.setStartDate(startDate);
        });
        
        request.endDate().ifPresent(endDate -> {
            logger.debug("Updating end date to: {}", endDate);
            project.setEndDate(endDate);
        });
        
        // Validate dates after updates
        if (project.getEndDate().isBefore(project.getStartDate())) {
            logger.error("Invalid date range: end date {} is before start date {}", 
                    project.getEndDate(), project.getStartDate());
            throw new InvalidDateRangeException("End date must be on or after start date");
        }
        
        Project updatedProject = projectRepository.save(project);
        logger.info("Project updated successfully with ID: {}", projectId);
        
        return mapToProjectResponse(updatedProject);
    }
    
    /**
     * Executes deleteProject.
     * @param projectId parameter
     */
    @Override
    @Transactional
    public void deleteProject(Integer projectId) {
        logger.info("Deleting project with ID: {}", projectId);
        
        // Check if project exists
        if (!projectRepository.existsById(projectId)) {
            logger.error("Project not found with ID: {}", projectId);
            throw new ProjectNotFoundException("Project not found with ID: " + projectId);
        }
        
        // Delete all issues related to this project via Feign Client
        try {
            logger.info("Calling Issue Service to delete issues for project ID: {}", projectId);
            ApiResponseDTO<Void> response = issueServiceClient.deleteIssuesByProject(projectId);
            logger.info("Issues deleted successfully: {}", response.message());
        } catch (Exception e) {
            logger.error("Error deleting issues for project ID: {}", projectId, e);
            throw new RuntimeException("Failed to delete issues for project: " + e.getMessage());
        }
        
        // Delete the project
        projectRepository.deleteById(projectId);
        logger.info("Project deleted successfully with ID: {}", projectId);
    }
    
    /**
     * Executes getProjectIssues.
     * @param projectId parameter
     * @return result
     */
    @Override
    @SuppressWarnings("unchecked")
    public List<IssueResponseDTO> getProjectIssues(Integer projectId) {
        logger.info("Fetching issues for project ID: {}", projectId);
        
        // Verify project exists
        Project project = projectRepository.findById(projectId)
                .orElseThrow(() -> {
                    logger.error("Project not found with ID: {}", projectId);
                    return new ProjectNotFoundException("Project not found with id: " + projectId);
                });
        
        logger.info("Project found: {}", project.getProjectName());
        
        // Call Issue Service via Feign Client
        ApiResponseDTO response = issueServiceClient.getIssuesByProject(projectId);
        List<IssueResponseDTO> issues = (List<IssueResponseDTO>) response.data();
        
        logger.info("Retrieved {} issues for project ID: {}", issues.size(), projectId);
        
        return issues;
    }
    
    /**
     * Executes getProjectIssuesByName.
     * @param projectName parameter
     * @return result
     */
    @Override
    @SuppressWarnings("unchecked")
    public List<IssueResponseDTO> getProjectIssuesByName(String projectName) {
        logger.info("Fetching issues for project name: {}", projectName);
        
        // Find project by name
        Project project = projectRepository.findByProjectName(projectName)
                .orElseThrow(() -> {
                    logger.error("Project not found with name: {}", projectName);
                    return new ProjectNotFoundException("Project not found with name: " + projectName);
                });
        
        logger.info("Project found: {} (ID: {})", project.getProjectName(), project.getProjectId());
        
        // Call Issue Service via Feign Client
        ApiResponseDTO response = issueServiceClient.getIssuesByProject(project.getProjectId());
        List<IssueResponseDTO> issues = (List<IssueResponseDTO>) response.data();
        
        logger.info("Retrieved {} issues for project name: {}", issues.size(), projectName);
        
        return issues;
    }
    
    /**
     * Maps Project entity to ProjectResponseDTO.
     * Manual mapping required because ProjectResponseDTO is a Java record.
     * @param project parameter
     * @return result
     */
    private ProjectResponseDTO mapToProjectResponse(Project project) {
        return new ProjectResponseDTO(
                project.getProjectId(),
                project.getProjectName(),
                project.getProjectOwnerId(),
                project.getStartDate(),
                project.getEndDate(),
                project.getCreatedAt(),
                project.getUpdatedAt()
        );
    }
}
