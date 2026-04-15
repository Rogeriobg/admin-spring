package com.telemedicina.features.auth.application;

import com.telemedicina.core.user.User;
import com.telemedicina.core.user.UserRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class LoginUseCase {

    private final UserRepository userRepository;
    private final PasswordEncoder passwordEncoder;

    public User execute(String email, String password) {

        User user = userRepository.findByEmail(email)
                .orElseThrow(() -> new RuntimeException("Usuário não encontrado"));

        if (!passwordEncoder.matches(password, user.getPassword())) {
            throw new RuntimeException("Senha inválida");
        }

        if (user.isFirstLogin()) {
            throw new RuntimeException("PRIMEIRO_LOGIN_OBRIGATORIO");
        }

        return user;
    }
}