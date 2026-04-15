package com.telemedicina.features.empresa.application;

import com.telemedicina.core.empresa.Empresa;
import com.telemedicina.core.empresa.EmpresaRepository;
import com.telemedicina.core.user.Role;
import com.telemedicina.core.user.User;
import com.telemedicina.core.user.UserRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class CreateEmpresaUseCase {

    private final EmpresaRepository empresaRepository;
    private final UserRepository userRepository;
    private final PasswordEncoder passwordEncoder;

    public Empresa execute(
            String nome,
            String cnpj,
            String email,
            String telefone,
            String endereco,
            String emailAdmin) {

        // 🔥 valida CNPJ
        if (empresaRepository.existsByCnpj(cnpj)) {
            throw new RuntimeException("CNPJ já cadastrado");
        }

        // 1. cria empresa
        Empresa empresa = Empresa.builder()
                .nome(nome)
                .cnpj(cnpj)
                .email(email)
                .telefone(telefone)
                .endereco(endereco)
                .ativa(true)
                .build();

        empresa = empresaRepository.save(empresa);

        // 2. cria ADMIN_EMPRESA
        User admin = User.builder()
                .email(emailAdmin)
                .password(passwordEncoder.encode("123456"))
                .role(Role.ADMIN_EMPRESA)
                .tenantId(empresa.getId())
                .active(true)
                .firstLogin(true) // 🔥 IMPORTANTE
                .build();

        userRepository.save(admin);

        return empresa;
    }
}