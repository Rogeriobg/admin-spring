package com.telemedicina.features.auth.adapter.in;

import lombok.Data;

@Data
public class LoginRequest {

    private String email;
    private String password;
}