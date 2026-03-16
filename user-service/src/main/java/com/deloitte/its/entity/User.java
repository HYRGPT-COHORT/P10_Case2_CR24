
package com.deloitte.its.entity;

import jakarta.persistence.*;


import java.time.LocalDateTime;
import com.deloitte.its.enums.UserRole;

@Entity
@Table(name = "user")
/**
 * Represents User.
 */
public class User {
    
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer userId;
    
    @Column(name = "name", nullable = false)
    private String name;
    
    @Column(name = "email", nullable = false, unique = true)
    private String email;
    
    @Column(name = "password", nullable = false)
    private String password;
    
    @Column(name = "profile")
    private String profile;
    
    @Enumerated(EnumType.ORDINAL)
    @Column(name = "role", nullable = false, columnDefinition = "TINYINT")
    private UserRole role;
    
    @Column(name = "created_at")
    private LocalDateTime createdAt;
    
    // Constructors
    /**
     * Creates a new instance.
     */
    public User() {
    }
    
    /**
     * Creates a new instance.
     * @param userId parameter
     * @param name parameter
     * @param email parameter
     * @param password parameter
     * @param profile parameter
     * @param role parameter
     * @param createdAt parameter
     */
    public User(Integer userId, String name, String email, String password, 
                String profile, UserRole role, LocalDateTime createdAt) {
        this.userId = userId;
        this.name = name;
        this.email = email;
        this.password = password;
        this.profile = profile;
        this.role = role;
        this.createdAt = createdAt;
    }
    
    // Getters and Setters
    /**
     * Executes getUserId.
     * @return result
     */
    public Integer getUserId() {
        return userId;
    }
    
    /**
     * Executes setUserId.
     * @param userId parameter
     */
    public void setUserId(Integer userId) {
        this.userId = userId;
    }
    
    /**
     * Executes getName.
     * @return result
     */
    public String getName() {
        return name;
    }
    
    /**
     * Executes setName.
     * @param name parameter
     */
    public void setName(String name) {
        this.name = name;
    }
    
    /**
     * Executes getEmail.
     * @return result
     */
    public String getEmail() {
        return email;
    }
    
    /**
     * Executes setEmail.
     * @param email parameter
     */
    public void setEmail(String email) {
        this.email = email;
    }
    
    /**
     * Executes getPassword.
     * @return result
     */
    public String getPassword() {
        return password;
    }
    
    /**
     * Executes setPassword.
     * @param password parameter
     */
    public void setPassword(String password) {
        this.password = password;
    }
    
    /**
     * Executes getProfile.
     * @return result
     */
    public String getProfile() {
        return profile;
    }
    
    /**
     * Executes setProfile.
     * @param profile parameter
     */
    public void setProfile(String profile) {
        this.profile = profile;
    }
    
    /**
     * Executes getRole.
     * @return result
     */
    public UserRole getRole() {
        return role;
    }
    
    /**
     * Executes setRole.
     * @param role parameter
     */
    public void setRole(UserRole role) {
        this.role = role;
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
    
    @PrePersist
    /**
     * Executes onCreate.
     */
    protected void onCreate() {
        createdAt = LocalDateTime.now();
    }
  
}
