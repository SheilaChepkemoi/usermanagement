package com.sheila.usermanagement.dto;

import jakarta.validation.constraints.NotNull;

public class AuthRequest {

    @NotNull
    private String username;
    @NotNull
    private String password;
    @NotNull
    private String email;
}
