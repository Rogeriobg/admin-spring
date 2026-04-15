package com.telemedicina.features.empresa.application;

import com.telemedicina.core.empresa.Empresa;
import com.telemedicina.core.empresa.EmpresaRepository;

import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class ListEmpresaUseCase {

    private final EmpresaRepository empresaRepository;

    public List<Empresa> execute() {
        return empresaRepository.findAll();
    }
}
