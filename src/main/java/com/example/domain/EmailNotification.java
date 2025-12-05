package com.example.domain;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Getter;
import lombok.NoArgsConstructor;

@Getter
@Builder
@AllArgsConstructor
@NoArgsConstructor
public class EmailNotification {
    private String to;
    private String subject;
    private String body;
    
    public void validate() {
        if (to == null || to.isBlank()) {
            throw new IllegalArgumentException("El destinatario no puede estar vacío");
        }
        if (subject == null || subject.isBlank()) {
            throw new IllegalArgumentException("El asunto no puede estar vacío");
        }
        if (body == null || body.isBlank()) {
            throw new IllegalArgumentException("El cuerpo no puede estar vacío");
        }
    }
}