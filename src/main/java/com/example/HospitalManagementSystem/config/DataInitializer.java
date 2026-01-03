package com.example.HospitalManagementSystem.config;

import com.example.HospitalManagementSystem.entity.Role;
import com.example.HospitalManagementSystem.entity.User;
import com.example.HospitalManagementSystem.UserStatus;
import com.example.HospitalManagementSystem.repo.RoleRepository;
import com.example.HospitalManagementSystem.repo.UserRepository;
import org.springframework.boot.CommandLineRunner;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.crypto.password.PasswordEncoder;

@Configuration
public class DataInitializer {

    @Bean
    CommandLineRunner initAdmin(UserRepository userRepository,
                                RoleRepository roleRepository,
                                PasswordEncoder passwordEncoder) {

        return args -> {

            // 1️⃣ Check if ADMIN already exists
            if (userRepository.findByUsername("admin").isPresent()) {
                return;
            }

            // 2️⃣ Fetch ADMIN role
            Role adminRole = roleRepository.findByRoleName("ADMIN")
                    .orElseThrow(() -> new RuntimeException("ADMIN role not found"));

            // 3️⃣ Create ADMIN user
            User admin = new User();
            admin.setUsername("admin");
            admin.setPassword(passwordEncoder.encode("admin123"));
            admin.setEmail("admin@hospital.com");
            admin.setPhone("9999999999");
            admin.setRole(adminRole);
            admin.setStatus(UserStatus.ACTIVE);

            // 4️⃣ Save ADMIN
            userRepository.save(admin);

            System.out.println("✅ Default ADMIN user created");
        };
    }
}