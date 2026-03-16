
package com.deloitte.its.service.Impl;

import com.deloitte.its.client.IssueServiceClient;
import com.deloitte.its.dto.ApiResponseDTO;
import com.deloitte.its.dto.IssueResponseDTO;
import com.deloitte.its.dto.LoginResponseDTO;
import com.deloitte.its.dto.ProjectResponseDTO;
import com.deloitte.its.dto.UserLoginRequestDTO;
import com.deloitte.its.dto.UserRegistrationRequestDTO;
import com.deloitte.its.dto.UserResponseDTO;
import com.deloitte.its.entity.User;
import com.deloitte.its.enums.UserRole;
import com.deloitte.its.exception.DuplicateEmailException;
import com.deloitte.its.exception.InvalidCredentialsException;
import com.deloitte.its.exception.UserNotFoundException;
import com.deloitte.its.repository.UserRepository;
import com.deloitte.its.service.UserService;
import org.springframework.http.ResponseEntity;
import org.modelmapper.ModelMapper;
import org.modelmapper.config.Configuration.AccessLevel;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.core.ParameterizedTypeReference;
import org.springframework.http.HttpMethod;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestTemplate;
import com.fasterxml.jackson.core.type.TypeReference;
import com.fasterxml.jackson.databind.ObjectMapper;

import jakarta.validation.Valid;

import java.util.ArrayList;
import java.util.Map;

import java.util.List;



/**
 * Represents UserServiceImpl.
 */
@Service
public class UserServiceImpl implements UserService {
    
    private static final Logger logger = LoggerFactory.getLogger(UserServiceImpl.class);
    
    @Autowired
    private UserRepository userRepository;
    @Autowired
    private PasswordEncoder passwordEncoder;
    @Autowired
    private IssueServiceClient issueServiceClient;
    @Autowired
    private RestTemplate restTemplate;
    @Value("${project.service.url}")
    private String projectServiceUrl;

    @Autowired
    private ModelMapper modelMapper;
    
    

    /**
     * Executes createUser.
     * @param request parameter
     * @return result
     */
    @Override
    public UserResponseDTO createUser(UserRegistrationRequestDTO request) {
        logger.info("Creating new user with email: {}", request.email());
        
        // Check for duplicate email
        if (userRepository.existsByEmail(request.email())) {
            logger.warn("Attempt to register with existing email: {}", request.email());
            throw new DuplicateEmailException("Email already exists");
        }
        
        // Convert string to enum
        UserRole userRole;
        try {
            userRole = UserRole.valueOf(request.role().toUpperCase());
            logger.debug("User role set to: {}", userRole);
        } catch (IllegalArgumentException e) {
            logger.error("Invalid role provided: {}", request.role());
            throw new IllegalArgumentException("Invalid role. Must be ASSIGNEE or PROJECT_OWNER");
        }
        
        // Create new user
        User user = new User();
        user.setName(request.name());
        user.setEmail(request.email());
        user.setPassword(passwordEncoder.encode(request.password()));
        user.setProfile(request.profile());
        user.setRole(userRole);
        
        
        User savedUser = userRepository.save(user);
        logger.info("User created successfully with ID: {}", savedUser.getUserId());
        
        return mapToUserResponse(savedUser);
    }
    
    
    /**
     * Executes loginUser.
     * @param request parameter
     * @return result
     */
    @Override
    public LoginResponseDTO loginUser(UserLoginRequestDTO request) {
        logger.info("Login attempt for email: {}", request.email());
        
        User user = userRepository.findByEmail(request.email())
                .orElseThrow(() -> {
                    logger.warn("Login failed - user not found: {}", request.email());
                    return new UserNotFoundException("User Not Found");
                });
        
        if (!passwordEncoder.matches(request.password(), user.getPassword())) {
            logger.warn("Login failed - invalid password for email: {}", request.email());
            throw new InvalidCredentialsException("Invalid email or password");
        }
        
        logger.info("User logged in successfully: {}", request.email());
        
        return new LoginResponseDTO(
                "Login successful",
                mapToUserResponse(user)
        );
    }
    
    
    /**
     * Executes getAllUsers.
     * @return result
     */
    @Override
    public List<UserResponseDTO> getAllUsers() {
        logger.info("Fetching all users");
        
        List<UserResponseDTO> users = userRepository.findAll()
                .stream()
                .map(this::mapToUserResponse)
                .toList();
        
        logger.info("Retrieved {} users", users.size());
        return users;
    }
    
    
    /**
     * Executes getUserById.
     * @param userId parameter
     * @return result
     */
    @Override
    public UserResponseDTO getUserById(Integer userId) {
        logger.info("Fetching user with ID: {}", userId);
        
        User user = userRepository.findById(userId)
                .orElseThrow(() -> {
                    logger.error("User not found with ID: {}", userId);
                    return new UserNotFoundException("User not found with id: " + userId);
                });
        
        logger.info("User found with ID: {}", userId);
        return mapToUserResponse(user);
    }
   
    

