package com.example.HospitalManagementSystem.dto;

import com.example.HospitalManagementSystem.UserStatus;
import lombok.AllArgsConstructor;
import lombok.Data;

@Data
@AllArgsConstructor
public class LoginResponse {
    private String token;
    private String username;
    private String role;

}
