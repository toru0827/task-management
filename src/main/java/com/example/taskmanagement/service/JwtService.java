package com.example.taskmanagement.service;

import com.example.taskmanagement.entity.User;
import io.jsonwebtoken.Claims;
import io.jsonwebtoken.Jwts;
import io.jsonwebtoken.SignatureAlgorithm;
import io.jsonwebtoken.security.Keys;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;

import java.security.Key;
import java.util.Date;

@Service
public class JwtService {

    @Value("${app.jwt.secret}")
    private String secretKey;

    private static final long ACCESS_EXPIRATION =
            1000 * 60 * 15;

    private static final long REFRESH_EXPIRATION =
            1000L * 60 * 60 * 24 * 7;

    public String generateAccessToken(
            User user
    ) {

        return Jwts.builder()
                .setSubject(
                        user.getEmail()
                )
                .claim(
                        "role",
                        user.getRole().name()
                )
                .setIssuedAt(
                        new Date()
                )
                .setExpiration(
                        new Date(
                                System.currentTimeMillis()
                                        + ACCESS_EXPIRATION
                        )
                )
                .signWith(
                        getSignKey(),
                        SignatureAlgorithm.HS256
                )
                .compact();
    }

    public String generateRefreshToken(
            User user
    ) {

        return Jwts.builder()
                .setSubject(
                        user.getEmail()
                )
                .setIssuedAt(
                        new Date()
                )
                .setExpiration(
                        new Date(
                                System.currentTimeMillis()
                                        + REFRESH_EXPIRATION
                        )
                )
                .signWith(
                        getSignKey(),
                        SignatureAlgorithm.HS256
                )
                .compact();
    }

    public boolean validate(
            String token
    ) {

        try {

            Jwts.parserBuilder()
                    .setSigningKey(
                            getSignKey()
                    )
                    .build()
                    .parseClaimsJws(
                            token
                    );

            return true;

        } catch (Exception e) {

            return false;
        }
    }

    public String extractEmail(
            String token
    ) {

        return extractClaims(token)
                .getSubject();
    }

    public String extractRole(
            String token
    ) {

        return extractClaims(token)
                .get(
                        "role",
                        String.class
                );
    }

    private Claims extractClaims(
            String token
    ) {

        return Jwts.parserBuilder()
                .setSigningKey(
                        getSignKey()
                )
                .build()
                .parseClaimsJws(
                        token
                )
                .getBody();
    }

    private Key getSignKey() {

        return Keys.hmacShaKeyFor(
                secretKey.getBytes()
        );
    }
}
