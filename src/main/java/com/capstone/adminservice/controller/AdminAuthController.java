package com.capstone.adminservice.controller;

import com.capstone.adminservice.dto.AuthRequestDTO;
import com.capstone.adminservice.service.AuthClientService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/admin/auth")
public class AdminAuthController {

    @Autowired
    private AuthClientService authClientService;

    // ✅ REGISTER via Admin → Auth
    @PostMapping("/register")
    public String register(@RequestBody AuthRequestDTO request) {
        return authClientService.registerUserInAuth(request);
    }

    // ✅ LOGIN via Admin → Auth
    @PostMapping("/login")
    public String login(@RequestBody AuthRequestDTO request) {
        return authClientService.loginUserInAuth(request);
    }
}