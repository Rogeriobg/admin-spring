package com.telemedicina.features.auth.application;

import com.telemedicina.core.user.Role;
import com.telemedicina.core.user.User;
import com.telemedicina.core.user.UserRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class CreateUserUseCase {

    private final UserRepository userRepository;
    private final PasswordEncoder passwordEncoder;

    public User execute(String email, String password, Role role, Long tenantId) {

        User user = User.builder()
                .email(email)
                .password(passwordEncoder.encode(password))
                .role(role) // ✅ agora é enum
                .tenantId(tenantId)
                .active(true)
                .build();

        return userRepository.save(user);
    }
}