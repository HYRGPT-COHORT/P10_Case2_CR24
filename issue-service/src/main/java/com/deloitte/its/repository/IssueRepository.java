
package com.deloitte.its.repository;

import com.deloitte.its.entity.Issue;
import com.deloitte.its.enums.IssuePriority;
import com.deloitte.its.enums.IssueStatus;
import com.deloitte.its.enums.IssueType;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
/**
 * Represents IssueRepository.
 */
public interface IssueRepository extends JpaRepository<Issue, Integer> {
    
    // Find issues by project
    /**
     * Finds issues by project identifier.
     * @param project project identifier
     * @return matching issues
     */
    List<Issue> findByProject(Integer project);
    
    // Find issues by assignee
    /**
     * Finds issues by assignee identifier.
     * @param assignee assignee identifier
     * @return matching issues
     */
    List<Issue> findByAssignee(Integer assignee);
    
    // Find issues by creator
    /**
     * Finds issues by creator identifier.
     * @param createdBy creator identifier
     * @return matching issues
     */
    List<Issue> findByCreatedBy(Integer createdBy);
    
    // Find issues by status
    /**
     * Finds issues by status.
     * @param status issue status
     * @return matching issues
     */
    List<Issue> findByStatus(IssueStatus status);
    
    // Find issues by priority
    /**
     * Finds issues by priority.
     * @param priority issue priority
     * @return matching issues
     */
    List<Issue> findByPriority(IssuePriority priority);
    
    // Find issues by type
    /**
     * Finds issues by type.
     * @param type issue type
     * @return matching issues
     */
    List<Issue> findByType(IssueType type);
    
    // Find issues by sprint
    /**
     * Finds issues by sprint.
     * @param sprint sprint name
     * @return matching issues
     */
    List<Issue> findBySprint(String sprint);
    
    // Find issues by project and status
    /**
     * Finds issues by project and status.
     * @param project project identifier
     * @param status issue status
     * @return matching issues
     */
    List<Issue> findByProjectAndStatus(Integer project, IssueStatus status);
    
    // Find issues by project and assignee
    /**
     * Finds issues by project and assignee.
     * @param project project identifier
     * @param assignee assignee identifier
     * @return matching issues
     */
    List<Issue> findByProjectAndAssignee(Integer project, Integer assignee);
    
    /**
     * Checks if an issue already exists for summary and project.
     * @param summary issue summary
     * @param project project identifier
     * @return true when a match exists
     */
    boolean existsBySummaryAndProject(String summary, Integer project);

    /**
     * Deletes issues by project identifier.
     * @param projectId project identifier
     */
    void deleteByProject(Integer projectId);
}
