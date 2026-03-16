
package com.deloitte.its.service;

import com.deloitte.its.dto.IssueResponseDTO;
import com.deloitte.its.dto.LoginResponseDTO;
import com.deloitte.its.dto.ProjectResponseDTO;
import com.deloitte.its.dto.UserLoginRequestDTO;
import com.deloitte.its.dto.UserRegistrationRequestDTO;
import com.deloitte.its.dto.UserResponseDTO;

import java.util.List;

/**
 * Represents UserService.
 */
public interface UserService {
 
 /**
  * Create a new user account
  * @param request User registration details
  * @return Created user response
  * @throws DuplicateEmailException if email already exists
  * @throws IllegalArgumentException if role is invalid
  */
 UserResponseDTO createUser(UserRegistrationRequestDTO request);
 
 /**
  * Authenticate user and perform login
  * @param request Login credentials
  * @return Login response with user details
  * @throws InvalidCredentialsException if credentials are invalid
  */
 LoginResponseDTO loginUser(UserLoginRequestDTO request);
 
 /**
  * Retrieve all users in the system
  * @return List of all users
  */
 List<UserResponseDTO> getAllUsers();
 
 /**
  * Get user by ID
  * @param userId User ID
  * @return User details
  * @throws UserNotFoundException if user not found
  */
 UserResponseDTO getUserById(Integer userId);
 
 /**
  * Get Project Issues by UserID using Feign Client
  * @param userId User ID
  * @return Issue details
  * @throws IssueNotFoundException if Issue not found
  */
 List<IssueResponseDTO> getUserIssues(Integer userId);
 
 /**
  * Get Project Issues by UserEmail using Feign Client
  * @param userEmail UserEmail
  * @return Issue details
  * @throws IssueNotFoundException if Issue not found
  */
 
 List<IssueResponseDTO> getUserIssuesByEmail(String email);
 
 /**
  * Get Project by UserID using Feign Client
  * @param userId User ID
  * @return Project details
  * @throws ProjectNotFoundException if Project not found
  */
 
 List<ProjectResponseDTO> getUserProjects(Integer userId);
}
