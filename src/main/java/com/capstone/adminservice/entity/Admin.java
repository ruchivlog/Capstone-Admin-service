package com.capstone.adminservice.entity;

import jakarta.persistence.*;
import lombok.Data;

@Entity
@Table(name = "admin")
@Data
public class Admin {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String name;

    @Column(unique = true) // IMPORTANT: email must be unique
    private String email;

    private String password;

    private String role = "ADMIN";
}