package com.example.HospitalManagementSystem.service;

import com.example.HospitalManagementSystem.entity.Appointment;
import com.example.HospitalManagementSystem.entity.Doctor;
import com.example.HospitalManagementSystem.entity.Patient;
import com.example.HospitalManagementSystem.entity.User;
import com.example.HospitalManagementSystem.repo.AppointmentRepository;
import com.example.HospitalManagementSystem.repo.DoctorRepository;
import com.example.HospitalManagementSystem.repo.PatientRepository;
import com.example.HospitalManagementSystem.repo.UserRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.List;

@Service
public class AppointmentService {

    @Autowired
    private AppointmentRepository appointmentRepository;

    @Autowired
    private PatientRepository patientRepository;

    @Autowired
    private DoctorRepository doctorRepository;

    @Autowired
    private UserRepository userRepository;

    public Appointment bookAppointment(Appointment appointment , Long patientId, Long doctorId, Long userId){
        Patient patient = patientRepository.findById(patientId).orElseThrow(()-> new RuntimeException("Patient Not Found"));
        Doctor doctor = doctorRepository.findById(doctorId).orElseThrow(()->new RuntimeException("Doctor Not Found"));
        User createdBy = userRepository.findById(userId).orElseThrow(()-> new RuntimeException("User Not Found"));
        appointment.setDoctor(doctor);
        appointment.setPatient(patient);
        appointment.setCreatedBy(createdBy);
        appointment.setStatus("SCHEDULED");
        appointment.setCreatedAt(LocalDateTime.now());

        return appointmentRepository.save(appointment);
    }

    public List<Appointment> getAllAppointments(){
        return appointmentRepository.findAll();
    }

    public Appointment searchAppointmentById(Long id){
        return appointmentRepository.findById(id).orElseThrow(()-> new RuntimeException("No Appointment with this Id : " + id ));
    }

    public Appointment updateAppointment(Appointment updatedAppointment , Long id){
        Appointment existingAppointment = appointmentRepository.findById(id)
                .orElseThrow(()->new RuntimeException("Appointment with this ID not Found"));
        existingAppointment.setAppointmentDate(updatedAppointment.getAppointmentDate());
        existingAppointment.setReason(updatedAppointment.getReason());
        existingAppointment.setNotes(updatedAppointment.getNotes());
        existingAppointment.setStatus(updatedAppointment.getStatus());
        return  appointmentRepository.save(existingAppointment);
    }

    public void deleteAppointment(Long id){
         appointmentRepository.deleteById(id);
    }

}
