package com.example.cicddemo.service;

import com.example.cicddemo.dto.LoginResponse;
import org.springframework.stereotype.Service;

@Service
public class LoginService {

    public LoginResponse login() {
        return new LoginResponse("login service", "/login", 200, "hello user, this is a login endpoint");
    }
}
