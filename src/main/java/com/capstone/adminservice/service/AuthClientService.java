package com.capstone.adminservice.service;

import com.capstone.adminservice.dto.AuthRequestDTO;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestTemplate;

@Service
public class AuthClientService {

    @Autowired
    private RestTemplate restTemplate;

    private final String AUTH_BASE_URL = "http://localhost:8086/auth";

    // ✅ REGISTER USER IN AUTH SERVICE
    public String registerUserInAuth(AuthRequestDTO request) {

        String url = AUTH_BASE_URL + "/register";

        return restTemplate.postForObject(
                url,
                request,
                String.class
        );
    }

    // ✅ LOGIN USER IN AUTH SERVICE
    public String loginUserInAuth(AuthRequestDTO request) {

        String url = AUTH_BASE_URL + "/login";

        return restTemplate.postForObject(
                url,
                request,
                String.class
        );
    }
}