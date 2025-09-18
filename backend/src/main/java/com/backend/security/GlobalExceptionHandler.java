package com.backend.security;

import org.springframework.http.HttpStatus;
import org.springframework.security.access.AccessDeniedException;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.ResponseStatus;
import org.springframework.web.bind.annotation.RestControllerAdvice;

import com.backend.response.ApiResponse;

@RestControllerAdvice
public class GlobalExceptionHandler {
    
    // 处理用户权限不足异常 @RolesAllowed
    @ExceptionHandler(AccessDeniedException.class)
    @ResponseStatus(HttpStatus.FORBIDDEN)
    public ApiResponse handleAccessDeniedException(AccessDeniedException e) {
        return new ApiResponse("无权限访问", e.getMessage());
    }
}
