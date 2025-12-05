package com.example.infrastructure.dto;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;

@Data
@Builder
@AllArgsConstructor
public class HealthResponse {
    private String status;
    private String service;
    private String version;
}