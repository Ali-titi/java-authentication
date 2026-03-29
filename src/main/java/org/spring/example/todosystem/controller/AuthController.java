package org.spring.example.todosystem.controller;



import org.spring.example.todosystem.dto.AuthRequest;
import org.spring.example.todosystem.dto.AuthResponse;
import org.spring.example.todosystem.service.AuthService;
import org.springframework.web.bind.annotation.*;


@RestController
@RequestMapping("/api/auth")
public class AuthController {

    private final AuthService service;

    public AuthController(AuthService service) {
        this.service = service;
    }

    @PostMapping("/register")
    public String register(@RequestBody AuthRequest request) {
        service.register(request.getUsername(), request.getPassword());
        return "User registered successfully";
    }

    @PostMapping("/login")
    public AuthResponse login(@RequestBody AuthRequest request) {
        String token = service.login(request.getUsername(), request.getPassword());
        return new AuthResponse(token);
    }
}
