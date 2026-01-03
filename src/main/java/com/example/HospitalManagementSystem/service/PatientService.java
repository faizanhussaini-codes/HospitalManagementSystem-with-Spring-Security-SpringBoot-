package com.example.HospitalManagementSystem.service;

import com.example.HospitalManagementSystem.entity.Patient;
import com.example.HospitalManagementSystem.repo.PatientRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class PatientService {

    @Autowired
    private PatientRepository patientRepo;

    public Patient addPatient(Patient patient){
            return patientRepo.save(patient);

    }

    public List<Patient> getAllPatients(){
        return patientRepo.findAll();
    }

    public Patient getPatientById(Long id){
        return patientRepo.findById(id)
                .orElseThrow(()-> new RuntimeException("Patient Not Found with ID : " + id));
    }

    public Patient updatePatient(Patient updatedPatient , Long id){
       Patient existingPatient = patientRepo.findById(id).orElseThrow(()->new RuntimeException("Patient Not Found")); // Using to avoid optional
        existingPatient.setName(updatedPatient.getName());
        existingPatient.setAge(updatedPatient.getAge());
        existingPatient.setGender(updatedPatient.getGender());
        existingPatient.setContactNumber(updatedPatient.getContactNumber());
        existingPatient.setAddress(updatedPatient.getAddress());
        existingPatient.setEmail(updatedPatient.getEmail());
        existingPatient.setDiseaseDescription(updatedPatient.getDiseaseDescription());
        existingPatient.setAdmitStatus(updatedPatient.getAdmitStatus());
        return patientRepo.save(existingPatient);
    }

    public void deletePatient(Long id){
            patientRepo.deleteById(id);
    }

}
