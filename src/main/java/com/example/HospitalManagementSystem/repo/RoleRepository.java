package com.example.HospitalManagementSystem.repo;

import com.example.HospitalManagementSystem.entity.Role;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;


import java.util.Optional;

@Repository
public interface RoleRepository extends JpaRepository<Role, Long> {


    Optional <Role>findByRoleName(String admin);
}
