package com.dtu.blog.dto;

import com.dtu.blog.model.User;
import lombok.Data;

@Data
public class UserResponse {
    private Long id;
    private String username;
    private String email;
    private String name;
    private String role;
    private String department;
    private String bio;
    private String avatar;
    private String status;
    
    public static UserResponse fromUser(User user) {
        UserResponse response = new UserResponse();
        response.setId(user.getId());
        response.setUsername(user.getUsername());
        response.setEmail(user.getEmail());
        response.setName(user.getName());
        response.setRole(user.getRole().name());
        response.setDepartment(user.getDepartment());
        response.setBio(user.getBio());
        response.setAvatar(user.getAvatar());
        response.setStatus(user.getStatus().name());
        return response;
    }
}
