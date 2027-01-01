package com.example.cicddemo;

import org.springframework.stereotype.Service;

@Service
public class LoginService {

    public LoginResponse login() {
        return new LoginResponse("login service", "/login", 200);
    }

    public record LoginResponse(String service, String endpoint, int status_code) {}
}
