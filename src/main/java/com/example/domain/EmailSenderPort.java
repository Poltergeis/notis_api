package com.example.domain;

public interface EmailSenderPort {
    NotificationResult sendEmail(EmailNotification notification);
}