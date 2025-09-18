package com.backend.service;

import com.backend.repository.UserRepository;
import com.backend.security.JwtUtil;

import lombok.RequiredArgsConstructor;

import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.backend.dto.TokenDTO;
import com.backend.entity.User;

@Service
@RequiredArgsConstructor
public class UserService {
    private final UserRepository userRepository;
    private final BCryptPasswordEncoder bCryptPasswordEncoder;
    private final JwtUtil jwtUtil;

    // 用户注册
    @Transactional
    public void register(String username, String password, String email) {
        if (userRepository.existsByUsername(username))
            throw new RuntimeException("用户名已存在");
        if (userRepository.existsByEmail(email))
            throw new RuntimeException("邮箱已存在");

        password = bCryptPasswordEncoder.encode(password);
        User user = new User(username, password, email);
        userRepository.save(user);
    }

    // 用户登录
    @Transactional(readOnly = true)
    public TokenDTO login(String username, String password) {
        User user = userRepository.findByUsernameOrThrow(username);
        if (!bCryptPasswordEncoder.matches(password, user.getPassword()))
            throw new RuntimeException("密码错误");
        return new TokenDTO(user.getId(), user.getAvatar(), jwtUtil.generateToken(username));
    }

    // 设置用户头像
    @Transactional
    public void setAvatar(User user, String avatar) {
        user.setAvatar(avatar);
        userRepository.save(user);
    }

    // 设置用户签名
    @Transactional
    public void setDescription(User user, String description) {
        user.setDescription(description);
        userRepository.save(user);
    }
}