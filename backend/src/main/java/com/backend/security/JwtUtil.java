package com.backend.security;

import io.jsonwebtoken.Jwts;
import org.springframework.stereotype.Component;

import java.time.Duration;
import java.time.Instant;
import java.util.Date;
import javax.crypto.SecretKey;

@Component
public class JwtUtil {
    SecretKey key = Jwts.SIG.HS256.key().build();
    private final Duration EXPIRATION_DURATION = Duration.ofDays(7); // 7天

    // 生成token
    public String generateToken(String username) {
        Instant now = Instant.now();
        return Jwts.builder()
                .subject(username)
                .issuedAt(Date.from(now))
                .expiration(Date.from(now.plus(EXPIRATION_DURATION)))
                .signWith(key).compact();
    }

    // 解析token 得到username
    public String extractUsername(String token) {
        return Jwts.parser().verifyWith(key).build()
                .parseSignedClaims(token).getPayload().getSubject();
    }
}