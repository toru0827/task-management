package com.example.taskmanagement.service;

import com.example.taskmanagement.entity.User;
import io.jsonwebtoken.Claims;
import io.jsonwebtoken.Jwts;
import io.jsonwebtoken.SignatureAlgorithm;
import io.jsonwebtoken.security.Keys;
import org.springframework.stereotype.Service;

import java.security.Key;
import java.util.Date;

@Service
public class JwtService {

    // 32文字以上必要
    private static final String SECRET_KEY =
            "mysecretkeymysecretkeymysecretkey12";

    // AccessToken 15分
    private static final long ACCESS_EXPIRATION =
            1000 * 60 * 15;

    // RefreshToken 7日
    private static final long REFRESH_EXPIRATION =
            1000L * 60 * 60 * 24 * 7;

    /**
     * AccessToken生成
     */
    public String generateAccessToken(
            User user
    ) {

        return Jwts.builder()

                // subject
                .setSubject(
                        user.getEmail()
                )

                // role
                .claim(
                        "role",
                        user.getRole().name()
                )

                // 発行日時
                .setIssuedAt(
                        new Date()
                )

                // 有効期限
                .setExpiration(
                        new Date(
                                System.currentTimeMillis()
                                        + ACCESS_EXPIRATION
                        )
                )

                // 署名
                .signWith(
                        getSignKey(),
                        SignatureAlgorithm.HS256
                )

                .compact();
    }

    /**
     * RefreshToken生成
     */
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

    /**
     * JWT検証
     */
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

    /**
     * email取得
     */
    public String extractEmail(
            String token
    ) {

        return extractClaims(token)
                .getSubject();
    }

    /**
     * role取得
     */
    public String extractRole(
            String token
    ) {

        return extractClaims(token)
                .get(
                        "role",
                        String.class
                );
    }

    /**
     * Claims取得
     */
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

    /**
     * SecretKey生成
     */
    private Key getSignKey() {

        return Keys.hmacShaKeyFor(
                SECRET_KEY.getBytes()
        );
    }
}