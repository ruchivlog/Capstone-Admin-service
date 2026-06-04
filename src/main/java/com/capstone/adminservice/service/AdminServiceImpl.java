package com.capstone.adminservice.service;

import com.capstone.adminservice.entity.Admin;
import com.capstone.adminservice.repository.AdminRepository;
import com.capstone.adminservice.security.JwtUtil;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;
import com.capstone.adminservice.exception.AdminAlreadyExistsException;
import com.capstone.adminservice.exception.AdminNotFoundException;
import com.capstone.adminservice.exception.InvalidCredentialsException;
@Service
public class AdminServiceImpl implements AdminService {

    @Autowired
    private AdminRepository repo;

    @Autowired
    private PasswordEncoder passwordEncoder;

    @Autowired
    private JwtUtil jwtUtil;

    @Override
    public Admin register(Admin admin) {

        // check duplicate admin
        if(repo.findByEmail(admin.getEmail()).isPresent()){
           // throw new RuntimeException("Admin already exists");
        	throw new AdminAlreadyExistsException("Admin already exists");
        }

        // encrypt password
        admin.setPassword(passwordEncoder.encode(admin.getPassword()));

        return repo.save(admin);
    }

    @Override
    public String login(String email, String password) {

        Admin admin = repo.findByEmail(email)
               // .orElseThrow(() -> new RuntimeException("Admin not found"));
        		.orElseThrow(() -> new AdminNotFoundException("Admin not found"));

        // verify password
        if(passwordEncoder.matches(password, admin.getPassword())){

            // return JWT token
            return jwtUtil.generateToken(admin.getEmail(), admin.getRole());
        }
        throw new InvalidCredentialsException("Invalid credentials");
        //throw new RuntimeException("Invalid credentials");
    }
}   