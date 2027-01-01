package com.example.cicddemo.dto;

public record LogoutResponse(String service, String endpoint, int status_code, String desc) {}
