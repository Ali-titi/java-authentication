package org.spring.example.todosystem.security;

import io.jsonwebtoken.*;
import org.spring.example.todosystem.model.User;
import org.springframework.stereotype.Component;

import java.util.Date;
import java.util.HashMap;
import java.util.Map;

@Component
public class JwtUtil {

    private final String SECRET = "mysecretkey";

    // ✅ FIX: pass User instead of username
    public String generateToken(User user) {

        Map<String, Object> claims = new HashMap<>();

        // ✅ ADD ROLE HERE
        claims.put("role", user.getRole().name());

        return Jwts.builder()
                .setClaims(claims) // ✅ important
                .setSubject(user.getUsername())
                .setIssuedAt(new Date())
                .setExpiration(new Date(System.currentTimeMillis() + 1000 * 60 * 60))
                .signWith(SignatureAlgorithm.HS256, SECRET)
                .compact();
    }

    public String extractUsername(String token) {
        return Jwts.parser()
                .setSigningKey(SECRET)
                .parseClaimsJws(token)
                .getBody()
                .getSubject();
    }

    public Claims extractAllClaims(String token) {
        return Jwts.parser()
                .setSigningKey(SECRET)
                .parseClaimsJws(token)
                .getBody();
    }

    public boolean validateToken(String token, String username) {
        return extractUsername(token).equals(username);
    }
}