
package com.deloitte.its.service.Impl;

import com.deloitte.its.dto.IssueCreationRequestDTO;
import com.deloitte.its.dto.IssueResponseDTO;
import com.deloitte.its.dto.IssueUpdateRequestDTO;
import com.deloitte.its.entity.Issue;
import com.deloitte.its.enums.IssuePriority;
import com.deloitte.its.enums.IssueStatus;
import com.deloitte.its.enums.IssueType;
import com.deloitte.its.exception.DuplicateIssueException;  // ✅ NEW IMPORT
import com.deloitte.its.exception.InvalidIssueException;
import com.deloitte.its.exception.IssueNotFoundException;
import com.deloitte.its.repository.IssueRepository;
import com.deloitte.its.service.IssueService;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
/**
 * Represents IssueServiceImpl.
 */
public class IssueServiceImpl implements IssueService {
    
    private static final Logger logger = LoggerFactory.getLogger(IssueServiceImpl.class);
    
    @Autowired
    private IssueRepository issueRepository;
    
    @Override
    @Transactional
    /**
     * Executes createIssue.
     * @param request parameter
     * @return result
     */
    public IssueResponseDTO createIssue(IssueCreationRequestDTO request) {
        logger.info("Creating new issue: {}", request.summary());
        
        
        // Validate request
        request.validate();
        
        // ✅ NEW: Check for duplicate issue (same summary in same project)
        if (issueRepository.existsBySummaryAndProject(request.summary(), request.project())) {
            logger.warn("Duplicate issue detected - summary: '{}', project ID: {}", 
                    request.summary(), request.project());
            throw new DuplicateIssueException(request.summary(), request.project());
        }
        
        // Validate and convert enums
        IssueStatus issueStatus = validateAndConvertStatus(request.status());
        IssuePriority issuePriority = validateAndConvertPriority(request.priority());
        IssueType issueType = validateAndConvertType(request.type());
        
        // Create entity
        Issue issue = new Issue();
        issue.setSummary(request.summary());
        issue.setDescription(request.description());
        issue.setStatus(issueStatus);
        issue.setPriority(issuePriority);
        issue.setType(issueType);
        issue.setProject(request.project());
        issue.setAssignee(request.assignee());
        issue.setCreatedBy(request.createdBy());
        issue.setSprint(request.sprint());
        issue.setStoryPoint(request.storyPoint());
        issue.setTags(request.tags());
        
        Issue savedIssue = issueRepository.save(issue);
        logger.info("Issue created successfully with ID: {}", savedIssue.getId());
        
        return mapToIssueResponse(savedIssue);
    }
    
    @Override
    /**
     * Executes getAllIssues.
     * @return result
     */
    public List<IssueResponseDTO> getAllIssues() {
        logger.info("Fetching all issues");
        List<IssueResponseDTO> issues = issueRepository.findAll()
                .stream()
                .map(this::mapToIssueResponse)
                .toList();
        logger.info("Retrieved {} issues", issues.size());
        return issues;
    }
    
    @Override
    /**
     * Executes getIssueById.
     * @param id parameter
     * @return result
     */
    public IssueResponseDTO getIssueById(Integer id) {
        logger.info("Fetching issue with ID: {}", id);
        return issueRepository.findById(id)
                .map(this::mapToIssueResponse)
                .orElseThrow(() -> new IssueNotFoundException(id));
    }
    
