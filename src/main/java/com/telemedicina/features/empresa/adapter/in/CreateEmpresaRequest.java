package com.telemedicina.features.empresa.adapter.in;

import lombok.Data;

@Data
public class CreateEmpresaRequest {

    private String nome;
    private String cnpj;
    private String email;
    private String telefone;
    private String endereco;
    private String emailAdmin;
}