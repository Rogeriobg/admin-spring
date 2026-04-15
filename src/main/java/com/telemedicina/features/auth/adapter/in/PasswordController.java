package com.telemedicina.features.auth.adapter.in;

import com.telemedicina.features.auth.application.ChangePasswordUseCase;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/auth")
@RequiredArgsConstructor
public class PasswordController {

    private final ChangePasswordUseCase changePasswordUseCase;

    @PostMapping("/change-password")
    public String changePassword(@RequestBody ChangePasswordRequest request) {

        changePasswordUseCase.execute(
                request.getEmail(),
                request.getNewPassword());

        return "Senha alterada com sucesso";
    }
}