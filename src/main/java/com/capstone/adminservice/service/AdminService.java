package com.capstone.adminservice.service;

import com.capstone.adminservice.entity.Admin;

public interface AdminService {

    Admin register(Admin admin);

    String login(String email, String password);
}