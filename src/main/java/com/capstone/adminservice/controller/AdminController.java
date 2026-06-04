package com.capstone.adminservice.controller;

import com.capstone.adminservice.entity.Admin;
import com.capstone.adminservice.repository.AdminRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/admin")
public class AdminController {

    @Autowired
    private AdminRepository adminRepository;

    @GetMapping("/all")
    public List<Admin> getAll() {
        return adminRepository.findAll();
    }
}