package com.example.HospitalManagementSystem.dto;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import javax.management.relation.RelationNotification;

@Data

public class LoginRequest {
    private String username;
    private String password;


}
