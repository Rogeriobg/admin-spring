package com.telemedicina.infrastructure.security;

import com.telemedicina.core.user.User;
import io.jsonwebtoken.Claims;
import io.jsonwebtoken.Jwts;
import io.jsonwebtoken.security.Keys;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;

import java.util.Date;
import javax.crypto.SecretKey;

@Service
public class JwtService {

    @Value("${jwt.secret}")
    private String secret;

    @Value("${jwt.expiration}")
    private Long expiration;

    // 🔐 chave segura
    private SecretKey getSigningKey() {
        return Keys.hmacShaKeyFor(secret.getBytes());
    }

    // 🔐 GERAR TOKEN
    public String generateToken(User user) {

        return Jwts.builder()
                .subject(user.getEmail())
                .claim("role", user.getRole().name())
                .claim("tenantId", user.getTenantId())
                .issuedAt(new Date())
                .expiration(new Date(System.currentTimeMillis() + expiration))
                .signWith(getSigningKey())
                .compact();
    }

    // 🔎 EXTRAIR EMAIL (SUBJECT)
    public String extractUsername(String token) {
        return getClaims(token).getSubject();
    }

    // 🔎 EXTRAIR ROLE
    public String extractRole(String token) {
        return getClaims(token).get("role", String.class);
    }

    // 🔎 EXTRAIR TENANT (já deixa pronto pro próximo passo)
    public Long extractTenantId(String token) {
        return getClaims(token).get("tenantId", Long.class);
    }

    // 🔐 VALIDAR TOKEN
    public boolean isValid(String token) {
        try {
            getClaims(token);
            return true;
        } catch (Exception e) {
            return false;
        }
    }

    // 🔥 MÉTODO CENTRAL (compatível com jjwt 0.12.x)
    private Claims getClaims(String token) {

        return Jwts.parser()
                .verifyWith(getSigningKey())
                .build()
                .parseSignedClaims(token)
                .getPayload();
    }
}