    @Override
    @Transactional
    /**
     * Executes updateIssue.
     * @param id parameter
     * @param request parameter
     * @return result
     */
    public IssueResponseDTO updateIssue(Integer id, IssueUpdateRequestDTO request) {
        logger.info("Updating issue with ID: {}", id);
        
        Issue issue = issueRepository.findById(id)
                .orElseThrow(() -> new IssueNotFoundException(id));
        
        // Update fields if present
        request.summary().ifPresent(summary -> {
            if (summary.trim().isEmpty()) {
                throw new InvalidIssueException("Summary cannot be empty");
            }
            logger.debug("Updating issue summary to: {}", summary);
            issue.setSummary(summary);
        });
        
        request.description().ifPresent(description -> {
            logger.debug("Updating issue description");
            issue.setDescription(description);
        });
        
        request.status().ifPresent(status -> {
            IssueStatus issueStatus = validateAndConvertStatus(status);
            logger.debug("Updating issue status to: {}", issueStatus);
            issue.setStatus(issueStatus);
        });
        
        request.priority().ifPresent(priority -> {
            IssuePriority issuePriority = validateAndConvertPriority(priority);
            logger.debug("Updating issue priority to: {}", issuePriority);
            issue.setPriority(issuePriority);
        });
        
        request.type().ifPresent(type -> {
            IssueType issueType = validateAndConvertType(type);
            logger.debug("Updating issue type to: {}", issueType);
            issue.setType(issueType);
        });
        
        request.project().ifPresent(project -> {
            logger.debug("Updating project to: {}", project);
            issue.setProject(project);
        });
        
        request.assignee().ifPresent(assignee -> {
            logger.debug("Updating assignee to: {}", assignee);
            issue.setAssignee(assignee);
        });
        
        request.sprint().ifPresent(sprint -> {
            logger.debug("Updating sprint to: {}", sprint);
            issue.setSprint(sprint);
        });
        
        request.storyPoint().ifPresent(storyPoint -> {
            if (storyPoint < 0) {
                throw new InvalidIssueException("Story point cannot be negative");
            }
            logger.debug("Updating story point to: {}", storyPoint);
            issue.setStoryPoint(storyPoint);
        });
        
        request.tags().ifPresent(tags -> {
            logger.debug("Updating tags");
            issue.setTags(tags);
        });
        
        Issue updatedIssue = issueRepository.save(issue);
        logger.info("Issue updated successfully with ID: {}", id);
        
        return mapToIssueResponse(updatedIssue);
    }
    
    @Override
    @Transactional
    /**
     * Executes deleteIssue.
     * @param id parameter
     */
    public void deleteIssue(Integer id) {
        logger.info("Deleting issue with ID: {}", id);
        
        if (!issueRepository.existsById(id)) {
            throw new IssueNotFoundException(id);
        }
        
        issueRepository.deleteById(id);
        logger.info("Issue deleted successfully with ID: {}", id);
    }
    
    @Override
    /**
     * Executes getIssuesByProject.
     * @param projectId parameter
     * @return result
     */
    public List<IssueResponseDTO> getIssuesByProject(Integer projectId) {
        logger.info("Fetching issues for project: {}", projectId);
        List<IssueResponseDTO> issues = issueRepository.findByProject(projectId)
                .stream()
                .map(this::mapToIssueResponse)
                .toList();
        logger.info("Retrieved {} issues for project: {}", issues.size(), projectId);
        return issues;
    }
    
    @Override
    /**
     * Executes getIssuesByAssignee.
     * @param assignee parameter
     * @return result
     */
    public List<IssueResponseDTO> getIssuesByAssignee(Integer assignee) {
        logger.info("Fetching issues for assignee: {}", assignee);
        List<IssueResponseDTO> issues = issueRepository.findByAssignee(assignee)
                .stream()
                .map(this::mapToIssueResponse)
                .toList();
        logger.info("Retrieved {} issues for assignee: {}", issues.size(), assignee);
        return issues;
    }
    
    @Override
    /**
     * Executes getIssuesByCreatedBy.
     * @param createdBy parameter
     * @return result
     */
    public List<IssueResponseDTO> getIssuesByCreatedBy(Integer createdBy) {
        logger.info("Fetching issues created by: {}", createdBy);
        List<IssueResponseDTO> issues = issueRepository.findByCreatedBy(createdBy)
                .stream()
                .map(this::mapToIssueResponse)
                .toList();
        logger.info("Retrieved {} issues created by: {}", issues.size(), createdBy);
        return issues;
    }
    
