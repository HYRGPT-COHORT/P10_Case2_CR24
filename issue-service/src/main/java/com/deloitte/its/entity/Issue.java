
package com.deloitte.its.entity;

import com.deloitte.its.enums.IssuePriority;
import com.deloitte.its.enums.IssueStatus;
import com.deloitte.its.enums.IssueType;
import jakarta.persistence.*;
import java.time.LocalDate;

@Entity
@Table(name = "issue")
/**
 * Represents Issue.
 */
public class Issue {
    
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "id")
    private Integer id;
    
    @Column(name = "summary", nullable = false)
    private String summary;
    
    @Column(name = "description", length = 255)
    private String description;
    
    @Enumerated(EnumType.STRING)
    @Column(name = "status", nullable = false)
    private IssueStatus status;
    
    @Enumerated(EnumType.STRING)
    @Column(name = "priority", nullable = false)
    private IssuePriority priority;
    
    @Enumerated(EnumType.STRING)
    @Column(name = "type", nullable = false)
    private IssueType type;
    
    @Column(name = "project", nullable = false)
    private Integer project;
    
    @Column(name = "assignee")
    private Integer assignee;
    
    @Column(name = "created_by", nullable = false)
    private Integer createdBy;
    
    @Column(name = "sprint")
    private String sprint;
    
    @Column(name = "story_point")
    private Integer storyPoint;
    
    @Column(name = "tags")
    private String tags;
    
    @Column(name = "created_on")
    private LocalDate createdOn;
    
    @Column(name = "last_updated")
    private LocalDate lastUpdated;
    
    // Constructors
    /**
     * Creates a new instance.
     */
    public Issue() {
    }
    
    /**
     * Creates a new instance.
     * @param id parameter
     * @param summary parameter
     * @param description parameter
     * @param status parameter
     * @param priority parameter
     * @param type parameter
     * @param project parameter
     * @param assignee parameter
     * @param createdBy parameter
     * @param sprint parameter
     * @param storyPoint parameter
     * @param tags parameter
     * @param createdOn parameter
     * @param lastUpdated parameter
     */
    public Issue(Integer id, String summary, String description, IssueStatus status, 
                 IssuePriority priority, IssueType type, Integer project, Integer assignee, 
                 Integer createdBy, String sprint, Integer storyPoint, String tags, 
                 LocalDate createdOn, LocalDate lastUpdated) {
        this.id = id;
        this.summary = summary;
        this.description = description;
        this.status = status;
        this.priority = priority;
        this.type = type;
        this.project = project;
        this.assignee = assignee;
        this.createdBy = createdBy;
        this.sprint = sprint;
        this.storyPoint = storyPoint;
        this.tags = tags;
        this.createdOn = createdOn;
        this.lastUpdated = lastUpdated;
    }
    
    // Getters and Setters
    /**
     * Executes getId.
     * @return result
     */
    public Integer getId() {
        return id;
    }
    
    /**
     * Executes setId.
     * @param id parameter
     */
    public void setId(Integer id) {
        this.id = id;
    }
    
    /**
     * Executes getSummary.
     * @return result
     */
    public String getSummary() {
        return summary;
    }
    
    /**
     * Executes setSummary.
     * @param summary parameter
     */
    public void setSummary(String summary) {
        this.summary = summary;
    }
    
    /**
     * Executes getDescription.
     * @return result
     */
    public String getDescription() {
        return description;
    }
    
    /**
     * Executes setDescription.
     * @param description parameter
     */
    public void setDescription(String description) {
        this.description = description;
    }
    
    /**
     * Executes getStatus.
     * @return result
     */
    public IssueStatus getStatus() {
        return status;
    }
    
    /**
     * Executes setStatus.
     * @param status parameter
     */
    public void setStatus(IssueStatus status) {
        this.status = status;
    }
    
    /**
     * Executes getPriority.
     * @return result
     */
    public IssuePriority getPriority() {
        return priority;
    }
    
    /**
     * Executes setPriority.
     * @param priority parameter
     */
    public void setPriority(IssuePriority priority) {
        this.priority = priority;
    }
    
    /**
     * Executes getType.
     * @return result
     */
    public IssueType getType() {
        return type;
    }
    
    /**
     * Executes setType.
     * @param type parameter
     */
    public void setType(IssueType type) {
        this.type = type;
    }
    
    /**
     * Executes getProject.
     * @return result
     */
    public Integer getProject() {
        return project;
    }
    
    /**
     * Executes setProject.
     * @param project parameter
     */
    public void setProject(Integer project) {
        this.project = project;
    }
    
    /**
     * Executes getAssignee.
     * @return result
     */
    public Integer getAssignee() {
        return assignee;
    }
    
    /**
     * Executes setAssignee.
     * @param assignee parameter
     */
    public void setAssignee(Integer assignee) {
        this.assignee = assignee;
    }
    
    /**
     * Executes getCreatedBy.
     * @return result
     */
    public Integer getCreatedBy() {
        return createdBy;
    }
    
    /**
     * Executes setCreatedBy.
     * @param createdBy parameter
     */
    public void setCreatedBy(Integer createdBy) {
        this.createdBy = createdBy;
    }
    
    /**
     * Executes getSprint.
     * @return result
     */
    public String getSprint() {
        return sprint;
    }
    
    /**
     * Executes setSprint.
     * @param sprint parameter
     */
    public void setSprint(String sprint) {
        this.sprint = sprint;
    }
    
    /**
     * Executes getStoryPoint.
     * @return result
     */
    public Integer getStoryPoint() {
        return storyPoint;
    }
    
    /**
     * Executes setStoryPoint.
     * @param storyPoint parameter
     */
    public void setStoryPoint(Integer storyPoint) {
        this.storyPoint = storyPoint;
    }
    
    /**
     * Executes getTags.
     * @return result
     */
    public String getTags() {
        return tags;
    }
    
    /**
     * Executes setTags.
     * @param tags parameter
     */
    public void setTags(String tags) {
        this.tags = tags;
    }
    
    /**
     * Executes getCreatedOn.
     * @return result
     */
    public LocalDate getCreatedOn() {
        return createdOn;
    }
    
    /**
     * Executes setCreatedOn.
     * @param createdOn parameter
     */
    public void setCreatedOn(LocalDate createdOn) {
        this.createdOn = createdOn;
    }
    
    /**
     * Executes getLastUpdated.
     * @return result
     */
    public LocalDate getLastUpdated() {
        return lastUpdated;
    }
    
    /**
     * Executes setLastUpdated.
     * @param lastUpdated parameter
     */
    public void setLastUpdated(LocalDate lastUpdated) {
        this.lastUpdated = lastUpdated;
    }
    
    @PrePersist
    /**
     * Executes onCreate.
     */
    protected void onCreate() {
        createdOn = LocalDate.now();
        lastUpdated = LocalDate.now();
    }
    
    @PreUpdate
    /**
     * Executes onUpdate.
     */
    protected void onUpdate() {
        lastUpdated = LocalDate.now();
    }
}
