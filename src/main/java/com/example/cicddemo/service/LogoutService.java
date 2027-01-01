package com.example.cicddemo.service;

import com.example.cicddemo.dto.LogoutResponse;
import org.springframework.stereotype.Service;

@Service
public class LogoutService {

    public LogoutResponse logout() {
        return new LogoutResponse("logout service", "/logout", 200, "user logged out successfully");
    }
}
