package com.example.cicddemo.dto;

public record LoginResponse(String service, String endpoint, int status_code, String desc) {}
