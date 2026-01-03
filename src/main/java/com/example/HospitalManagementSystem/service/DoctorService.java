package com.example.HospitalManagementSystem.service;

import com.example.HospitalManagementSystem.entity.Doctor;
import com.example.HospitalManagementSystem.repo.DoctorRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import javax.print.Doc;
import java.util.List;

@Service
public class DoctorService {

    @Autowired
    private DoctorRepository doctorRepository;

    public Doctor addDoctor(Doctor doctor){
        return doctorRepository.save(doctor);
    }

    public List<Doctor> getAllDoctor(){
        return doctorRepository.findAll();
    }

    public Doctor searchById(Long id){
        return doctorRepository.findById(id).orElseThrow(()-> new RuntimeException("Doctor with ID : " + id + " Not Found"));
    }

    public Doctor updateDoctor(Doctor updatedDoctor, Long id){
        Doctor existingDoctor = doctorRepository.findById(id).orElseThrow(()-> new RuntimeException("Doctor with ID : " + id + " Not Found"));
        existingDoctor.setName(updatedDoctor.getName());
        existingDoctor.setEmail(updatedDoctor.getEmail());
        existingDoctor.setDepartment(updatedDoctor.getDepartment());
        existingDoctor.setPhone(updatedDoctor.getPhone());
        existingDoctor.setAvailabilityStatus(updatedDoctor.getAvailabilityStatus());
        existingDoctor.setAvailableDays(updatedDoctor.getAvailableDays());
        existingDoctor.setSpecialist(updatedDoctor.getSpecialist());
        existingDoctor.setExperienceYears(updatedDoctor.getExperienceYears());
        return doctorRepository.save(existingDoctor);
    }

    public void deleteDoctor(Long id){
        doctorRepository.deleteById(id);
    }
}
