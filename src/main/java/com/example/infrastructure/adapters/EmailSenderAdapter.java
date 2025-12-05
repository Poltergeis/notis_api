package com.example.infrastructure.adapters;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.mail.SimpleMailMessage;
import org.springframework.mail.javamail.JavaMailSender;
import org.springframework.stereotype.Component;

import com.example.domain.EmailNotification;
import com.example.domain.EmailSenderPort;
import com.example.domain.NotificationResult;

import java.time.LocalDateTime;

@Slf4j
@Component
@RequiredArgsConstructor
public class EmailSenderAdapter implements EmailSenderPort {
    
    private final JavaMailSender mailSender;
    
    @Override
    public NotificationResult sendEmail(EmailNotification notification) {
        try {
            SimpleMailMessage message = new SimpleMailMessage();
            message.setTo(notification.getTo());
            message.setSubject(notification.getSubject());
            message.setText(notification.getBody());
            
            mailSender.send(message);
            
            log.info("Email enviado exitosamente a: {}", notification.getTo());
            
            return NotificationResult.builder()
                    .success(true)
                    .message("Email enviado exitosamente")
                    .timestamp(LocalDateTime.now())
                    .build();
                    
        } catch (Exception e) {
            log.error("Error al enviar email: {}", e.getMessage());
            
            return NotificationResult.builder()
                    .success(false)
                    .message("Error al enviar email: " + e.getMessage())
                    .timestamp(LocalDateTime.now())
                    .build();
        }
    }
}