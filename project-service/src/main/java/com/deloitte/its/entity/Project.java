package com.deloitte.its.entity;

import jakarta.persistence.*;
import java.time.LocalDate;
import java.time.LocalDateTime;


@Entity
@Table(name = "project")
/**
 * Represents Project.
 */
public class Project {
    
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
   
    private Integer projectId;
    
    @Column(name = "project_name", nullable = false, length = 100)
    private String projectName;
    
    @Column(name = "project_owner_id", nullable = false)
    private Integer projectOwnerId;
    
    @Column(name = "start_date", nullable = false)
    private LocalDate startDate;
    
    @Column(name = "end_date", nullable = false)
    private LocalDate endDate;
    
    @Column(name = "created_at")
    private LocalDateTime createdAt;
    
    @Column(name = "updated_at")
    private LocalDateTime updatedAt;
    
    // Constructors
    /**
     * Creates a new instance.
     */
    public Project() {
    }
    
    /**
     * Creates a new instance.
     * @param projectId parameter
     * @param projectName parameter
     * @param productOwnerId parameter
     * @param startDate parameter
     * @param endDate parameter
     * @param createdAt parameter
     * @param updatedAt parameter
     */
    public Project(Integer projectId, String projectName, Integer projectOwnerId, 
                   LocalDate startDate, LocalDate endDate, LocalDateTime createdAt, 
                   LocalDateTime updatedAt) {
        this.projectId = projectId;
        this.projectName = projectName;
        this.projectOwnerId = projectOwnerId;
        this.startDate = startDate;
        this.endDate = endDate;
        this.createdAt = createdAt;
        this.updatedAt = updatedAt;
    }
    
    // Getters and Setters
    /**
     * Executes getProjectId.
     * @return result
     */
    public Integer getProjectId() {
        return projectId;
    }
    
    /**
     * Executes setProjectId.
     * @param projectId parameter
     */
    public void setProjectId(Integer projectId) {
        this.projectId = projectId;
    }
    
    /**
     * Executes getProjectName.
     * @return result
     */
    public String getProjectName() {
        return projectName;
    }
    
    /**
     * Executes setProjectName.
     * @param projectName parameter
     */
    public void setProjectName(String projectName) {
        this.projectName = projectName;
    }
    
    /**
     * Executes getProductOwnerId.
     * @return result
     */
    public Integer getProjectOwnerId() {
        return projectOwnerId;
    }
    
    /**
     * Executes setProductOwnerId.
     * @param productOwnerId parameter
     */
    public void setProjectOwnerId(Integer projectOwnerId) {
        this.projectOwnerId = projectOwnerId;
    }
    
    /**
     * Executes getStartDate.
     * @return result
     */
    public LocalDate getStartDate() {
        return startDate;
    }
    
    /**
     * Executes setStartDate.
     * @param startDate parameter
     */
    public void setStartDate(LocalDate startDate) {
        this.startDate = startDate;
    }
    
    /**
     * Executes getEndDate.
     * @return result
     */
    public LocalDate getEndDate() {
        return endDate;
    }
    
    /**
     * Executes setEndDate.
     * @param endDate parameter
     */
    public void setEndDate(LocalDate endDate) {
        this.endDate = endDate;
    }
    
    /**
     * Executes getCreatedAt.
     * @return result
     */
    public LocalDateTime getCreatedAt() {
        return createdAt;
    }
    
    /**
     * Executes setCreatedAt.
     * @param createdAt parameter
     */
    public void setCreatedAt(LocalDateTime createdAt) {
        this.createdAt = createdAt;
    }
    
    /**
     * Executes getUpdatedAt.
     * @return result
     */
    public LocalDateTime getUpdatedAt() {
        return updatedAt;
    }
    
    /**
     * Executes setUpdatedAt.
     * @param updatedAt parameter
     */
    public void setUpdatedAt(LocalDateTime updatedAt) {
        this.updatedAt = updatedAt;
    }
    
    @PrePersist
    /**
     * Executes onCreate.
     */
    protected void onCreate() {
        createdAt = LocalDateTime.now();
        updatedAt = LocalDateTime.now();
    }
    
    @PreUpdate
    /**
     * Executes onUpdate.
     */
    protected void onUpdate() {
        updatedAt = LocalDateTime.now();
    }
}