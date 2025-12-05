package com.example.infrastructure.mapper;

import org.springframework.stereotype.Component;

import com.example.domain.EmailNotification;
import com.example.domain.NotificationResult;
import com.example.infrastructure.dto.EmailNotificationRequest;
import com.example.infrastructure.dto.NotificationResponse;

@Component
public class NotificationMapper {
    
    public EmailNotification toDomain(EmailNotificationRequest request) {
        return EmailNotification.builder()
                .to(request.getTo())
                .subject(request.getSubject())
                .body(request.getBody())
                .build();
    }
    
    public NotificationResponse toResponse(NotificationResult result) {
        return NotificationResponse.builder()
                .success(result.isSuccess())
                .message(result.getMessage())
                .timestamp(result.getTimestamp())
                .build();
    }
}