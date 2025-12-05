package com.example.infrastructure.controllers;

import com.example.application.SendNotificationUseCase;
import com.example.domain.EmailNotification;
import com.example.domain.NotificationResult;
import com.example.infrastructure.dto.EmailNotificationRequest;
import com.example.infrastructure.dto.NotificationResponse;
import com.example.infrastructure.mapper.NotificationMapper;

import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/v1/notifications")
@RequiredArgsConstructor
public class NotificationController {
    
    private final SendNotificationUseCase sendNotificationUseCase;
    private final NotificationMapper mapper;
    
    @PostMapping("/email")
    public ResponseEntity<NotificationResponse> sendEmail(
            @Valid @RequestBody EmailNotificationRequest request) {
        
        EmailNotification notification = mapper.toDomain(request);
        NotificationResult result = sendNotificationUseCase.execute(notification);
        NotificationResponse response = mapper.toResponse(result);
        
        return result.isSuccess() 
                ? ResponseEntity.ok(response)
                : ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body(response);
    }
}