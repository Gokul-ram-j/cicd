package com.example.cicddemo.controller;

import com.example.cicddemo.dto.LogoutResponse;
import com.example.cicddemo.service.LogoutService;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class LogoutController {

    private final LogoutService logoutService;

    public LogoutController(LogoutService logoutService) {
        this.logoutService = logoutService;
    }

    @GetMapping("/logout")
    public LogoutResponse logout() {
        return logoutService.logout();
    }
}
