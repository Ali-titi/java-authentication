package org.spring.example.todosystem.dto;

import lombok.*;

@Data
public class AuthRequest {
    private String username;
    private String password;
}
