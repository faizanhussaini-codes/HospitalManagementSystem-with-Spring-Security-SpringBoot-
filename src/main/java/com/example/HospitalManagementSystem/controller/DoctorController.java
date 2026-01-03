package com.example.HospitalManagementSystem.controller;

import com.example.HospitalManagementSystem.entity.Doctor;
import com.example.HospitalManagementSystem.service.DoctorService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/doctors")
public class DoctorController {
    @Autowired
    private DoctorService doctorService;


    @PostMapping
    @PreAuthorize("hasRole('ADMIN')")
    public Doctor addDoctor(@RequestBody Doctor doctor){
        return doctorService.addDoctor(doctor);
    }

    @PreAuthorize("hasAnyRole('ADMIN','RECEPTIONIST')")
    @GetMapping
    public List<Doctor> getAllDoctors(){
        return doctorService.getAllDoctor();
    }

    @PreAuthorize("hasAnyRole('ADMIN','RECEPTIONIST')")
    @GetMapping("/{id}")
    public Doctor findDoctorById(@PathVariable Long id){
        return doctorService.searchById(id);
    }

    @PreAuthorize("hasAnyRole('ADMIN','RECEPTIONIST')")    @PutMapping("/{id}")
    public Doctor updateDoctor(@RequestBody Doctor updatedDoctor, @PathVariable Long id){
        return doctorService.updateDoctor(updatedDoctor,id);
    }

    @PreAuthorize("hasRole('ADMIN')")
    @DeleteMapping("/{id}")
    public void deleteDoctor(@PathVariable Long id){
        doctorService.deleteDoctor(id);
    }
}
