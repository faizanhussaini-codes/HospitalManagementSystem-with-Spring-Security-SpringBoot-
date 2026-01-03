package com.example.HospitalManagementSystem.entity;

import jakarta.persistence.*;
import lombok.*;
import org.springframework.stereotype.Component;

import java.time.LocalDate;

@Component
@Entity
@Table(name = "patients")
@Data
@NoArgsConstructor
@AllArgsConstructor
@Getter
@Setter
public class Patient {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false, length = 100)
    private String name;

    @Column(nullable = false)
    private Integer age;

    @Column(nullable = false, length = 10)
    private String gender;

    @Column(length = 15)
    private String contactNumber;

    @Column(length = 150)
    private String address;

    @Column(length = 100)
    private String email;

    @Column(length = 200)
    private String diseaseDescription;

    @Column(length = 20)
    private String admitStatus; // ADMITTED / DISCHARGED / OUTPATIENT

    @Column(nullable = false)
    private LocalDate createdDate = LocalDate.now();

}
