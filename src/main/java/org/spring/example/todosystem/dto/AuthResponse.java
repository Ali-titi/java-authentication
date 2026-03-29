package org.spring.example.todosystem.dto;

import lombok.*;

@Data
@AllArgsConstructor
public class AuthResponse {
    private String token;
}