package com.example.taskmanagement.service;

import com.example.taskmanagement.dto.LoginRequest;
import com.example.taskmanagement.dto.LoginResponse;
import com.example.taskmanagement.dto.RefreshRequest;
import com.example.taskmanagement.dto.auth.RegisterRequest;
import com.example.taskmanagement.entity.Role;
import com.example.taskmanagement.entity.User;
import com.example.taskmanagement.repository.UserRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class AuthService {

    private final UserRepository userRepository;

    private final PasswordEncoder passwordEncoder;

    private final AuthenticationManager authenticationManager;

    private final JwtService jwtService;

    /**
     * ユーザー登録
     */
    public void register(RegisterRequest request) {

        User user = new User();

        user.setName(request.getName());

        user.setEmail(request.getEmail());

        user.setPassword(
                passwordEncoder.encode(
                        request.getPassword()
                )
        );

        user.setRole(Role.USER);

        user.setDeleted(false);

        userRepository.save(user);
    }

    /**
     * ログイン
     */
    public LoginResponse login(
            LoginRequest request
    ) {

        // 認証
        authenticationManager.authenticate(

                new UsernamePasswordAuthenticationToken(

                        request.getEmail(),

                        request.getPassword()
                )
        );

        // User取得
        User user =
                userRepository
                        .findByEmail(request.getEmail())
                        .orElseThrow();

        // AccessToken
        String accessToken =
                jwtService.generateAccessToken(user);

        // RefreshToken
        String refreshToken =
                jwtService.generateRefreshToken(user);

        return new LoginResponse(
                accessToken,
                refreshToken
        );
    }

    /**
     * AccessToken再発行
     */
    public LoginResponse refresh(
            RefreshRequest request
    ) {

        String refreshToken =
                request.getRefreshToken();

        // token検証
        if (!jwtService.validate(refreshToken)) {

            throw new RuntimeException(
                    "Invalid refresh token"
            );
        }

        // email取得
        String email =
                jwtService.extractEmail(refreshToken);

        // user取得
        User user =
                userRepository
                        .findByEmail(email)
                        .orElseThrow();

        // 新AccessToken
        String newAccessToken =
                jwtService.generateAccessToken(user);

        // 新RefreshToken
        String newRefreshToken =
                jwtService.generateRefreshToken(user);

        return new LoginResponse(
                newAccessToken,
                newRefreshToken
        );
    }
}