package com.telemedicina.features.empresa.adapter.in;

import com.telemedicina.core.empresa.Empresa;
import com.telemedicina.features.empresa.application.CreateEmpresaUseCase;

import lombok.RequiredArgsConstructor;

import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/empresas")
@RequiredArgsConstructor
public class EmpresaController {

    private final CreateEmpresaUseCase createEmpresaUseCase;

    @PostMapping
    @PreAuthorize("hasRole('ADMIN_GERAL')")
    public ResponseEntity<Empresa> create(@RequestBody CreateEmpresaRequest request) {

        Empresa empresa = createEmpresaUseCase.execute(
                request.getNome(),
                request.getCnpj(),
                request.getEmail(),
                request.getTelefone(),
                request.getEndereco(),
                request.getEmailAdmin() // 👈 NOVO
        );

        return ResponseEntity.ok(empresa);
    }
}
