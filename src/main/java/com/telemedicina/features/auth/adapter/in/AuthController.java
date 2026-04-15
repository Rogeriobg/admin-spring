package com.telemedicina.features.auth.adapter.in;

import com.telemedicina.features.auth.application.CreateUserUseCase;
import com.telemedicina.features.auth.application.LoginUseCase;
import com.telemedicina.infrastructure.security.JwtService;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/auth")
@RequiredArgsConstructor
public class AuthController {

    private final CreateUserUseCase createUserUseCase;
    private final LoginUseCase loginUseCase;
    private final JwtService jwtService;

    @PostMapping("/register")
    public AuthResponse register(@RequestBody RegisterRequest request) {

        var user = createUserUseCase.execute(
                request.getEmail(),
                request.getPassword(),
                request.getRole(),
                request.getTenantId());

        return AuthResponse.builder()
                .id(user.getId())
                .email(user.getEmail())
                .role(user.getRole().name())
                .build();
    }

    @PostMapping("/login")
    public String login(@RequestBody LoginRequest request) {

        var user = loginUseCase.execute(
                request.getEmail(),
                request.getPassword());

        return jwtService.generateToken(user);
    }
}