    @Override
    /**
     * Executes getIssuesBySprint.
     * @param sprint parameter
     * @return result
     */
    public List<IssueResponseDTO> getIssuesBySprint(String sprint) {
        logger.info("Fetching issues for sprint: {}", sprint);
        List<IssueResponseDTO> issues = issueRepository.findBySprint(sprint)
                .stream()
                .map(this::mapToIssueResponse)
                .toList();
        logger.info("Retrieved {} issues for sprint: {}", issues.size(), sprint);
        return issues;
    }
    
    @Override
    /**
     * Executes getIssuesByOwner.
     * @param ownerId parameter
     * @return result
     */
    public List<IssueResponseDTO> getIssuesByOwner(Integer ownerId) {
        logger.info("Fetching issues for owner: {}", ownerId);
        List<IssueResponseDTO> issues = issueRepository.findByCreatedBy(ownerId)
                .stream()
                .map(this::mapToIssueResponse)
                .toList();
        logger.info("Retrieved {} issues for owner: {}", issues.size(), ownerId);
        return issues;
    }
    @Override
    @Transactional
    /**
     * Executes deleteIssuesByProject.
     * @param projectId parameter
     */
    public void deleteIssuesByProject(Integer projectId) {
        logger.info("Deleting all issues for project ID: {}", projectId);
        
        // Get count before deletion for logging
        List<Issue> issues = issueRepository.findByProject(projectId);
        int count = issues.size();
        
        if (count > 0) {
            issueRepository.deleteByProject(projectId);
            logger.info("Deleted {} issues for project ID: {}", count, projectId);
        } else {
            logger.info("No issues found for project ID: {}", projectId);
        }
    }
    // Helper methods
    /**
     * Executes validateAndConvertStatus.
     * @param status parameter
     * @return result
     */
    private IssueStatus validateAndConvertStatus(String status) {
        try {
            return IssueStatus.valueOf(status.toUpperCase());
        } catch (IllegalArgumentException e) {
            logger.error("Invalid status provided: {}", status);
            throw new InvalidIssueException(
                    "Invalid status. Must be OPEN, IN_PROGRESS, RESOLVED, CLOSED, or BLOCKED");
        }
    }
    
    /**
     * Executes validateAndConvertPriority.
     * @param priority parameter
     * @return result
     */
    private IssuePriority validateAndConvertPriority(String priority) {
        try {
            return IssuePriority.valueOf(priority.toUpperCase());
        } catch (IllegalArgumentException e) {
            logger.error("Invalid priority provided: {}", priority);
            throw new InvalidIssueException(
                    "Invalid priority. Must be LOW, MEDIUM, HIGH, or CRITICAL");
        }
    }
    
    /**
     * Executes validateAndConvertType.
     * @param type parameter
     * @return result
     */
    private IssueType validateAndConvertType(String type) {
        try {
            return IssueType.valueOf(type.toUpperCase());
        } catch (IllegalArgumentException e) {
            logger.error("Invalid type provided: {}", type);
            throw new InvalidIssueException(
                    "Invalid type. Must be BUG, FEATURE, TASK, STORY, EPIC, or SUBTASK");
        }
    }
    
    // Manual mapping method
    /**
     * Executes mapToIssueResponse.
     * @param issue parameter
     * @return result
     */
    private IssueResponseDTO mapToIssueResponse(Issue issue) {
        return new IssueResponseDTO(
                issue.getId(),
                issue.getSummary(),
                issue.getDescription(),
                issue.getStatus().name(),
                issue.getPriority().name(),
                issue.getType().name(),
                issue.getProject(),
                issue.getAssignee(),
                issue.getCreatedBy(),
                issue.getSprint(),
                issue.getStoryPoint(),
                issue.getTags(),
                issue.getCreatedOn(),
                issue.getLastUpdated()
        );
    }
}
