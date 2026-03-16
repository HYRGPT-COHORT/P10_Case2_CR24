
package com.deloitte.its.controller;

import com.deloitte.its.dto.ApiResponseDTO;
import com.deloitte.its.dto.IssueResponseDTO;
import com.deloitte.its.dto.LoginResponseDTO;
import com.deloitte.its.dto.ProjectResponseDTO;
import com.deloitte.its.dto.UserLoginRequestDTO;
import com.deloitte.its.dto.UserRegistrationRequestDTO;
import com.deloitte.its.dto.UserResponseDTO;
import com.deloitte.its.service.UserService;

import io.swagger.v3.oas.annotations.Operation;
import jakarta.validation.Valid;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;



/**
 * Represents UserController.
 */
@RestController
@RequestMapping("/api/users")
public class UserController {
    
    private static final Logger logger = LoggerFactory.getLogger(UserController.class);
    
    @Autowired
    private UserService userService;
    
    
    /**
     * Executes registerUser.
     * @param request parameter
     * @return result
     */
    @PostMapping
    @Operation(summary = "SignUp")
    public ResponseEntity<ApiResponseDTO> registerUser(@Valid @RequestBody UserRegistrationRequestDTO request) {
        logger.info("Registering user: {}", request.email());
        return ResponseEntity.status(HttpStatus.CREATED)
                .body(new ApiResponseDTO("Your account is created successfully", 
                                     userService.createUser(request)));
    }
    
      
    /**
     * Executes loginUser.
     * @param request parameter
     * @return result
     */
    @PostMapping("/login")
    @Operation(summary = "Login")
    public ResponseEntity<LoginResponseDTO> loginUser(@Valid @RequestBody UserLoginRequestDTO request) {
        logger.info("User login: {}", request.email());
        return ResponseEntity.status(HttpStatus.OK)
                .body(userService.loginUser(request));
    }
    
    
    /**
     * Executes getAllUsers.
     * @return result
     */
    @GetMapping
    @Operation(summary = "Getting all users")
    public ResponseEntity<List<UserResponseDTO>> getAllUsers() {
        logger.info("Fetching all users");
        return ResponseEntity.status(HttpStatus.OK)
                .body(userService.getAllUsers());
    }
    
    
    /**
     * Executes getUserById.
     * @param userId parameter
     * @return result
     */
    @GetMapping("/{userId}")
    @Operation(summary = "Getting Users by User ID")
    public ResponseEntity<UserResponseDTO> getUserById(@PathVariable Integer userId) {
        logger.info("Fetching user: {}", userId);
        return ResponseEntity.status(HttpStatus.OK)
                .body(userService.getUserById(userId));
    }
    
    
    /**
     * Executes getUserIssues.
     * @param userId parameter
     * @return result
     */
    @GetMapping("/{userId}/issues")
    @Operation(summary = "Getting issues created by User using User ID - Interservice")
    public ResponseEntity<ApiResponseDTO> responseEntity(@PathVariable Integer userId) {
        logger.info("GET /api/users/{}/issues - Fetching issues for user", userId);
        List<IssueResponseDTO> issues = userService.getUserIssues(userId);
        return ResponseEntity.ok(
            new ApiResponseDTO("User issues retrieved successfully", issues)
        );
    }
    
    
    /**
     * Executes getUserIssuesByEmail.
     * @param email parameter
     * @return result
     */
    @GetMapping("/useremail/{email}/issues")
    @Operation(summary = "Getting issues created by User using User EmailId - Interservice")
    public ResponseEntity<ApiResponseDTO> getUserIssuesByEmail(@PathVariable String email) {
        logger.info("Fetching issues for user email: {}", email);
        List<IssueResponseDTO> issues = userService.getUserIssuesByEmail(email);
        return ResponseEntity.ok(new ApiResponseDTO("User issues retrieved successfully", issues));
    }
    
    
    /**
     * Executes getUserProjects.
     * @param userId parameter
     * @return result
     */
    @GetMapping("/{userId}/projects")
    @Operation(summary = "Getting Projects created by User using UserID - Interservice")
    public ResponseEntity<ApiResponseDTO<List<ProjectResponseDTO>>> getUserProjects(@PathVariable Integer userId) {
        logger.info("GET /api/users/{}/projects - Fetching projects for user", userId);
        List<ProjectResponseDTO> projects = userService.getUserProjects(userId);
        ApiResponseDTO<List<ProjectResponseDTO>> response = new ApiResponseDTO<>(
                "Projects retrieved successfully for user",
                projects
        );
        return ResponseEntity.ok(response);
    }
}

