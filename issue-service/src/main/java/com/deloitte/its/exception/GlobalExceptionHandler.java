
package com.deloitte.its.exception;

import com.deloitte.its.dto.ErrorResponseDTO;
import jakarta.servlet.http.HttpServletRequest;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.http.converter.HttpMessageNotReadableException;
import org.springframework.validation.FieldError;
import org.springframework.web.bind.MethodArgumentNotValidException;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;
import org.springframework.web.method.annotation.MethodArgumentTypeMismatchException;

import java.util.stream.Collectors;

@RestControllerAdvice
/**
 * Represents GlobalExceptionHandler.
 */
public class GlobalExceptionHandler {
    
    private static final Logger logger = LoggerFactory.getLogger(GlobalExceptionHandler.class);
    
    // Custom Exception: Issue Not Found (404)
    /**
     * Executes handleIssueNotFoundException.
     * @param ex parameter
     * @param request parameter
     * @return result
     */
    @ExceptionHandler(IssueNotFoundException.class)
    public ResponseEntity<ErrorResponseDTO> handleIssueNotFoundException(
            IssueNotFoundException ex, 
            HttpServletRequest request) {
        logger.error("Issue not found: {}", ex.getMessage());
        
        ErrorResponseDTO errorResponse = new ErrorResponseDTO(
                HttpStatus.NOT_FOUND.value(),
                ex.getMessage(),
                request.getRequestURI()
        );
        
        return ResponseEntity.status(HttpStatus.NOT_FOUND).body(errorResponse);
    }
    
    
    // Custom Exception: Invalid Issue Data (400)
    /**
     * Executes handleInvalidIssueException.
     * @param ex parameter
     * @param request parameter
     * @return result
     */
    @ExceptionHandler(InvalidIssueException.class)
    public ResponseEntity<ErrorResponseDTO> handleInvalidIssueException(
            InvalidIssueException ex, 
            HttpServletRequest request) {
        logger.error("Invalid issue data: {}", ex.getMessage());
        
        ErrorResponseDTO errorResponse = new ErrorResponseDTO(
                HttpStatus.BAD_REQUEST.value(),
                ex.getMessage(),
                request.getRequestURI()
        );
        
        return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(errorResponse);
    }
    
    
    
    /**
     * Executes handleDuplicateIssueException.
     * @param ex parameter
     * @param request parameter
     * @return result
     */
 // ✅ NEW: Custom Exception: Duplicate Issue (409)
    @ExceptionHandler(DuplicateIssueException.class)
    public ResponseEntity<ErrorResponseDTO> handleDuplicateIssueException(
            DuplicateIssueException ex, 
            HttpServletRequest request) {
        logger.error("Duplicate issue error: {}", ex.getMessage());
        
        ErrorResponseDTO errorResponse = new ErrorResponseDTO(
                HttpStatus.CONFLICT.value(),
                ex.getMessage(),
                request.getRequestURI()
        );
        
        return ResponseEntity.status(HttpStatus.CONFLICT).body(errorResponse);
    }
    
    
    
    /**
     * Executes handleValidationException.
     * @param ex parameter
     * @param request parameter
     * @return result
     */
 // Validation Exception (400)
    @ExceptionHandler(MethodArgumentNotValidException.class)
    public ResponseEntity<ErrorResponseDTO> handleValidationException(
            MethodArgumentNotValidException ex, 
            HttpServletRequest request) {
        logger.error("Validation error: {}", ex.getMessage());
        
        String errorMessage = ex.getBindingResult()
                .getFieldErrors()
                .stream()
                .map(error -> error.getField() + ": " + error.getDefaultMessage())
                .collect(Collectors.joining(", "));
        
        ErrorResponseDTO errorResponse = new ErrorResponseDTO(
                HttpStatus.BAD_REQUEST.value(),
                "Validation failed: " + errorMessage,
                request.getRequestURI()
        );
        
        return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(errorResponse);
    }
    
   
    
    /**
     * Executes handleHttpMessageNotReadableException.
     * @param ex parameter
     * @param request parameter
     * @return result
     */
    // Malformed JSON (400)
    @ExceptionHandler(HttpMessageNotReadableException.class)
    public ResponseEntity<ErrorResponseDTO> handleHttpMessageNotReadableException(
            HttpMessageNotReadableException ex, 
            HttpServletRequest request) {
        logger.error("Malformed JSON request: {}", ex.getMessage());
        
        String message = "Invalid request format";
        if (ex.getMessage().contains("Enum")) {
            message = "Invalid value for status, priority, or type";
        }
        
        ErrorResponseDTO errorResponse = new ErrorResponseDTO(
                HttpStatus.BAD_REQUEST.value(),
                message,
                request.getRequestURI()
        );
        
        return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(errorResponse);
    }
    
    
    
    /**
     * Executes handleMethodArgumentTypeMismatchException.
     * @param ex parameter
     * @param request parameter
     * @return result
     */
 // Invalid Path Variable Type (400)
    @ExceptionHandler(MethodArgumentTypeMismatchException.class)
    public ResponseEntity<ErrorResponseDTO> handleMethodArgumentTypeMismatchException(
            MethodArgumentTypeMismatchException ex, 
            HttpServletRequest request) {
        logger.error("Type mismatch: {}", ex.getMessage());
        
        String message = String.format(
                "Invalid value '%s' for parameter '%s'",
                ex.getValue(),
                ex.getName()
        );
        
        ErrorResponseDTO errorResponse = new ErrorResponseDTO(
                HttpStatus.BAD_REQUEST.value(),
                message,
                request.getRequestURI()
        );
        
        return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(errorResponse);
    }
    
  
    /**
     * Executes handleGenericException.
     * @param ex parameter
     * @param request parameter
     * @return result
     */
    // Generic Exception (500)
    @ExceptionHandler(Exception.class)
    public ResponseEntity<ErrorResponseDTO> handleGenericException(
            Exception ex, 
            HttpServletRequest request) {
        logger.error("Unexpected error occurred: {}", ex.getMessage(), ex);
        
        ErrorResponseDTO errorResponse = new ErrorResponseDTO(
                HttpStatus.INTERNAL_SERVER_ERROR.value(),
                "An unexpected error occurred",
                request.getRequestURI()
        );
        
        return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body(errorResponse);
    }
}
