package com.consultadd.discoveryCall.dto.auth;

import lombok.Data;

@Data
public class AuthRequest {

    private String email;
    private String password;
}
