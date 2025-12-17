package com.example.basiclogin.jwt;

import com.g2bdemo.basiclogin.config.BasicLoginProperties;
import io.jsonwebtoken.*;
import io.jsonwebtoken.security.Keys;
import jakarta.annotation.PostConstruct;
import lombok.RequiredArgsConstructor;
import org.springframework.security.core.Authentication;
import org.springframework.stereotype.Component;

import java.nio.charset.StandardCharsets;
import java.security.Key;
import java.util.Date;

/**
 * JWT 액세스 토큰 생성/검증 담당.
 * - secret, 만료시간 등은 BasicLoginProperties 에서 주입받는다.
 */
@Component
@RequiredArgsConstructor
public class JwtTokenProvider {

    private final BasicLoginProperties properties;

    private Key key;

    @PostConstruct
    public void init() {
        // HS256 서명을 위한 Key 생성
        this.key = Keys.hmacShaKeyFor(properties.getSecret().getBytes(StandardCharsets.UTF_8));
    }

    /**
     * 인증 정보(Authentication)로부터 Access Token 생성.
     */
    public String generateAccessToken(Authentication authentication) {
        String username = authentication.getName();
        Date now = new Date();
        Date expiry = new Date(now.getTime() + properties.getAccessTokenValidityMs());

        return Jwts.builder()
                .setSubject(username)
                .setIssuedAt(now)
                .setExpiration(expiry)
                .signWith(key, SignatureAlgorithm.HS256)
                .compact();
    }

    /**
     * 토큰에서 username(subject) 추출.
     */
    public String getUsername(String token) {
        return parseClaims(token).getBody().getSubject();
    }

    /**
     * 토큰 유효성 검증.
     */
    public boolean validateToken(String token) {
        try {
            parseClaims(token);
            return true;
        } catch (JwtException | IllegalArgumentException e) {
            return false;
        }
    }

    private Jws<Claims> parseClaims(String token) {
        return Jwts.parserBuilder()
                .setSigningKey(key)
                .build()
                .parseClaimsJws(token);
    }
}