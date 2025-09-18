package com.backend.dto;

import com.backend.entity.User;

import lombok.Data;
import lombok.RequiredArgsConstructor;

@Data
@RequiredArgsConstructor
public class UserDTO {
    private Long id;
    private String avatar;
    private String username;
    private String description;

    public UserDTO(User user) {
        this.id = user.getId();
        this.avatar = user.getAvatar();
        this.username = user.getUsername();
        this.description = user.getDescription();
    }
}