package com.telemedicina.features.auth.adapter.in;

import com.telemedicina.core.user.Role;
import lombok.Data;

@Data
public class RegisterRequest {

    private String email;
    private String password;
    private Role role;
    private Long tenantId;
}
