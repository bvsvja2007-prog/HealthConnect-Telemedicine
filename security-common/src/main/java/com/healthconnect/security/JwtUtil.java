package com.healthconnect.security;

import io.jsonwebtoken.Jwts;
import io.jsonwebtoken.security.Keys;
import javax.crypto.SecretKey;
import java.nio.charset.StandardCharsets;
import java.util.Date;

public final class JwtUtil {

    private JwtUtil() {}

    public static SecretKey key(String secret) {
        return Keys.hmacShaKeyFor(
            secret.getBytes(StandardCharsets.UTF_8));
    }

    public static String createToken(String subject,
            String secret, long expirationMs) {

        long now = System.currentTimeMillis();

        return Jwts.builder()
            .subject(subject)
            .issuedAt(new Date(now))
            .expiration(new Date(now + expirationMs))
            .signWith(key(secret))
            .compact();
    }

    public static boolean isValid(String token, String secret) {
        try {
            Jwts.parser().verifyWith(key(secret))
                .build().parseSignedClaims(token);
            return true;
        } catch (Exception ex) {
            return false;
        }
    }

    public static String getSubject(String token, String secret) {
        return Jwts.parser()
            .verifyWith(key(secret))
            .build()
            .parseSignedClaims(token)
            .getPayload()
            .getSubject();
    }
}