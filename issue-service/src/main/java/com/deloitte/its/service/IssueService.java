
package com.deloitte.its.service;

import com.deloitte.its.dto.IssueCreationRequestDTO;
import com.deloitte.its.dto.IssueResponseDTO;
import com.deloitte.its.dto.IssueUpdateRequestDTO;

import java.util.List;

/**
 * Represents IssueService.
 */
public interface IssueService {
    
    /**
     * Creates a new issue.
     * @param request issue creation request
     * @return created issue response
     */
    IssueResponseDTO createIssue(IssueCreationRequestDTO request);
    
    /**
     * Retrieves all issues.
     * @return issue list
     */
    List<IssueResponseDTO> getAllIssues();
    
    /**
     * Retrieves an issue by identifier.
     * @param id issue identifier
     * @return issue response
     */
    IssueResponseDTO getIssueById(Integer id);
    
    /**
     * Updates an issue by identifier.
     * @param id issue identifier
     * @param request update request
     * @return updated issue response
     */
    IssueResponseDTO updateIssue(Integer id, IssueUpdateRequestDTO request);
    
    /**
     * Deletes an issue by identifier.
     * @param id issue identifier
     */
    void deleteIssue(Integer id);
    
    /**
     * Retrieves issues by project.
     * @param project project identifier
     * @return issue list
     */
    List<IssueResponseDTO> getIssuesByProject(Integer project);
    
    /**
     * Retrieves issues by assignee.
     * @param assignee assignee identifier
     * @return issue list
     */
    List<IssueResponseDTO> getIssuesByAssignee(Integer assignee);
    
    /**
     * Retrieves issues by creator.
     * @param createdBy creator identifier
     * @return issue list
     */
    List<IssueResponseDTO> getIssuesByCreatedBy(Integer createdBy);
    
    /**
     * Retrieves issues by sprint.
     * @param sprint sprint value
     * @return issue list
     */
    List<IssueResponseDTO> getIssuesBySprint(String sprint);

    /**
     * Retrieves issues by owner.
     * @param ownerId owner identifier
     * @return issue list
     */
    List<IssueResponseDTO> getIssuesByOwner(Integer ownerId);

    /**
     * Deletes issues by project identifier.
     * @param projectId project identifier
     */
    void deleteIssuesByProject(Integer projectId);
}
