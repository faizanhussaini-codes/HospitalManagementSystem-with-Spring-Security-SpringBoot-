package com.example.HospitalManagementSystem.controller;

import com.example.HospitalManagementSystem.entity.Appointment;
import com.example.HospitalManagementSystem.service.AppointmentService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/appointments")
public class AppointmentController {

    @Autowired
    private AppointmentService appointmentService;

    @PreAuthorize("hasRole('RECEPTIONIST')")
    @PostMapping("/{patientId}/{doctorId}/{userId}")
    public Appointment bookAppointment(@RequestBody Appointment appointment, @PathVariable Long patientId, @PathVariable Long doctorId, @PathVariable Long userId){
        return appointmentService.bookAppointment(appointment,patientId,doctorId,userId);
    }

    @PreAuthorize("hasAnyRole('ADMIN','RECEPTIONIST','DOCTOR')")
    @GetMapping
    public List<Appointment> getAllAppointments(){
        return appointmentService.getAllAppointments();
    }

    @PreAuthorize("hasAnyRole('RECEPTIONIST','DOCTOR')")
    @GetMapping("/{id}")
    public Appointment getAppointmentById(@PathVariable Long id){
        return appointmentService.searchAppointmentById(id);
    }

    @PreAuthorize("hasRole('RECEPTIONIST')")
    @PutMapping("/{id}")
    public Appointment updateAppointment(@RequestBody Appointment updatedAppointment , @PathVariable Long id){
        return appointmentService.updateAppointment(updatedAppointment,id);
    }

    @PreAuthorize("hasRole('RECEPTIONIST')")
    @DeleteMapping("/{id}")
    public void deleteAppointment(@PathVariable Long id){
         appointmentService.deleteAppointment(id);
    }




}
