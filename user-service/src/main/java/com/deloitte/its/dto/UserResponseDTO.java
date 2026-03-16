package com.deloitte.its.dto;

import java.time.LocalDateTime;

public class UserResponseDTO {
    
    private Integer userId;
    private String name;
    private String email;
    private String profile;
    private String role;
    private LocalDateTime createdAt;
    
    
    public UserResponseDTO() {
    }
    
    
    public UserResponseDTO(Integer userId, String name, String email, 
                          String profile, String role, LocalDateTime createdAt) {
        this.userId = userId;
        this.name = name;
        this.email = email;
        this.profile = profile;
        this.role = role;
        this.createdAt = createdAt;
    }
    
    // Getters with "get" prefix (REQUIRED)
    public Integer getUserId() {
        return userId;
    }
    
    public String getName() {
        return name;
    }
    
    public String getEmail() {
        return email;
    }
    
    public String getProfile() {
        return profile;
    }
    
    public String getRole() {
        return role;
    }
    
    public LocalDateTime getCreatedAt() {
        return createdAt;
    }
    
    // Setters (REQUIRED)
    public void setUserId(Integer userId) {
        this.userId = userId;
    }
    
    public void setName(String name) {
        this.name = name;
    }
    
    public void setEmail(String email) {
        this.email = email;
    }
    
    public void setProfile(String profile) {
        this.profile = profile;
    }
    
    public void setRole(String role) {
        this.role = role;
    }
    
    public void setCreatedAt(LocalDateTime createdAt) {
        this.createdAt = createdAt;
    }
}
