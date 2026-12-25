package com.oauth2.api.resource.exception;

import java.util.HashMap;
import java.util.Map;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.AccessDeniedException;
import org.springframework.validation.FieldError;
import org.springframework.web.bind.MethodArgumentNotValidException;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;

import jakarta.servlet.http.HttpServletRequest;

@RestControllerAdvice("resourceExceptionHandler")
public class GlobalExceptionHandler {

    /*---------------------------------------------------
     Duplicate Email
    ---------------------------------------------------*/

    @ExceptionHandler(DuplicateEmailException.class)
    public ResponseEntity<ApiError> duplicateEmail(
            DuplicateEmailException ex,
            HttpServletRequest request) {

        return build(HttpStatus.CONFLICT,
                "Duplicate Email",
                ex.getMessage(),
                request.getRequestURI());
    }

    /*---------------------------------------------------
     Duplicate Department
    ---------------------------------------------------*/

    @ExceptionHandler(DuplicateDepartmentException.class)
    public ResponseEntity<ApiError> duplicateDepartment(
            DuplicateDepartmentException ex,
            HttpServletRequest request) {

        return build(HttpStatus.CONFLICT,
                "Duplicate Department",
                ex.getMessage(),
                request.getRequestURI());
    }

    /*---------------------------------------------------
     Employee Not Found
    ---------------------------------------------------*/

    @ExceptionHandler(EmployeeNotFoundException.class)
    public ResponseEntity<ApiError> employeeNotFound(
            EmployeeNotFoundException ex,
            HttpServletRequest request) {

        return build(HttpStatus.NOT_FOUND,
                "Employee Not Found",
                ex.getMessage(),
                request.getRequestURI());
    }

    /*---------------------------------------------------
     Validation
    ---------------------------------------------------*/

    @ExceptionHandler(MethodArgumentNotValidException.class)
    public ResponseEntity<Map<String, String>> validation(
            MethodArgumentNotValidException ex) {

        Map<String, String> errors = new HashMap<>();

        ex.getBindingResult()
                .getAllErrors()
                .forEach(error -> {

                    String field =
                            ((FieldError) error).getField();

                    errors.put(field,
                            error.getDefaultMessage());

                });

        return ResponseEntity.badRequest()
                .body(errors);
    }

    /*---------------------------------------------------
     Invalid JWT
    ---------------------------------------------------*/

    @ExceptionHandler(InvalidJwtException.class)
    public ResponseEntity<ApiError> invalidJwt(
            InvalidJwtException ex,
            HttpServletRequest request) {

        return build(HttpStatus.UNAUTHORIZED,
                "Invalid JWT",
                ex.getMessage(),
                request.getRequestURI());
    }

    /*---------------------------------------------------
     Access Denied
    ---------------------------------------------------*/

    @ExceptionHandler(AccessDeniedException.class)
    public ResponseEntity<ApiError> accessDenied(
            AccessDeniedException ex,
            HttpServletRequest request) {

        return build(HttpStatus.FORBIDDEN,
                "Access Denied",
                ex.getMessage(),
                request.getRequestURI());
    }

    /*---------------------------------------------------
     Invalid Client
    ---------------------------------------------------*/

    @ExceptionHandler(InvalidClientException.class)
    public ResponseEntity<ApiError> invalidClient(
            InvalidClientException ex,
            HttpServletRequest request) {

        return build(HttpStatus.UNAUTHORIZED,
                "Invalid Client",
                ex.getMessage(),
                request.getRequestURI());
    }

    /*---------------------------------------------------
     Invalid Grant
    ---------------------------------------------------*/

    @ExceptionHandler(InvalidGrantException.class)
    public ResponseEntity<ApiError> invalidGrant(
            InvalidGrantException ex,
            HttpServletRequest request) {

        return build(HttpStatus.UNAUTHORIZED,
                "Invalid Grant",
                ex.getMessage(),
                request.getRequestURI());
    }

    /*---------------------------------------------------
     Invalid Refresh Token
    ---------------------------------------------------*/

    @ExceptionHandler(InvalidRefreshTokenException.class)
    public ResponseEntity<ApiError> invalidRefreshToken(
            InvalidRefreshTokenException ex,
            HttpServletRequest request) {

        return build(HttpStatus.UNAUTHORIZED,
                "Invalid Refresh Token",
                ex.getMessage(),
                request.getRequestURI());
    }

    /*---------------------------------------------------
     Generic Exception
    ---------------------------------------------------*/

    @ExceptionHandler(Exception.class)
    public ResponseEntity<ApiError> exception(
            Exception ex,
            HttpServletRequest request) {

        ex.printStackTrace();

        return build(HttpStatus.INTERNAL_SERVER_ERROR,
                "Internal Server Error",
                ex.getMessage(),
                request.getRequestURI());
    }

    /*---------------------------------------------------
     Common Builder
    ---------------------------------------------------*/

    private ResponseEntity<ApiError> build(
            HttpStatus status,
            String error,
            String message,
            String path) {

        ApiError apiError =

                new ApiError(
                        status.value(),
                        error,
                        message,
                        path);

        return new ResponseEntity<>(apiError, status);
    }
}