    /**
     * Executes getUserIssues.
     * @param userId parameter
     * @return result
     */
    @Override
    @SuppressWarnings("unchecked")
    public List<IssueResponseDTO> getUserIssues(Integer userId) {
        logger.info("Fetching issues for user ID: {}", userId);
        
        User user = userRepository.findById(userId)
                .orElseThrow(() -> {
                    logger.error("User not found with ID: {}", userId);
                    return new UserNotFoundException("User not found with id: " + userId);
                });
        
        logger.info("User found: {} with role: {}", user.getName(), user.getRole());
        
        ApiResponseDTO response;
        
        if (user.getRole() == UserRole.PROJECT_OWNER) {
            logger.info("Fetching issues where user is owner");
            response = issueServiceClient.getIssuesByOwner(userId);
        } else if (user.getRole() == UserRole.ASSIGNEE) {
            logger.info("Fetching issues where user is assignee");
            response = issueServiceClient.getIssuesByAssignee(userId);
        } else {
            logger.warn("Unknown user role: {}", user.getRole());
            throw new IllegalArgumentException("Invalid user role");
        }
        
        // ✅ Simple cast (works because Feign deserializes to List automatically)
        List<IssueResponseDTO> issues = (List<IssueResponseDTO>) response.data();
        
        logger.info("Retrieved {} issues for user ID: {}", issues.size(), userId);
        
        return issues;
    }
    
    /**
     * Executes getUserIssuesByEmail.
     * @param email parameter
     * @return result
     */
    @Override
    @SuppressWarnings("unchecked")
    public List<IssueResponseDTO> getUserIssuesByEmail(String email) {
        logger.info("Fetching issues for user email: {}", email);
        
        // Find user by email
        User user = userRepository.findByEmail(email)
                .orElseThrow(() -> {
                    logger.error("User not found with email: {}", email);
                    return new UserNotFoundException("User not found with email: " + email);
                });
        
        logger.info("User found: {} (ID: {}) with role: {}", user.getName(), user.getUserId(), user.getRole());
        
        ApiResponseDTO response;
        
        // Check user role and fetch appropriate issues
        if (user.getRole() == UserRole.PROJECT_OWNER) {
            logger.info("Fetching issues where user is owner");
            response = issueServiceClient.getIssuesByOwner(user.getUserId());
        } else if (user.getRole() == UserRole.ASSIGNEE) {
            logger.info("Fetching issues where user is assignee");
            response = issueServiceClient.getIssuesByAssignee(user.getUserId());
        } else {
            logger.warn("Unknown user role: {}", user.getRole());
            throw new IllegalArgumentException("Invalid user role");
        }
        
        List<IssueResponseDTO> issues = (List<IssueResponseDTO>) response.data();
        
        logger.info("Retrieved {} issues for user email: {}", issues.size(), email);
        
        return issues;
    }
    
    /**
     * Executes getUserProjects.
     * @param userId parameter
     * @return result
     */
    @Override
    public List<ProjectResponseDTO> getUserProjects(Integer userId) {
        logger.info("Fetching projects for user ID: {}", userId);
        
        // Verify user exists
        User user = userRepository.findById(userId)
                .orElseThrow(() -> {
                    logger.error("User not found with ID: {}", userId);
                    return new UserNotFoundException("User not found with ID: " + userId);
                });
        
        logger.info("User found: {} (ID: {})", user.getName(), userId);
        
        // Build URL using service name (load balancer will resolve it)
        String url = projectServiceUrl + "/api/projects/owner/" + userId;
        
        try {
            logger.info("Calling Project Service at: {}", url);
            
            // Get response as Map
            ResponseEntity<Map> response = restTemplate.exchange(
                    url,
                    HttpMethod.GET,
                    null,
                    Map.class
            );
            
            // Extract data from ApiResponseDTO structure
            List<ProjectResponseDTO> projects = new java.util.ArrayList<>();
            Map<String, Object> body = response.getBody();
            
            if (body != null && body.containsKey("data")) {
                Object data = body.get("data");
                
                // Convert LinkedHashMap list to ProjectResponseDTO list
                if (data instanceof List) {
                    com.fasterxml.jackson.databind.ObjectMapper mapper = 
                        new com.fasterxml.jackson.databind.ObjectMapper();
                    mapper.findAndRegisterModules(); // For LocalDate/LocalDateTime
                    
                    projects = mapper.convertValue(
                        data, 
                        new com.fasterxml.jackson.core.type.TypeReference<List<ProjectResponseDTO>>() {}
                    );
                }
            }
            
            logger.info("Retrieved {} projects for user ID: {}", projects.size(), userId);
            return projects;
            
        } catch (Exception e) {
            logger.error("Error calling Project Service: {}", e.getMessage(), e);
            throw new RuntimeException("Failed to fetch projects from Project Service: " + e.getMessage());
        }
    }
    
    
    /**
     * Executes mapToUserResponse.
     * @param user parameter
     * @return result
     */
    private UserResponseDTO mapToUserResponse(User user) {
        // Direct mapping without ModelMapper
       // return new UserResponseDTO(
       //         user.getUserId(),
       //         user.getName(),
       //         user.getEmail(),
        //        user.getProfile(),
       //         user.getRole().name(),  // Converts ASSIGNEE/PROJECT_OWNER enum to String
       //         user.getCreatedAt()
       // );
    	
    	
        return modelMapper.map(user, UserResponseDTO.class);
    }

}
