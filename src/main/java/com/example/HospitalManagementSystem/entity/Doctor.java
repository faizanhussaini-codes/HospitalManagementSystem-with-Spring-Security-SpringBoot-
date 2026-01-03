package com.example.HospitalManagementSystem.entity;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import org.springframework.stereotype.Component;

@Component
@Entity
@Table(name = "doctors")
@Data
@NoArgsConstructor
@AllArgsConstructor

public class Doctor {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false, length = 50)
    private  String name;

    @Column(nullable = false, unique = true, length = 50)
    private String email;

    @Column(nullable = false, unique = true, length = 15)
    private String phone;

    @Column(nullable = false, length = 100)
    private String Specialist;

    @Column(length = 100)
    private String department;

    @Column(name = "experience_years")
    private Integer experienceYears;

    @Column(length = 50)
    private String availableDays; // e.g. "Mon-Fri"

    @Column(length = 20)
    private String availabilityStatus; // AVAILABLE / NOT_AVAILABLE

    @OneToOne
    @JoinColumn(name = "user_id" ,nullable = false)
    private User user;



}
