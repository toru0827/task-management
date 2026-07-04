package com.example.taskmanagement.security;

import com.example.taskmanagement.service.JwtService;
import jakarta.servlet.FilterChain;
import jakarta.servlet.ServletException;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import lombok.RequiredArgsConstructor;
import org.springframework.security.authentication.
        UsernamePasswordAuthenticationToken;
import org.springframework.security.core.context.
        SecurityContextHolder;
import org.springframework.security.core.authority.
        SimpleGrantedAuthority;
import org.springframework.security.web.authentication.
        WebAuthenticationDetailsSource;
import org.springframework.stereotype.Component;
import org.springframework.web.filter.
        OncePerRequestFilter;

import java.io.IOException;
import java.util.List;

@Component
@RequiredArgsConstructor
public class JwtFilter
        extends OncePerRequestFilter {

    private final JwtService jwtService;

    @Override
    protected void doFilterInternal(

            HttpServletRequest request,

            HttpServletResponse response,

            FilterChain filterChain

    ) throws ServletException, IOException {

        // リクエストURI取得
        String path =
                request.getRequestURI();

        // 認証不要URL
        if (

                path.startsWith(
                        "/api/auth")

                        ||

                        path.startsWith(
                                "/swagger-ui")

                        ||

                        path.startsWith(
                                "/v3/api-docs")

                        ||

                        path.startsWith(
                                "/h2-console")

                        ||

                        (
                                path.equals("/api/users")

                                        &&

                                        request.getMethod()
                                                .equals("POST")
                        )
        ) {

            filterChain.doFilter(
                    request,
                    response
            );

            return;
        }

        // Authorization Header取得
        String authHeader =
                request.getHeader(
                        "Authorization"
                );

        // Bearerなし
        if (

                authHeader == null

                        ||

                        !authHeader.startsWith(
                                "Bearer "
                        )
        ) {

            filterChain.doFilter(
                    request,
                    response
            );

            return;
        }

        // Token取得
        String token =
                authHeader.substring(7);

        // JWT検証
        if (jwtService.validate(token)) {

            // email取得
            String email =
                    jwtService.extractEmail(
                            token
                    );

            // role取得
            String role =
                    jwtService.extractRole(
                            token
                    );

            // 認証情報生成
            UsernamePasswordAuthenticationToken
                    authentication =
                    new UsernamePasswordAuthenticationToken(

                            email,

                            null,

                            List.of(

                                    new SimpleGrantedAuthority(
                                            "ROLE_" + role
                                    )
                            )
                    );

            // request情報設定
            authentication.setDetails(

                    new WebAuthenticationDetailsSource()
                            .buildDetails(request)
            );

            // SecurityContextへ設定
            SecurityContextHolder
                    .getContext()
                    .setAuthentication(
                            authentication
                    );
        }

        // 次Filter
        filterChain.doFilter(
                request,
                response
        );
    }
}