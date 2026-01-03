package com.example.HospitalManagementSystem.controller;

import com.example.HospitalManagementSystem.entity.Patient;
import com.example.HospitalManagementSystem.service.PatientService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

import java.security.PublicKey;
import java.util.List;

@RestController
@RequestMapping("/patients") //Always use this at class level
public class PatientController {

    @Autowired
    private PatientService patientService;

    @PreAuthorize("hasRole('RECEPTIONIST')")
    @PostMapping
    public Patient addPatient(@RequestBody Patient patient){
        return patientService.addPatient(patient);
    }

    @PreAuthorize("hasRole('RECEPTIONIST')")
    @GetMapping
    public List<Patient> getAllPatients(){
        return patientService.getAllPatients();
    }

    @PreAuthorize("hasAnyRole('DOCTOR','RECEPTIONIST')")
    @GetMapping("/{id}")
    public Patient getPatientById(@PathVariable Long id){
        return patientService.getPatientById(id);
    }

    @PreAuthorize("hasAnyRole('ADMIN','RECEPTIONIST')")
    @PutMapping("/{id}")
    public Patient updatePatient(@RequestBody Patient updatedPatient ,@PathVariable Long id){
        return patientService.updatePatient(updatedPatient, id);
    }

    @PreAuthorize("hasRole('RECEPTIONIST')")
    @DeleteMapping("/{id}")
    public  void deletePatient(@PathVariable Long id){
        patientService.deletePatient(id);
    }
}
