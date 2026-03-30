package org.spring.example.todosystem.service;



import org.spring.example.todosystem.Role;
import org.spring.example.todosystem.model.User;
import org.spring.example.todosystem.repository.UserRepository;
import org.spring.example.todosystem.security.JwtUtil;
import org.springframework.stereotype.Service;
import org.springframework.security.crypto.password.PasswordEncoder;


@Service
public class AuthService {

    private final UserRepository repo;
    private final PasswordEncoder encoder;
    private final JwtUtil jwtUtil;

    public AuthService(UserRepository repo, PasswordEncoder encoder, JwtUtil jwtUtil) {
        this.repo = repo;
        this.encoder = encoder;
        this.jwtUtil = jwtUtil;
    }

    public void register(String username, String password) {
        User user = User.builder()
                .username(username)
                .password(encoder.encode(password))
                .build();
        user.setRole(Role.ROLE_USER);
        repo.save(user);

    }

    public String login(String username, String password) {
        User user = repo.findByUsername(username)
                .orElseThrow(() -> new RuntimeException("User not found"));

        if (!encoder.matches(password, user.getPassword())) {
            throw new RuntimeException("Invalid password");
        }

        return jwtUtil.generateToken(user);
    }
}
