package com.backend.repository;

import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;

import com.backend.entity.User;

public interface UserRepository extends JpaRepository<User, Long> {
    Optional<User> findByUsername(String username);

    Optional<User> findByEmail(String email);

    boolean existsByUsername(String username);

    boolean existsByEmail(String email);

    default User findByIdOrThrow(Long id) {
        return findById(id)
                .orElseThrow(() -> new RuntimeException("用户id不存在"));
    }

    default User findByUsernameOrThrow(String username) {
        return findByUsername(username)
                .orElseThrow(() -> new RuntimeException("用户名不存在"));
    }

    default User findByEmailOrThrow(String email) {
        return findByEmail(email)
                .orElseThrow(() -> new RuntimeException("用户邮箱不存在"));
    }

    default String findUsernameById(Long userId) {
        return findById(userId).map(User::getUsername)
                   .orElseThrow(() -> new RuntimeException("用户id不存在"));
    }
}