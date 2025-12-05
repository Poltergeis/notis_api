package com.example.application;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import com.example.domain.EmailNotification;
import com.example.domain.EmailSenderPort;
import com.example.domain.NotificationResult;

@Service
@RequiredArgsConstructor
public class SendNotificationUseCase {
    
    private final EmailSenderPort emailSenderPort;
    
    public NotificationResult execute(EmailNotification notification) {
        notification.validate();
        return emailSenderPort.sendEmail(notification);
    }
}