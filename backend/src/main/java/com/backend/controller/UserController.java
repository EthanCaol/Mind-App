package com.backend.controller;

import com.backend.dto.TokenDTO;
import com.backend.dto.UserDTO;
import com.backend.entity.User;
import com.backend.repository.UserRepository;
import com.backend.response.ApiResponse;
import com.backend.security.SecurityUtil;
import com.backend.service.UserService;

import jakarta.annotation.security.RolesAllowed;
import jakarta.validation.Valid;
import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Pattern;
import jakarta.validation.constraints.Size;
import lombok.Data;
import lombok.RequiredArgsConstructor;

import org.springframework.http.ResponseEntity;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;
import java.util.stream.Collectors;

@RestController
@RequestMapping("/api/user")
@RequiredArgsConstructor
public class UserController {
    private final UserService userService;
    private final UserRepository userRepository;

    // 获取单个用户信息
    @GetMapping("id/{userId}")
    public ResponseEntity<ApiResponse> getUserInfo(
            @PathVariable Long userId) {
        UserDTO user = new UserDTO(userRepository.findByIdOrThrow(userId));
        ApiResponse res = new ApiResponse("获取用户信息成功", user);
        return ResponseEntity.ok(res);
    }

    // (通过用户名) 获取用户信息
    @GetMapping("/name/{username}")
    public ResponseEntity<ApiResponse> getUserInfoByUsername(
            @PathVariable String username) {
        UserDTO user = new UserDTO(userRepository.findByUsernameOrThrow(username));
        ApiResponse res = new ApiResponse("获取用户信息成功", user);
        return ResponseEntity.ok(res);
    }

    @Data // 用户注册接口
    private static class RegisterRequest {
        @Size(min = 2, max = 24, message = "用户名长度必须在2到24个字符之间")
        @Pattern(regexp = "^[\\u4e00-\\u9fa5a-zA-Z0-9_]+$", message = "用户名仅能包含中英文, 数字和下划线")
        private String username;

        @Size(min = 6, message = "密码长度至少6个字符")
        @Pattern(regexp = "^[a-zA-Z0-9]+$", message = "密码仅能包含字母和数字")
        private String password;

        @NotBlank(message = "邮箱不能为空")
        @Email(message = "邮箱格式不正确")
        private String email;
    }

    // 用户注册
    @PostMapping("/register")
    public ResponseEntity<ApiResponse> register(
            @Valid @RequestBody RegisterRequest request,
            BindingResult bindingResult) {

        // 处理注册信息的校验错误
        if (bindingResult.hasErrors()) {
            List<String> details = bindingResult
                    .getFieldErrors().stream()
                    .map(error -> error.getDefaultMessage())
                    .collect(Collectors.toList());

            ApiResponse res = new ApiResponse("用户注册格式有误", details);
            return ResponseEntity.badRequest().body(res);
        }

        try {
            userService.register(
                    request.getUsername(),
                    request.getPassword(),
                    request.getEmail());
            ApiResponse res = new ApiResponse("注册成功");
            return ResponseEntity.ok(res);
        }

        catch (RuntimeException e) {
            ApiResponse res = new ApiResponse("注册失败", e.getMessage());
            return ResponseEntity.badRequest().body(res);
        }
    }

    @Data // 用户登录接口
    private static class LoginRequest {
        private String username;
        private String password;
    }

    // 用户登录
    @PostMapping("/login")
    public ResponseEntity<ApiResponse> login(@RequestBody LoginRequest loginRequest) {
        try {
            TokenDTO data = userService.login(
                    loginRequest.getUsername(),
                    loginRequest.getPassword());
            ApiResponse res = new ApiResponse("登录成功", data);
            return ResponseEntity.ok(res);
        } catch (RuntimeException e) {
            ApiResponse res = new ApiResponse("登录失败", e.getMessage());
            return ResponseEntity.badRequest().body(res);
        }
    }

    @Data // 问题创建与修改接口
    private static class AvatarRequest {
        private String avatarUrl;
    }

    // 设置用户头像
    @PostMapping("/avatar")
    @RolesAllowed("USER")
    public ResponseEntity<ApiResponse> setAvatar(
            @RequestBody AvatarRequest avatar) {
        User user = SecurityUtil.getCurrentUser();

        try {
            System.err.println("头像: " + avatar.getAvatarUrl());
            userService.setAvatar(user, avatar.getAvatarUrl());
            ApiResponse res = new ApiResponse("设置头像成功");
            return ResponseEntity.ok(res);
        } catch (RuntimeException e) {
            ApiResponse res = new ApiResponse("设置头像失败", e.getMessage());
            return ResponseEntity.badRequest().body(res);
        }
    }

    // 设置用户签名
    @PostMapping("/description")
    @RolesAllowed("USER")
    public ResponseEntity<ApiResponse> setDescription(
            @RequestBody String description) {
        User user = SecurityUtil.getCurrentUser();

        try {
            userService.setDescription(user, description);
            ApiResponse res = new ApiResponse("设置签名成功");
            return ResponseEntity.ok(res);
        } catch (RuntimeException e) {
            ApiResponse res = new ApiResponse("设置签名失败", e.getMessage());
            return ResponseEntity.badRequest().body(res);
        }
    }

}
