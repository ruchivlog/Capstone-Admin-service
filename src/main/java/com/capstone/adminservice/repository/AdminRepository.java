package com.capstone.adminservice.repository;

import com.capstone.adminservice.entity.Admin;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;

public interface AdminRepository extends JpaRepository<Admin, Long> {

    // used for login
    Optional<Admin> findByEmail(String email);
}