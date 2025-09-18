package com.backend.security;

import org.springframework.security.core.context.SecurityContextHolder;

import com.backend.entity.User;

public class SecurityUtil {
    public static User getCurrentUser() {
        Object principal = SecurityContextHolder.getContext().getAuthentication().getPrincipal();
        if (principal instanceof User)
            return (User) principal;
        else
            throw new RuntimeException("当前用户信息类型错误");
    }
}
