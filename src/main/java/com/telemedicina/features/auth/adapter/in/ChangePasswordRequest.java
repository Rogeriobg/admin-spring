package com.telemedicina.features.auth.adapter.in;

import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class ChangePasswordRequest {

    private String email;
    private String newPassword;
}
