package com.wipro.doconnectai.security;


import io.jsonwebtoken.Jwts;
import io.jsonwebtoken.security.Keys;
 
import java.security.Key;
import java.util.Date;

import org.springframework.stereotype.Component;
 
@Component
public class JwtUtil {
 
    private static final String SECRET = "your-very-long-secret-key-must-be-at-least-32-bytes";
    private static final Key KEY = Keys.hmacShaKeyFor(SECRET.getBytes());
 
    public String generateToken(String username) {
        return Jwts.builder()
                .setSubject(username)
                .setIssuedAt(new Date())
                .setExpiration(new Date(System.currentTimeMillis() + 3600000))
                .signWith(KEY)
                .compact();
    }
 
    public String extractUsername(String token) {
        return Jwts.parserBuilder()
                .setSigningKey(KEY)
                .build()
                .parseClaimsJws(token)
                .getBody()
                .getSubject();
    }
}