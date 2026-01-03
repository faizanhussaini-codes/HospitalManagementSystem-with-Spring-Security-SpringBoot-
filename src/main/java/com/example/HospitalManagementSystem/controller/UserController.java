package com.example.HospitalManagementSystem.controller;

import com.example.HospitalManagementSystem.entity.User;
import com.example.HospitalManagementSystem.service.UserService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

import java.util.List;


@RestController
@RequestMapping("/users")
public class UserController {

    @Autowired
    private UserService userService;

    @PreAuthorize("hasRole('ADMIN')")
    @PostMapping("/{roleId}")
    public User addUser(@RequestBody User user, @PathVariable Long roleId) {
        return userService.addUser(user, roleId);
    }

    @PreAuthorize("hasRole('ADMIN')")
    @GetMapping
    public List<User> getAllUsers() {
        return userService.getAllUsers();
    }

    @PreAuthorize("hasRole('ADMIN')")
    @GetMapping("/{id}")
    public User getUserById(@PathVariable Long id) {
        return userService.searchById(id);
    }

    @PreAuthorize("hasRole('ADMIN')")
    @PutMapping("/{id}")
    public User updateUser(@PathVariable Long id, @RequestBody User updatedUser) {
        return userService.updateUser(id, updatedUser);
    }

    @PreAuthorize("hasRole('ADMIN')")
    @DeleteMapping("/{id}")
    public void deleteUser(@PathVariable Long id) {
        userService.deleteUser(id);
    }
}
//
//@Component
//public class RoleDataInitializer implements CommandLineRunner {
//
//    @Autowired
//    private RoleRepository roleRepository;
//
//    @Override
//    public void run(String... args) throws Exception {
//        if (roleRepository.count() == 0) {
//            Role adminRole = new Role();
//            adminRole.setRoleName("ADMIN");
//            adminRole.setDescription("System administrator with full access");
//
//            Role doctorRole = new Role();
//            doctorRole.setRoleName("DOCTOR");
//            doctorRole.setDescription("Doctor with access to patient records");
//
//            Role receptionistRole = new Role();
//            receptionistRole.setRoleName("RECEPTIONIST");
//            receptionistRole.setDescription("Receptionist with access to scheduling");
//
//            Role patientRole = new Role();
//            patientRole.setRoleName("PATIENT");
//            patientRole.setDescription("Patient with limited access");
//
//            roleRepository.save(adminRole);
//            roleRepository.save(doctorRole);
//            roleRepository.save(receptionistRole);
//            roleRepository.save(patientRole);
//
//            System.out.println("✅ Default roles seeded successfully!");
//        } else {
//            System.out.println("ℹ️ Roles already exist, skipping seeding...");
//        }
//    }
//}