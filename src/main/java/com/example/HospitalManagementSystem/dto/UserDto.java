package com.example.HospitalManagementSystem.dto;

import com.example.HospitalManagementSystem.UserStatus;
import lombok.AllArgsConstructor;
import lombok.Data;

@Data
@AllArgsConstructor
public class UserDto {
    private long id;
    private String username;
    private String email;
    private String phone;
    private String role;
    private UserStatus status;
}
