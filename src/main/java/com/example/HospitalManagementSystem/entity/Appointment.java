package com.example.HospitalManagementSystem.entity;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import org.springframework.stereotype.Component;

import java.time.LocalDate;
import java.time.LocalDateTime;

@Component
@Entity
@Data
@NoArgsConstructor
@AllArgsConstructor
@Table(name = "appointments")

public class Appointment {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @ManyToOne
    @JoinColumn(name = "patient_id" , nullable = false)
    private Patient patient;

    @ManyToOne
    @JoinColumn(name = "doctor_id" , nullable = false)
    private  Doctor doctor;

    @Column(name = "appointment_date", nullable = false)
    private LocalDateTime appointmentDate ;

    @Column(nullable = false, length = 200)
    private String reason;

    private String status;

    private String notes;

    @ManyToOne
    @JoinColumn(name = "created_by" , nullable = false)
    private User createdBy;

    @JoinColumn(name = "created_at" , nullable = false)
    private LocalDateTime createdAt = LocalDateTime.now();
}
